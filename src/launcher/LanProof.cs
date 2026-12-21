using System.Net;
using System.Net.NetworkInformation;
using System.Net.Sockets;
static class LanProof
{
    public static IPAddress Address() => NetworkInterface.GetAllNetworkInterfaces()
        .Where(n => n.OperationalStatus == OperationalStatus.Up && n.NetworkInterfaceType is NetworkInterfaceType.Ethernet or NetworkInterfaceType.Wireless80211)
        .SelectMany(n => n.GetIPProperties().UnicastAddresses).Select(a => a.Address)
        .First(a => a.AddressFamily == AddressFamily.InterNetwork && !IPAddress.IsLoopback(a));
    public static async Task Run()
    {
        var address = Address();
        var temp = Directory.CreateTempSubdirectory("Roa LAN proof ");
        try
        {
            using var store = new Accounts(":memory:");
            var login = new Request("login", "Example", Convert.ToHexString(RandomNumberGenerator.GetBytes(20)));
            store.Run(login with { Action = "register" }, "admin", true);
            using var server = new Gateway(store, temp.FullName, 49575, false);
            foreach (int latency in new[] { 0, 300, 600 })
            {
                using var proxy = new TcpListener(address, 49576);
                proxy.Start();
                using var timer = new CancellationTokenSource(30000);
                var operation = Gateway.Send(address.ToString(), 49576, login, h => h == server.Fingerprint);
                using var input = await proxy.AcceptTcpClientAsync(timer.Token);
                if (!address.Equals(((IPEndPoint)input.Client.RemoteEndPoint!).Address)) throw new IOException();
                using var output = new TcpClient();
                await output.ConnectAsync(IPAddress.Loopback, 49575, timer.Token);
                async Task Copy(Stream a, Stream b)
                {
                    byte[] buf = new byte[65536];
                    while (true)
                    {
                        var n = await a.ReadAsync(buf, timer.Token);
                        if (n == 0) break;
                        await Task.Delay(latency / 2, timer.Token);
                        await b.WriteAsync(buf.AsMemory(0, n), timer.Token);
                    }
                }
                var forward = Copy(input.GetStream(), output.GetStream());
                var back = Copy(output.GetStream(), input.GetStream());
                var result = await operation.WaitAsync(timer.Token);
                if (store.Redeem(result.Token) == null) throw new InvalidOperationException();
                timer.Cancel();
                try { await Task.WhenAll(forward, back); } catch (OperationCanceledException) { }
            }
        }
        finally { temp.Delete(true); }
    }
}
