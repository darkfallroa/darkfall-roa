using System.Diagnostics;
using System.Net;
using System.Net.Sockets;

static class FrontendProof
{
    static async Task Delayed(Stream a,Stream b,int milliseconds,CancellationToken ct){
        using var cancel=CancellationTokenSource.CreateLinkedTokenSource(ct);
        async Task Pump(Stream from,Stream to){
            var queue=System.Threading.Channels.Channel.CreateBounded<(byte[],long)>(256);
            async Task Read(){
                try{
                    while(true){
                        byte[] data=new byte[16384];
                        int count=await from.ReadAsync(data,cancel.Token);
                        if(count==0)break;
                        await queue.Writer.WriteAsync((data[..count],Environment.TickCount64+milliseconds),cancel.Token);
                    }
                }finally{queue.Writer.TryComplete();}
            }
            var producer=Read();
            await foreach(var (packet,due) in queue.Reader.ReadAllAsync(cancel.Token)){
                int wait=(int)(due-Environment.TickCount64);
                if(wait>0)await Task.Delay(wait,cancel.Token);
                await to.WriteAsync(packet,cancel.Token);
            }
            await producer;
        }
        var one=Pump(a,b);var two=Pump(b,a);
        await Task.WhenAny(one,two);cancel.Cancel();
        try{await Task.WhenAll(one,two);}catch(OperationCanceledException)when(!ct.IsCancellationRequested){}
    }
    public static async Task Run(Accounts accounts, string dev, string classes, bool enter=false)
    {
        using var gateway = new Gateway(accounts, Path.Combine(dev, "run"), 49578, false) { GamePort = World.GamePort };
        string log=Path.Combine(dev,"logs","frontend.log");
        long offset=new FileInfo(log).Length;
        if(enter){
            foreach(string f in new[]{"simulator-result-49577","simulator-result-49579","simulator-failure","peer-a.txt","peer-b.txt"})
                File.Delete(Path.Combine(dev,"run",f));
        }
        await Task.WhenAll(RunPlayer("Sample",49577),enter?RunPlayer("Observer",49579):Task.CompletedTask);
        if(enter){
            foreach(var (file,other) in new[]{("peer-a.txt","Observer"),("peer-b.txt","Sample")}){
                var ids=System.Text.Json.JsonSerializer.Deserialize<int[]>(File.ReadAllText(Path.Combine(dev,"run",file)));
                int expected=int.Parse(accounts.CharacterRequest("?"+other).Split(',')[1]);
                if(ids==null||!ids.Contains(expected))throw new InvalidDataException("Missing remote player");
            }
        }
        using var stream=File.Open(log,FileMode.Open,FileAccess.Read,FileShare.ReadWrite);
        stream.Position=offset;
        var lines=await new StreamReader(stream).ReadToEndAsync();
        if(lines.Contains(" is kicked by ")||enter&&(!lines.Contains("GM online count ")||!lines.Contains("GM denied player")))throw new InvalidDataException();
        async Task RunPlayer(string name,int port)
        {
        string password = Convert.ToHexString(RandomNumberGenerator.GetBytes(20));
        var registration=accounts.Run(new("register",name,password),"host",true);
        if(registration.Status!="Created" && (!enter||accounts.Run(new("reset",name,password),"host",true).Status!="Password reset"))throw new IOException();
        if(enter && accounts.Run(new("level",name,"",name=="Sample"?"15":"0"),"host",true).Status!="Saved for next login")throw new IOException();
        using var listener = new TcpListener(IPAddress.Loopback, port);
        listener.Start(1);
        int exit = -1;
        using var timeout = new CancellationTokenSource(enter?105000:20000);
        var reply = await Gateway.Send(IPAddress.Loopback.ToString(), 49578, new("play", name, password), h => h == gateway.Fingerprint, async (tunnel, ticket) =>
        {
            var info = new ProcessStartInfo(Path.Combine(dev, "java/bin/java.exe")) { WorkingDirectory = Path.Combine(dev, "run"), UseShellExecute = false, RedirectStandardInput = true, CreateNoWindow = true };
            info.ArgumentList.Add("-Ddfhost.proxy.catalogDir="+Path.Combine(dev,"catalog"));
            info.ArgumentList.Add("-cp");
            info.ArgumentList.Add((Environment.GetEnvironmentVariable("ROA_SIMULATOR_CLASSES") is string test?Path.GetFullPath(test)+";":"")+Path.Combine(dev, "overlay") + ";" + classes + ";" + Path.Combine(dev, "test1048.jar"));
            info.ArgumentList.Add("dfhost.frontend.LoginProof");
            info.ArgumentList.Add(name); info.ArgumentList.Add(port.ToString());
            if(enter)info.ArgumentList.Add(accounts.CharacterRequest("?"+name).Split(',').Skip(1).FirstOrDefault()??"0");
            using var child = Process.Start(info)!;
            try
            {
                await child.StandardInput.WriteLineAsync(ticket); child.StandardInput.Close();
                using var client = await listener.AcceptTcpClientAsync(timeout.Token);
                client.NoDelay=true;
                int delay=Environment.GetEnvironmentVariable("ROA_PROOF_RTT") switch{"300"=>150,"600"=>300,_=>0};
                try {
                    if(delay==0)await Game.Relay(client.GetStream(), tunnel, timeout.Token);
                    else await Delayed(client.GetStream(),tunnel,delay,timeout.Token);
                }catch(IOException e) when(e.InnerException is SocketException socket &&
                        (socket.SocketErrorCode==SocketError.ConnectionReset || socket.SocketErrorCode==SocketError.ConnectionAborted)){
                    // A simulator may have unread packets queued when it exits. Require its successful completion.
                    await child.WaitForExitAsync(timeout.Token).WaitAsync(TimeSpan.FromSeconds(2));
                    if(child.ExitCode!=0)throw;
                }
                await child.WaitForExitAsync(timeout.Token);
                exit = child.ExitCode;
                if(enter)File.WriteAllText(Path.Combine(dev,"run","simulator-result-"+port),exit.ToString());
            }
            finally { if (!child.HasExited) child.Kill(); }
        });
        if (exit != 0 || reply.Token.Length != 48 || (enter&&!accounts.CharacterRequest("?"+name).Contains(','))) throw new InvalidDataException();
    }
}
}
