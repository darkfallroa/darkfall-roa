using System.Net;
using System.Net.Sockets;
using System.Security.Authentication;
static class Proof
{
    public static async Task Run()
    {
        var root = Directory.CreateTempSubdirectory("Roa proof ");
        try
        {
            var path = Path.Combine(root.FullName, "accounts.db");
            string secret = Convert.ToHexString(RandomNumberGenerator.GetBytes(16));
            var register = new Request("register", "Sample", secret);
            var login = register with { Action = "login" };
            void Check(bool ok) { if (!ok) throw new InvalidOperationException(); }
            var table=Directory.CreateDirectory(Path.Combine(root.FullName,"state/dbgate/sql"));
            File.WriteAllText(Path.Combine(table.FullName,"login_characters.tsv"),"1\t1\t1\t50000\tRiver\tStone\t1\t1\t0\t1\n2\t1\t1\t50001\tMoon\tLight\t1\t1\t0\t1");
            var names=Gateway.Names(root.FullName,new[]{50000});
            Check(names.Count==1&&names[50000]=="River Stone");
            using(var page=new CancellationTokenSource(3000)){
                int polls=0;
                var rows=new List<Reply>();
                await ServerRefresh.Watch(async ct=>{
                    if(++polls==1)await Task.Delay(Timeout.Infinite,ct);
                    return new Reply("Online",Online:2,Limit:64);
                },(row,ms)=>{rows.Add(row);if(rows.Count==2)page.Cancel();},page.Token,20,60);
                Check(polls==2&&rows.Count==2&&rows[0].Status=="Offline"&&rows[1] is {Status:"Online",Online:2,Limit:64});
            }
            string pin;
            using (var accounts = new Accounts(path))
            using (var server = new Gateway(accounts, root.FullName, 49571, false))
            {
                Check(server.PlayerLimit==0);
                for(int i=0;i<80;i++)Check(server.TryAdmitPlayer());
                for(int i=0;i<80;i++)server.LeavePlayer();
                pin = server.Fingerprint;
                Task<Reply> Call(Request r) => Gateway.Send(IPAddress.Loopback.ToString(), 49571, r, h => h == pin);
                try { await Gateway.Send(IPAddress.Loopback.ToString(), 49571, login, h => h == "wrong"); Check(false); }
                catch (AuthenticationException) { }
                Check((await Call(register)).Status == "Registration closed");
                accounts.Open = true;
                Check((await Call(register)).Status == "Created");
                Check((await Call(register with { Name = "sample" })).Status == "Name taken");
                Check((await Call(login with { Password = secret + "x" })).Token == "");
                var reply = await Call(login);
                Check(accounts.Redeem(reply.Token) == 1 && accounts.Redeem(reply.Token) == null);
                Check((await Call(login with { Action = "change", NewPassword = secret + "!" })).Status == "Saved");
                Check((await Call(login)).Token == "");
                Check((await Call(login with { Password = secret + "!" })).Token.Length == 48);
                Check((await Call(login)).Status.StartsWith("Try again"));
            }
            using (var accounts = new Accounts(path))
            using (var server = new Gateway(accounts, root.FullName, 49571, false))
            {
                Check(server.Fingerprint == pin);
                Check(accounts.CharacterRequest("+Sample:50000") == "OK");
                Check(accounts.CharacterRequest("?Sample") == "1,50000");
                Check(accounts.CharacterRequest("+Sample:1") == "");
                Check(accounts.Run(new("register", "Second", secret), "host", true).Status == "Created");
                Check(accounts.CharacterRequest("+Second:50000") == "");
                using var target = new System.Net.Sockets.TcpListener(IPAddress.Loopback, 49572);
                target.Start();
                server.GamePort = 49572;
                async Task Echo(){
                    using var peer=await target.AcceptTcpClientAsync();
                    peer.NoDelay=true;
                    var data=new byte[4];
                    for(int i=0;i<550;i++){
                        await peer.GetStream().ReadExactlyAsync(data);
                        await peer.GetStream().WriteAsync(data);
                    }
                }
                async Task<double> Measure(int port){
                    using var sock=new TcpClient{NoDelay=true};
                    await sock.ConnectAsync(IPAddress.Loopback,port);
                    var network=sock.GetStream();
                    byte[] ping="PING"u8.ToArray(),response=new byte[4];
                    var samples=new List<double>();
                    for(int i=0;i<550;i++){
                        long start=System.Diagnostics.Stopwatch.GetTimestamp();
                        await network.WriteAsync(ping);
                        await network.ReadExactlyAsync(response);
                        if(i>=50)samples.Add(System.Diagnostics.Stopwatch.GetElapsedTime(start).TotalMicroseconds);
                        Check(response.SequenceEqual(ping));
                    }
                    return samples.Order().ElementAt(250);
                }
                var baseline=Echo();
                double direct=await Measure(49572);
                await baseline;
                var echo=Echo();
                bool passed = false;
                await Gateway.Send(IPAddress.Loopback.ToString(), 49571, login with { Action = "play", Password = secret + "!" }, h => h == pin, async (stream, ticket) =>
                {
                    var handoff = Game.Handoff("Sample", ticket, 49573);
                    Check(handoff.Length == 272 && handoff[204] == ticket[0] && handoff[252] == 0 && BitConverter.ToInt32(handoff, 24) == 49573);
                    using var ingress=new TcpListener(IPAddress.Loopback,49573);
                    ingress.Start();
                    var measured=Measure(49573);
                    using var local=await ingress.AcceptTcpClientAsync();
                    local.NoDelay=true;
                    await Game.Relay(local.GetStream(),stream,CancellationToken.None);
                    var routed=await measured;
                    if(Directory.Exists("local/dev"))File.WriteAllText("local/dev/relay-us.txt",$"{direct:F2} {routed:F2} {routed-direct:F2}");
                    passed=true;
                }).WaitAsync(TimeSpan.FromSeconds(10));
                Check(passed);
                await echo;
                var signedIn = accounts.Run(login with { Password = secret + "!" }, "local");
                Check(accounts.Run(new("status",Version:2),"check").Status=="Version differs");
                var resume=new Request("login","Sample",Session:signedIn.Session);
                Check(accounts.Run(resume,"check").Status=="Authenticated");
                Check(accounts.Run(resume with{Action="logout"},"check").Status=="Signed out");
                Check(accounts.Run(resume,"check").Status=="Sign in again");
                signedIn=accounts.Run(login with{Password=secret+"!"},"local");
                Check(signedIn.Token.Length == 48 && signedIn.Characters!.SequenceEqual(new[] { 50000 }));
                if (File.Exists("local/dev/java/bin/java.exe"))
                {
                    using var bridge = new TicketPipe(accounts);
                    var info = new System.Diagnostics.ProcessStartInfo(Path.GetFullPath("local/dev/java/bin/java.exe"))
                    {
                        CreateNoWindow = true,
                        UseShellExecute = false,
                        Arguments = "-Droa.pipe=" + bridge.Id + " -cp local/dev/overlay;local/dev/cutoff;local/dev/test1048.jar dfhost.frontend.TicketBridge"
                    };
                    using var child = System.Diagnostics.Process.Start(info)!;
                    if (!child.WaitForExit(10000)) { child.Kill(); throw new TimeoutException(); }
                    Check(child.ExitCode == 0);
                }
            }
            using(var records=new Accounts(path)){
                Check(records.CharacterRequest("?Sample")=="1,50000");
                Check(records.Run(new("level","Sample","","15"),"operator",true).Status=="Saved for next login");
                Check(records.Level("Sample")==15);
                Check(records.Search("amp").Single() is { Characters:1,GM:15 });
                Check(records.Run(new("ban","Sample"),"operator",true).Status=="Saved");
                Check(records.CharacterRequest("?Sample")=="");
                Check(records.Run(login with{Password=secret+"!"},"user").Token=="");
                Check(records.Run(new("unban","Sample"),"operator",true).Status=="Saved");
                Check(records.Run(new("reset","Sample",secret),"operator",true).Status=="Password reset");
                Check(records.Run(login,"user").Token.Length==48);
            }
            var state = root.CreateSubdirectory("state");
            var marker = Path.Combine(state.FullName, "sample");
            File.WriteAllText(marker, "before");
            var snapshot = Backup.Save(root.FullName, root.FullName);
            File.WriteAllText(marker, "after");
            Backup.Restore(root.FullName, root.FullName, snapshot);
            Check(File.ReadAllText(marker) == "before");
        }
        finally { root.Delete(true); }
    }
}
