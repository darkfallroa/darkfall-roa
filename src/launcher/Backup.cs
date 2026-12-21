using System.IO.Compression;
using Microsoft.Data.Sqlite;
static class Backup
{
    static IEnumerable<string> Files(string folder)
    {
        if (!Directory.Exists(folder)) yield break;
        foreach (var file in Directory.EnumerateFileSystemEntries(folder))
        {
            var attributes = File.GetAttributes(file);
            if (attributes.HasFlag(FileAttributes.ReparsePoint)) throw new IOException();
            if (attributes.HasFlag(FileAttributes.Directory))
            {
                foreach (var nested in Files(file)) yield return nested;
            }
            else yield return file;
        }
    }
    public static string Save(string profile, string runtime)
    {
        string folder = Directory.CreateDirectory(Path.Combine(profile, "Backups")).FullName;
        string archive = Path.Combine(folder, DateTime.UtcNow.ToString("yyyyMMdd-HHmmss") + "-" + Guid.NewGuid().ToString("N")[..6] + ".zip");
        using (var zip = ZipFile.Open(archive + ".partial", ZipArchiveMode.Create))
        {
            zip.CreateEntryFromFile(Path.Combine(profile, "accounts.db"), "accounts.db");
            foreach (var path in Files(Path.Combine(runtime, "state")))
                zip.CreateEntryFromFile(path, Path.GetRelativePath(runtime, path), CompressionLevel.Fastest);
        }
        File.Move(archive + ".partial", archive);
        return archive;
    }
    public static void Restore(string profile, string runtime, string archive)
    {
        string tag = Guid.NewGuid().ToString("N");
        string stage = Path.Combine(runtime, "restore-" + tag);
        string db = Path.Combine(profile, "accounts.db");
        string state = Path.Combine(runtime, "state");
        Directory.CreateDirectory(stage);
        ZipFile.ExtractToDirectory(archive, stage);
        string backup = Path.Combine(stage, "accounts.db");
        using (var con = new SqliteConnection(new SqliteConnectionStringBuilder { DataSource = backup, Mode = SqliteOpenMode.ReadOnly, Pooling = false }.ToString()))
        {
            con.Open();
            using var cmd = con.CreateCommand();
            cmd.CommandText = "PRAGMA integrity_check";
            if ((string?)cmd.ExecuteScalar() != "ok") throw new InvalidDataException();
            cmd.CommandText = "SELECT name,salt,hash,banned,gm FROM users LIMIT 1"; cmd.ExecuteScalar();
        }
        Directory.CreateDirectory(Path.Combine(stage, "state"));
        Save(profile, runtime);
        File.Copy(backup, db + "." + tag);
        if (Directory.Exists(state)) Directory.Move(state, state + "-" + tag);
        try
        {
            Directory.Move(Path.Combine(stage, "state"), state);
            File.Replace(db + "." + tag, db, db + ".old-" + tag);
        }
        catch
        {
            if (Directory.Exists(state)) Directory.Move(state, Path.Combine(stage, "state"));
            if (Directory.Exists(state + "-" + tag)) Directory.Move(state + "-" + tag, state);
            throw;
        }
    }
}
