using System.Net.Security;
using System.Net.Sockets;
using System.Net;
using System.IO.MemoryMappedFiles;
using System.Text;
using System.Xml.Linq;
using System.Diagnostics;
static class Game
{
    public static byte[] Handoff(string name, string token, int port, uint character = 0)
    {
        if (name.Length is < 3 or > 24 || token.Length != 48 || port is < 1024 or > 65535) throw new ArgumentException();
        var data = new byte[272];
        void Put(int offset, uint value) => BitConverter.GetBytes(value).CopyTo(data, offset);
        Put(0, 65536); Put(4, 1); Put(8, character);
        data[16] = 2; data[18] = (byte)(port >> 8); data[19] = (byte)port;
        IPAddress.Loopback.GetAddressBytes().CopyTo(data, 20);
        Put(24, (uint)port);
        Encoding.ASCII.GetBytes("Darkfall Roa").CopyTo(data, 28);
        Encoding.ASCII.GetBytes(name).CopyTo(data, 72);
        Encoding.ASCII.GetBytes(token).CopyTo(data, 204);
        return data;
    }
    public static async Task Relay(Stream a, Stream b, CancellationToken ct)
    {
        using var cancel = CancellationTokenSource.CreateLinkedTokenSource(ct);
        var forward = a.CopyToAsync(b, cancel.Token);
        var backward = b.CopyToAsync(a, cancel.Token);
        await Task.WhenAny(forward, backward);
        cancel.Cancel();
        try { await Task.WhenAll(forward, backward); } catch (OperationCanceledException) { }
    }
    public static string Render(string root,int width,int height,bool fullscreen)
    {
        string At(string path)=>Path.Combine(root,path);
        var client=At("client");
        var config = XDocument.Load(At("client/client-template.xml"));
        foreach (var a in config.Descendants().Attributes()) a.Value = a.Value.Replace("CLIENT_ROOT", client);
        foreach (var node in config.Descendants())
        {
            var value = node.Name.LocalName switch
            {
                "Width" or "ResolutionWidth" => width.ToString(),
                "Height" or "ResolutionHeight" => height.ToString(),
                "FullScreen" => fullscreen ? "true" : "false",
                _ => null
            };
            if (value != null) (node.Element("SFInteger") ?? node).SetAttributeValue("Value", value);
        }
        foreach (var folder in new[] { "temp", "userdata", "logs" }) Directory.CreateDirectory(Path.Combine(client, folder));
        string path = At("client/temp/runtime.xml");
        config.Save(path);
        var xml=XDocument.Load(path);
        if(xml.ToString().Contains("CLIENT_ROOT"))throw new InvalidDataException("Unresolved client folder");
        foreach(var attr in xml.Descendants().Attributes()){
            int index=attr.Value.IndexOf(client,StringComparison.OrdinalIgnoreCase);
            if(index<0)continue;
            var target=attr.Value[index..];
            if(attr.Name.LocalName=="Filename")target=Path.GetDirectoryName(target)!;
            if(attr.Name.LocalName=="ArchiveName")target+=".sfai";
            if(!File.Exists(target)&&!Directory.Exists(target))throw new FileNotFoundException("Missing "+Path.GetFileName(target));
        }
        foreach(var item in new[]{"client/darkfall.exe","client/filekeys.xml","jre/bin/server/jvm.dll","client/data/dfdata.sfai"}
            .Concat(Enumerable.Range(0,307).Select(i=>$"client/data/dfdata_{i:D4}.sfad")))
            if(!File.Exists(At(item))||new FileInfo(At(item)).Length==0)throw new FileNotFoundException("Missing "+Path.GetFileName(item));
        return path;
    }
    public static async Task Play(Stream tunnel, string root, string name, string token, int width, int height, bool fullscreen, uint character)
    {
        string At(string path) => Path.Combine(root, path);
        var jre = At("jre/bin");
        var client = At("client");
        var path=Render(root,width,height,fullscreen);
        using var listener = new TcpListener(IPAddress.Loopback, 49573);
        listener.Start(1);
        using var map = MemoryMappedFile.CreateNew("SFLOBBY_LOGININFO_DATA", 272);
        using var view = map.CreateViewAccessor();
        using var evt = new EventWaitHandle(false, EventResetMode.ManualReset, "SFLOBBY_LOGININFO_EVENT", out bool created);
        if (!created) throw new IOException();
        view.WriteArray(0, Handoff(name, token, 49573, character), 0, 272);
        var start = new ProcessStartInfo(At("client/darkfall.exe")) { WorkingDirectory = client, UseShellExecute = false, CreateNoWindow=true, RedirectStandardOutput=true, RedirectStandardError=true };
        start.ArgumentList.Add("-c"); start.ArgumentList.Add(path);
        start.Environment["PATH"] = string.Join(';', client, Path.Combine(jre, "server"), jre, Environment.SystemDirectory);
        start.Environment["TEMP"] = start.Environment["TMP"] = At("client/temp");
        start.Environment["ROA_LOCAL_PROFILE"] = name + "-" + character;
        foreach (var key in new[] { "USERPROFILE", "LOCALAPPDATA", "APPDATA" }) start.Environment[key] = At("client/userdata");
        using var log=TextWriter.Synchronized(new StreamWriter(At("client/logs/game.log"),false){AutoFlush=true});
        using var game=new Process{StartInfo=start};
        void Line(object sender,DataReceivedEventArgs e){if(e.Data!=null)try{log.WriteLine(e.Data);}catch(IOException){}catch(ObjectDisposedException){}}
        game.OutputDataReceived+=Line;game.ErrorDataReceived+=Line;
        game.Start();game.BeginOutputReadLine();game.BeginErrorReadLine();
        using var timeout = new CancellationTokenSource(TimeSpan.FromMinutes(8));
        var connected=listener.AcceptTcpClientAsync(timeout.Token).AsTask();
        if(await Task.WhenAny(connected,game.WaitForExitAsync())!=connected)
            throw new InvalidOperationException("Game stopped before connecting.");
        using var local=await connected;
        local.NoDelay=true;
        listener.Stop();
        try{await Relay(local.GetStream(), tunnel, CancellationToken.None);}
        catch(IOException){if(!game.HasExited)await Task.WhenAny(game.WaitForExitAsync(),Task.Delay(8000));if(!game.HasExited)throw;}
        await game.WaitForExitAsync();
    }
}
