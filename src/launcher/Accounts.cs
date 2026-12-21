global using System.IO;
global using System.Security.Cryptography;
using Microsoft.Data.Sqlite;
using System.Text.RegularExpressions;

record Request(string Action, string Name = "", string Password = "", string NewPassword = "", string Session = "", int Version=1);
record Reply(string Status, string Token = "", int[]? Characters = null, string Session = "",string ServerName="",int Online=0,int Limit=0,Dictionary<int,string>? Names=null);

sealed class Accounts : IDisposable
{
    readonly SqliteConnection db;
    readonly Dictionary<string, Queue<DateTime>> attempts = new();
    public volatile bool Open;
    readonly Dictionary<string, string> pending = new(StringComparer.OrdinalIgnoreCase);
    public string CharacterRequest(string command)
    {
        lock (db)
        {
            var fields = command[1..].Split(':');
            if (!Regex.IsMatch(fields[0], @"\A[A-Za-z0-9_]{3,24}\z")) return "";
            if (Cmd("SELECT id FROM users WHERE name=$p0 AND banned=0", fields[0]).ExecuteScalar() is not long owner) return "";
            if (command[0] == '+')
            {
                if (fields.Length != 2 || !int.TryParse(fields[1], out int id) || id is < 50000 or > 1048575) return "";
                Cmd("INSERT OR IGNORE INTO characters SELECT $p0,$p1 WHERE (SELECT COUNT(*) FROM characters WHERE owner=$p1)<3", id, owner).ExecuteNonQuery();
                return Cmd("SELECT owner FROM characters WHERE id=$p0", id).ExecuteScalar() is long actual && actual == owner ? "OK" : "";
            }
            var ids = new List<long> { owner };
            using var reader = Cmd("SELECT id FROM characters WHERE owner=$p0 ORDER BY id", owner).ExecuteReader();
            while (reader.Read()) ids.Add(reader.GetInt64(0));
            return string.Join(",", ids);
        }
    }
    public record UserRow(string Account,int GM,string Access,int Characters);
    public List<UserRow> Search(string query){
        var rows=new List<UserRow>();
        lock(db){
            using var statement=Cmd("SELECT name,gm,banned,(SELECT count(*) FROM characters WHERE owner=users.id) FROM users WHERE instr(lower(name),lower($p0))>0 ORDER BY name LIMIT 100",query);
            using var r=statement.ExecuteReader();
            while(r.Read())rows.Add(new(r.GetString(0),r.GetInt32(1),r.GetBoolean(2)?"Banned":"Allowed",r.GetInt32(3)));
        }
        return rows;
    }
    public int Level(string name)
    {
        lock (db) return Convert.ToInt32(Cmd("SELECT gm FROM users WHERE name=$p0 AND banned=0", name).ExecuteScalar());
    }
    public bool Empty { get { lock (db) return (long)Cmd("SELECT COUNT(*) FROM users").ExecuteScalar()! == 0; } }
    public string Take(string name)
    {
        lock (db) return pending.Remove(name, out var token) && Redeem(token) != null ? token : "";
    }
    public Accounts(string path)
    {
        db = new(new SqliteConnectionStringBuilder { DataSource = path, Pooling = false }.ToString());
        db.Open();
        Cmd("CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY,name TEXT UNIQUE COLLATE NOCASE,salt BLOB,hash BLOB,banned INTEGER DEFAULT 0,gm INTEGER DEFAULT 0); CREATE TABLE IF NOT EXISTS tickets(hash TEXT PRIMARY KEY,user INTEGER,expires INTEGER); DELETE FROM tickets; CREATE TABLE IF NOT EXISTS sessions(hash TEXT PRIMARY KEY,user INTEGER,expires INTEGER); CREATE TABLE IF NOT EXISTS characters(id INTEGER PRIMARY KEY, owner INTEGER NOT NULL REFERENCES users(id))").ExecuteNonQuery();
    }
    SqliteCommand Cmd(string sql, params object[] values)
    {
        var c = db.CreateCommand(); c.CommandText = sql;
        for (int i = 0; i < values.Length; i++) c.Parameters.AddWithValue("$p" + i, values[i]);
        return c;
    }
    byte[] Hash(string password, byte[] salt) {
        Monitor.Exit(db);
        try { return Rfc2898DeriveBytes.Pbkdf2(password,salt,600000,HashAlgorithmName.SHA256,32); }
        finally { Monitor.Enter(db); }
    }
    static string Key(string token) => Convert.ToHexString(SHA256.HashData(System.Text.Encoding.UTF8.GetBytes(token)));
    public long? Redeem(string token)
    {
        lock (db) return Cmd("DELETE FROM tickets WHERE hash=$p0 AND expires>unixepoch() AND user IN (SELECT id FROM users WHERE banned=0) RETURNING user", Key(token)).ExecuteScalar() as long?;
    }
    public Reply Run(Request r, string peer, bool admin = false)
    {
        lock (db)
        {
            if(r.Version!=1)return new("Version differs");
            if (r.Action == "status") return new("Online");
            if (!admin)
            {
                var now = DateTime.UtcNow;
                if (!attempts.TryGetValue(peer, out var q)) attempts[peer] = q = new();
                while (q.Count > 0 && q.Peek() < now.AddMinutes(-1)) q.Dequeue();
                if (q.Count >= 8) return new("Try again in a minute");
                q.Enqueue(now);
            }
            if (r.Name == null || r.Password == null || r.NewPassword == null || !Regex.IsMatch(r.Name, @"\A[A-Za-z0-9_]{3,24}\z")) return new("Use 3-24 letters, digits or underscores");
            if (admin && r.Action == "level" && int.TryParse(r.NewPassword, out int gm) && gm is >= 0 and <= 16)
                return new(Cmd("UPDATE users SET gm=$p0 WHERE name=$p1", gm, r.Name).ExecuteNonQuery() == 1 ? "Saved for next login" : "Unknown account");
            if (admin && r.Action is "ban" or "unban")
            {
                int n = Cmd("UPDATE users SET banned=$p0 WHERE name=$p1", r.Action == "ban", r.Name).ExecuteNonQuery();
                Cmd("DELETE FROM tickets WHERE user=(SELECT id FROM users WHERE name=$p0); DELETE FROM sessions WHERE user=(SELECT id FROM users WHERE name=$p0)", r.Name).ExecuteNonQuery();
                return new(n == 1 ? "Saved" : "Unknown account");
            }
            if(r.Action=="logout" || (r.Action=="login" && r.Password.Length==0 && !string.IsNullOrEmpty(r.Session))){
                var key=Key(r.Session??"");
                if(Cmd("SELECT user FROM sessions WHERE hash=$p0 AND expires>unixepoch() AND user IN(SELECT id FROM users WHERE name=$p1 AND banned=0)",key,r.Name).ExecuteScalar() is not long user)return new("Sign in again");
                if(r.Action=="logout"){
                    Cmd("DELETE FROM sessions WHERE hash=$p0; DELETE FROM tickets WHERE user=$p1",key,user).ExecuteNonQuery();
                    return new("Signed out");
                }
                return Issue(r.Name,user,r.Session!);
            }
            if (r.Password.Length is < 10 or > 128) return new("Use 10-128 password characters");
            byte[] salt = RandomNumberGenerator.GetBytes(16);
            if (admin && r.Action == "reset")
            {
                if (Cmd("UPDATE users SET salt=$p0,hash=$p1 WHERE name=$p2", salt, Hash(r.Password, salt), r.Name).ExecuteNonQuery() != 1) return new("Unknown account");
                Cmd("DELETE FROM tickets WHERE user=(SELECT id FROM users WHERE name=$p0); DELETE FROM sessions WHERE user=(SELECT id FROM users WHERE name=$p0)", r.Name).ExecuteNonQuery();
                return new("Password reset");
            }
            if (r.Action == "register")
            {
                if (!admin && !Open) return new("Registration closed");
                return new(Cmd("INSERT OR IGNORE INTO users(name,salt,hash) VALUES($p0,$p1,$p2)", r.Name, salt, Hash(r.Password, salt)).ExecuteNonQuery() == 1 ? "Created" : "Name taken");
            }
            byte[] original=Cmd("SELECT salt FROM users WHERE name=$p0",r.Name).ExecuteScalar() as byte[]??salt;
            var hash=Hash(r.Password,original);
            long id;
            using (var reader = Cmd("SELECT id,salt,hash,banned FROM users WHERE name=$p0", r.Name).ExecuteReader())
            {
                bool exists = reader.Read();
                
                if (!exists || !CryptographicOperations.FixedTimeEquals(hash, (byte[])reader[2]) || reader.GetBoolean(3)) return new("Wrong password or unavailable account");
                id = reader.GetInt64(0);
            }
            if (r.Action == "change")
            {
                if (r.NewPassword.Length is < 10 or > 128) return new("Use 10-128 password characters");
                var replacement=Hash(r.NewPassword,salt);
                if(Cmd("SELECT salt FROM users WHERE id=$p0 AND banned=0",id).ExecuteScalar() is not byte[] current||!original.SequenceEqual(current))return new("Sign in again");
                Cmd("UPDATE users SET salt=$p0,hash=$p1 WHERE id=$p2; DELETE FROM tickets WHERE user=$p2; DELETE FROM sessions WHERE user=$p2", salt, replacement, id).ExecuteNonQuery();
                return new("Saved");
            }
            if (r.Action != "login") return new("Version differs");
            string session=Convert.ToHexString(RandomNumberGenerator.GetBytes(32));
            Cmd("DELETE FROM sessions WHERE expires<=unixepoch(); INSERT INTO sessions VALUES($p0,$p1,unixepoch()+86400)",Key(session),id).ExecuteNonQuery();
            return Issue(r.Name,id,session);
        }
    }
    Reply Issue(string account,long id,string session){
            var token = Convert.ToHexString(RandomNumberGenerator.GetBytes(24));
            Cmd("DELETE FROM tickets WHERE expires<=unixepoch(); INSERT INTO tickets VALUES($p0,$p1,unixepoch()+45)", Key(token), id).ExecuteNonQuery();
            pending[account] = token;
            return new("Authenticated", token, CharacterRequest("?" + account).Split(',').Skip(1).Select(int.Parse).ToArray(),session);
    }
    public void Dispose() { lock (db) db.Dispose(); }
}
