using System.Net;
using System.Net.Sockets;
using System.Net.Security;
using System.Security.Cryptography.X509Certificates;
using System.Text.Json;

sealed class Gateway : IDisposable
{
    readonly TcpListener listener;
    public string ServerName {get;init;}="Darkfall Roa";
    public string GameRoot=Path.Combine(AppContext.BaseDirectory,"runtime");
    internal static Dictionary<int,string> Names(string root,int[] owned){
        var result=new Dictionary<int,string>();
        try{
            foreach(var line in File.ReadLines(Path.Combine(root,"state/dbgate/sql/login_characters.tsv"))){
                var row=line.Split('\t');
                if(row.Length==10&&int.TryParse(row[3],out int id)&&owned.Contains(id)&&row[9]=="1")
                    result[id]=(row[4]+" "+row[5]).Trim();
            }
        }catch(IOException){}
        return result;
    }
    public volatile int Population;
    public int GamePort { get; set; }
    readonly Accounts accounts;
    readonly X509Certificate2 identity;
    readonly Dictionary<IPAddress,int> waiting=new();
    int pending,playing;
    internal bool TryAdmitPlayer()
    {
        lock(waiting)
        {
            if(PlayerLimit>0 && playing>=PlayerLimit)return false;
            playing++;
            return true;
        }
    }
    internal void LeavePlayer(){lock(waiting)playing--;}
    public int PlayerLimit {get;init;}=0; // 0 = no player limit
    void Release(IPAddress ip){
        lock(waiting){
            pending--;
            if(--waiting[ip]==0)waiting.Remove(ip);
        }
    }
    readonly CancellationTokenSource stop = new();
    public string Fingerprint => identity.GetCertHashString(HashAlgorithmName.SHA256);
    public Gateway(Accounts store, string folder, int port, bool remote)
    {
        accounts = store;
        var path = Path.Combine(folder, "identity.pfx");
        if (!File.Exists(path))
        {
            using var key = RSA.Create(3072);
            var request = new CertificateRequest("CN=Darkfall Roa", key, HashAlgorithmName.SHA256, RSASignaturePadding.Pkcs1);
            using var cert = request.CreateSelfSigned(DateTimeOffset.UtcNow.AddMinutes(-5), DateTimeOffset.UtcNow.AddYears(3));
            File.WriteAllBytes(path, cert.Export(X509ContentType.Pfx));
        }
        identity = new(path, (string?)null, X509KeyStorageFlags.DefaultKeySet);
        listener = new(remote ? IPAddress.Any : IPAddress.Loopback, port);
        listener.Start();
        _ = Accept();
    }
    async Task Accept()
    {
        try
        {
            while (true)
            {
                var client = await listener.AcceptTcpClientAsync(stop.Token).ConfigureAwait(false);
                client.NoDelay=true;
                var ip=((IPEndPoint)client.Client.RemoteEndPoint!).Address;
                lock(waiting){
                    int n=waiting.GetValueOrDefault(ip);
                    if(pending>=16||n>=4){client.Dispose();continue;}
                    pending++;waiting[ip]=n+1;
                }
                _ = Task.Run(() => Serve(client,ip));
            }
        }
        catch (Exception) when (stop.IsCancellationRequested) { }
    }
    async Task Serve(TcpClient client,IPAddress ip)
    {
        bool admitted=false;
        using (client)
        using (var timeout = CancellationTokenSource.CreateLinkedTokenSource(stop.Token))
        using (var tls = new SslStream(client.GetStream()))
        {
            try
            {
                timeout.CancelAfter(10000);
                var ct = timeout.Token;
                await tls.AuthenticateAsServerAsync(new SslServerAuthenticationOptions { ServerCertificate = identity }, ct);
                var request = await Read<Request>(tls, ct);
                ct.ThrowIfCancellationRequested();
                if (request.Action == "play" && GamePort == 0) { await Write(tls, new Reply("World offline"), ct); return; }
                var reply = accounts.Run(request.Action == "play" ? request with { Action = "login" } : request, ((IPEndPoint)client.Client.RemoteEndPoint!).Address.ToString());
                if(reply.Characters is {Length:>0} ids)reply=reply with{Names=Names(GameRoot,ids)};
                if(request.Action=="status"&&reply.Status=="Online")reply=reply with{ServerName=ServerName,Online=Population,Limit=PlayerLimit};
                if (request.Action == "play" && reply.Token.Length > 0)
                {
                    lock(waiting){
                        if(TryAdmitPlayer()){admitted=true;Release(ip);}
                    }
                    if(!admitted){await Write(tls,new Reply("Server full"),ct);return;}
                    using var game = new TcpClient { NoDelay=true };
                    await game.ConnectAsync(IPAddress.Loopback, GamePort, ct);
                    await Write(tls, reply, ct);
                    timeout.CancelAfter(Timeout.Infinite);
                    await Game.Relay(tls, game.GetStream(), ct);
                }
                else await Write(tls, reply, ct);
            }
            catch (Exception e) when (e is InvalidDataException or IOException or SocketException or OperationCanceledException or JsonException or System.Security.Authentication.AuthenticationException or ArgumentException or ObjectDisposedException) { }
            finally { if(admitted)LeavePlayer();else Release(ip); }
        }
    }
    static async Task Write<T>(Stream stream, T value, CancellationToken ct)
    {
        byte[] data = JsonSerializer.SerializeToUtf8Bytes(value);
        await stream.WriteAsync(BitConverter.GetBytes(data.Length), ct);
        await stream.WriteAsync(data, ct);
    }
    static async Task<T> Read<T>(Stream stream, CancellationToken ct) where T : class
    {
        byte[] header = new byte[4];
        await stream.ReadExactlyAsync(header, ct);
        int size = BitConverter.ToInt32(header);
        if (size is < 1 or > 4096) throw new InvalidDataException();
        byte[] data = new byte[size];
        await stream.ReadExactlyAsync(data, ct);
        return JsonSerializer.Deserialize<T>(data) ?? throw new InvalidDataException();
    }
    public static async Task<Reply> Send(string host, int port, Request request, Func<string, bool> trust, Func<Stream, string, Task>? play = null, CancellationToken cancellation=default)
    {
        using var timeout = CancellationTokenSource.CreateLinkedTokenSource(cancellation);
        timeout.CancelAfter(10000);
        var ct = timeout.Token;
        using var client = new TcpClient { NoDelay=true };
        await client.ConnectAsync(host, port, ct);
        using var tls = new SslStream(client.GetStream(), false, (_, cert, _, _) => cert != null && trust(cert.GetCertHashString(HashAlgorithmName.SHA256)));
        await tls.AuthenticateAsClientAsync(new SslClientAuthenticationOptions { TargetHost = host }, ct);
        await Write(tls, request, ct);
        var result = await Read<Reply>(tls, ct);
        if (play != null && result.Token.Length > 0) await play(tls, result.Token);
        return result;
    }
    public void Dispose() { stop.Cancel(); listener.Stop(); identity.Dispose(); }
}
