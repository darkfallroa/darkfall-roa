using System.Diagnostics;
using System.Net;

sealed class World(string root, string classes, string data, string pipe, int profile=0)
{
    public static readonly int PortBase=int.TryParse(Environment.GetEnvironmentVariable("ROA_PORT_BASE"),out var start)&&start>=49430&&start<=49600?start:49500;
    public static int GamePort=>PortBase+23;
    static string Ports(string value)=>System.Text.RegularExpressions.Regex.Replace(value,@"494(\d\d)",m=>(PortBase+int.Parse(m.Groups[1].Value)).ToString());
    readonly Dictionary<string, Process> children = new();
    public bool Running(string key)=>children.TryGetValue(key,out var child)&&!child.HasExited;
    public int PlayerCount=>int.TryParse(Online().Split(' ')[0],out int count)?count:0;
    public string Online()
    {
        try
        {
            string row = File.ReadLines(At("state/frontend_status.properties")).First(r => r.StartsWith("online="));
            return int.Parse(row[7..]) + " online";
        }
        catch { return "Online count unavailable"; }
    }
    readonly Stopwatch uptime=Stopwatch.StartNew();
    public long Memory => children.Values.Where(p=>!p.HasExited).Sum(p=>{try{p.Refresh();return p.WorkingSet64;}catch(InvalidOperationException){return 0L;}});
    public string Status => $"{uptime.Elapsed:hh\\:mm\\:ss} uptime   {Memory/1048576} MB   " + Online();
    string At(string name) => Path.GetFullPath(name, root);
    long frontendLogStart, persistenceLogStart;
    public bool Crashed=>children.Values.Any(p=>p.HasExited);
    public async Task WaitReady(){
        var peers=new HashSet<int>();
        var timeout=Stopwatch.StartNew();
        string path=At("logs/frontend.log");
        while(timeout.Elapsed<TimeSpan.FromMinutes(3)){
            if(Crashed)throw new IOException("World process stopped");
            if(File.Exists(path)){
                using var file=new FileStream(path,FileMode.Open,FileAccess.Read,FileShare.ReadWrite);
                if(file.Length<frontendLogStart)frontendLogStart=0;
                file.Position=frontendLogStart;
                using var reader=new StreamReader(file);
                peers.Clear();
                while(reader.ReadLine() is string line){
                    foreach(int id in new[]{101,102,300,400}){
                        if(line.Contains($"(node{id}): connected /"))peers.Add(id);
                        if(line.Contains($"(node{id}): link down"))peers.Remove(id);
                    }
                }
                if(peers.Count==4 && File.Exists(At("logs/gld101.log"))){
                    using var persistence=new FileStream(At("logs/gld101.log"),FileMode.Open,FileAccess.Read,FileShare.ReadWrite);
                    if(persistence.Length<persistenceLogStart)persistenceLogStart=0;
                    persistence.Position=persistenceLogStart;
                    using var startup=new StreamReader(persistence);
                    if(startup.ReadToEnd().Contains("handleStartupWorkerCompleted: Startup worker completed"))return;
                }
            }
            await Task.Delay(500);
        }
        throw new TimeoutException("Waiting for world links");
    }
    void Seed(){
        foreach(string item in new[]{"loot_boxes.properties","loot_cases.properties","worldbuilder-mob-aim.tsv",
                                     "quests/experience.xml","quests/premium-skins.tsv","quests/progression.tsv"}){
            var from=At("seed/"+item);
            var to=At("state/"+item);
            if(item=="quests/progression.tsv"&&File.Exists(to)&&File.Exists(from)){
                var digest=Convert.ToHexString(System.Security.Cryptography.SHA256.HashData(File.ReadAllBytes(to)));
                if(digest=="CB82C652A08315C596B52EEC62045AA9A8E3785C5C07709E90C94B9207DA3875"){
                    File.Copy(from,to+".upgrade",true);
                    File.Move(to+".upgrade",to,true);
                }
            }
            if(File.Exists(to)||!File.Exists(from))continue;
            Directory.CreateDirectory(Path.GetDirectoryName(to)!);
            File.Copy(from,to,false);
        }
    }
    public Process Start(string name)
    {
        if (children.TryGetValue(name, out var previous) && !previous.HasExited) throw new InvalidOperationException();
        foreach (var dir in new[] { "run", "run/config", "state/accounts", "state/dbgate", "logs" }) Directory.CreateDirectory(At(dir));
        if(name=="dbgate")Seed();
        var node = name switch
        {
            "stats102" => (15, 102, 102, "49402,49403,49404,49405", "1=@49421,104=@49401,103=@49401", "_stats", "2048m"),
            "gl300" => (9, 300, 300, "49406,49407,49408", "1=@49420,104=@49401,103=@49401,102=@49402", "", "6g"),
            "gld101" => (10, 101, 300, "49409,49410,49411", "300=@49406,102=@49403,104=@49401,103=@49401", "_gld", "2048m"),
            "ai400" => (11, 400, 300, "", "300=@49407,101=@49410,102=@49404,104=@49401,103=@49401,1=@49422", "_ai_full_agon", "10g"),
            "frontend" => (0, 0, 0, "300@49420,102@49421,400@49422", "101=@49409", "", "1024m"),
            "dbgate" => (0, 0, 0, "", "", "", "1024m"),
            _ => throw new ArgumentException()
        };
        var (mode, id, server, listen, peers, config, heap) = node;
        string ip = IPAddress.Loopback.ToString();
        var info = new ProcessStartInfo(At("java/bin/java.exe")) { WorkingDirectory = mode == 0 ? At("run") : data, CreateNoWindow = true, UseShellExecute = false };
        foreach (var key in new[] { "JAVA_TOOL_OPTIONS", "_JAVA_OPTIONS", "CLASSPATH" }) info.Environment.Remove(key);
        void Add(params string[] args) { foreach (var arg in args) info.ArgumentList.Add(arg); }
        void Set(string key, object value) => Add("-Ddfhost." + key + "=" + value);
        int mb=name switch{"ai400"=>5120,"gl300"=>1536,"gld101"=>768,"stats102"=>512,"frontend"=>512,_=>256};
        heap=(mb*(profile switch{1=>3,2=>4,_=>2})/2)+"m";
        Add("-Xmx" + heap);
        Set("df64host", name); Set("df64private", 1); Set("df64instance", "roa"); Set("disc.actorCollision", Path.GetFullPath("../data/actor_collision.bin", data));
        Set("combat.noSpellSurge", "true");
        Set("combat.jumpWhileCasting", "false");
        Set("melee.shortPvpReach", "true");
        Set("ai.casterRelease", "true");
        Set("ai.groundMobStability", "true");
        Set("ai.meleeRecoveryBrake", "true");
        Set("ai.patrolIdleRecovery", "true");
        Set("collisionOverlay", "off");
        Set("navmeshOverlay", "off");
        Set("ocean", "normal");
        Set("gank.seconds", "300");
        Set("gank.releaseSeconds", "3");
        Set("gankTimers.releaseSeconds", "3");
        Set("gankTimers.clientClock", "true");
        Set("handshake.noPingInAuth", "true");
        Set("movementClock.normalizeReceiverStep", "true");
        Set("worldEdit.dungeonGeometry",At("dungeon-geometry"));
        Set("createTimeoutMs",0);
        Set("mapshare.file",At("state/map_sharing.properties"));
        Set("ext.file",At("state/skill_extensions.properties"));
        Directory.CreateDirectory(At("state/plinko"));
        Set("plinko.dir",At("state/plinko"));
        Set("ubelenfau","false");
        Set("worldClock.file",At("state/world-clock.txt"));
        Set("recall.file",At("state/recall_cooldowns.properties"));
        Set("cityRights.file",At("state/clan_build_ranks.properties"));
        Set("parryDisabled.file",At("state/parry_disabled.properties"));
        var manifest=At("state/terrain-patch/manifest.json");
        if(File.Exists(manifest))Set("terrainRevision",Convert.ToHexString(SHA256.HashData(File.ReadAllBytes(manifest)))[..16].ToLowerInvariant());
        Set("worldEdit.file",At("state/world_edits.properties"));
        Set("testMobAim",At("state/worldbuilder-mob-aim.tsv"));
        Set("clientProfile", "roa64"); Set("roa64.recordTypes", At("catalog/record_types.csv"));
        var overlay = Path.GetFullPath("../data-overlay", data);
        if (Directory.Exists(overlay)) { Set("dataOverlay", overlay); Set("terrainOverlay", overlay); }
        Set("movementClock.receiverStepOffset", 0); Set("movementClock.rejectStale", "true");
        Set("accessLevel", 0); Set("trustClientCharacter", "false"); Set("allowEmptyPassword", "false");
        Set("movementClock.playerPlayback", "true"); Set("movementClock.mobPlayback", "true");
        Set("bindAddress", ip); Set("bind", ip); Set("voice", "false"); Set("chatcmd", "true");
        Set("home", At("run")); Set("configDir", At("run/config")); Set("basePath", data);
        Set("dataRoot", Path.Combine(data, "dfdata")); Set("proxy.catalogDir", At("catalog")); Set("retired",At("seed/retired.sha256"));
        Set("log", At("logs/" + name + ".log"));
        if (listen != "") Set("listenPort", Ports(listen));
        if (peers != "") Set("peers", Ports(peers).Replace("@", ip + ":"));
        if (mode != 0)
        {
            foreach (string flag in new[]{"disc.rayFan","ai.meleeReleaseAim","ai.cornerWaypoints","melee.faithful",
                "shooter.movingBodies","combat.rayReleasePose","ai.spellReleaseOrigin","ai.obstacleSteering",
                "ai.meleeContact","ai.projectileReleaseAim","combat.adaptiveRayView","combat.playerRayHistory",
                "combat.playerRayPlayback","combat.clientRayReports","combat.arrowReplay"}) Set(flag, "true");
            Set("mode", mode); Set("nodeId", id); Set("serverNodeId", server); Set("maxTicks", 0);
            Set("javaConfig", "xml-files/config/configuration_server_dfhost" + config + ".xml");
            Set("requestHandler", "dfhost.services.NativeServices");
            Set("spawnHealth.file", At("state/spawnhealth_" + name + ".tsv"));
            if (id == 300) { Set("tickHz", 128); Set("tick.pacing", "fixed"); }
            if (id == 101) { Set("gameLogicNodes", 300); Set("saveAllSeconds", 300); }
            if (id == 400) { Set("linkHello", "300,101,102"); Set("aiAnnounceDelayTicks", 500); }
        }
        if (name == "frontend")
        {
            var deny=At("run/config/ingress_deny.txt");
            File.WriteAllText(deny,"mode=enforce\n"+string.Join("\n",new[]{66,836,68,423,433,434,484,234,327,171,329,349,351,358,350,393,394,395,396,436,181,232,440,498,499,496,497,1220,41,1233,1322,1283,367,47})+"\n");
            var allow=At("run/config/ingress_allow.txt");
            File.WriteAllText(allow,"");
            Set("ingress.denyFile",deny);Set("ingress.allowFile",allow);
            var log=new FileInfo(At("logs/frontend.log"));
            frontendLogStart=log.Exists?log.Length:0;
            File.Delete(At("run/frontend.stop"));
            Add("-Droa.pipe=" + pipe); Set("clientPort", World.GamePort); Set("accounts", At("state/accounts/accounts.properties")); Set("autoCreateAccounts", "true"); Set("maxCharactersPerAccount", 3);
            Set("filekeys", At("filekeys.xml")); Set("recordTypes", At("catalog/proxy_table.csv"));
            Set("statusFile", At("state/frontend_status.properties")); Set("stopFile", At("run/frontend.stop"));
        }
        if (!File.Exists(At("overlay/dfhost/frontend/TicketBridge.class")) || !File.Exists(At("overlay/dfhost/frontend/FrontendHost.class"))) throw new FileNotFoundException();
        Add("-cp", At("overlay") + ";" + classes + ";" + At("test1048.jar"), name switch { "dbgate" => "dfhost.dbgate.StockGate", "frontend" => "dfhost.frontend.FrontendHost", _ => "dfhost.Main" });
        if (name == "dbgate") Add(Ports("listen=49401"), "dir=" + At("state/dbgate"), "accounts=" + At("state/accounts/accounts.properties"), "log=" + At("logs/dbgate.log"));
        if(name=="gld101"){
            var prior=new FileInfo(At("logs/gld101.log"));
            persistenceLogStart=prior.Exists?prior.Length:0;
        }
        var child = Process.Start(info)!; children[name] = child;
        if (!child.HasExited) child.PriorityClass = ProcessPriorityClass.BelowNormal;
        return child;
    }
    public async Task SaveAndStop()
    {
        if (children.TryGetValue("frontend", out var front) && !front.HasExited)
        {
            File.WriteAllText(At("run/frontend.stop"), "stop");
            var wait=front.WaitForExitAsync();
            for(int attempt=0;!wait.IsCompleted;attempt++){
                if(attempt>=24)throw new TimeoutException();
                await Task.WhenAny(wait,Task.Delay(5000));
                if(!front.HasExited && !File.Exists(At("run/frontend.stop")))File.WriteAllText(At("run/frontend.stop"),"stop");
            }
            await wait;
            await Task.Delay(TimeSpan.FromSeconds(90));
        }
        if (children.ContainsKey("gld101"))
        {
            string token = "s" + Guid.NewGuid().ToString("N");
            string path = At("logs/gld101.saveall") + ".";
            File.WriteAllText(path + "request", token);
            for (int i = 0; ; i++)
            {
                if (i >= 120) throw new TimeoutException();
                await Task.Delay(1000);
                if (!File.Exists(path + "done")) continue;
                var msg = File.ReadAllText(path + "done");
                if (!msg.Contains("token=" + token + " ")) continue;
                if (!msg.Contains("result=OK")) throw new IOException();
                break;
            }
        }
        if(children.Any(pair=>pair.Key!="frontend"&&pair.Value.HasExited))throw new IOException("A world service exited");
        StopOwned();
    }
    volatile bool stopping;
    public void StopOwned()
    {
        stopping=true;
        foreach (var child in children.Values.Reverse())
        {
            if (!child.HasExited) { child.Kill(); child.WaitForExit(); }
            child.Dispose();
        }
        children.Clear();
    }
    public static int Probe(string[] args)
    {
        var dev = Path.GetFullPath(args[1]);
        using var accounts = new Accounts(args.Contains("--enter-proof")?Path.Combine(dev,"simulator.db"):":memory:");
        using var bridge = new TicketPipe(accounts);
        var world = new World(dev, Path.GetFullPath(args[2]), Path.GetFullPath(args[3]), bridge.Id);
        try
        {
            foreach (var part in args.Skip(4).Where(x => x != "--login-proof" && x != "--enter-proof"))
            {
                var process = world.Start(part);
                if (process.WaitForExit(5000)) return 2;
                for(int n=0;!File.Exists(world.At("logs/" + part + ".log"));n++){
                    if(n>=60||process.WaitForExit(500))return 3;
                }
            }
            if (!world.children.Values.All(p => !p.HasExited)) return 4;
            if(args.Contains("frontend")){
                try{world.WaitReady().GetAwaiter().GetResult();}
                catch(Exception){return 7;}
            }
            long peak=world.Memory;
            var peaks=world.children.ToDictionary(k=>k.Key,k=>k.Value.WorkingSet64);
            bool unexpected=false;
            using var sampler=new Timer(_=>{try{
                peak=Math.Max(peak,world.Memory);
                foreach(var pair in world.children){
                    if(pair.Value.HasExited){if(!world.stopping&&pair.Key!="frontend")unexpected=true;continue;}
                    peaks[pair.Key]=Math.Max(peaks[pair.Key],pair.Value.WorkingSet64);
                }
            }catch{}},null,0,500);
            int result=0;
            if (args.Contains("--login-proof") || args.Contains("--enter-proof"))
            {
                try { FrontendProof.Run(accounts, dev, Path.GetFullPath(args[2]),args.Contains("--enter-proof")).GetAwaiter().GetResult(); }
                catch (Exception e) { File.WriteAllText(world.At("run/simulator-failure"),e.GetType().Name+" "+e.InnerException?.GetType().Name+" "+(e.InnerException as System.Net.Sockets.SocketException)?.SocketErrorCode);result=6; }
            }
            if (args.Contains("frontend"))
            {
                try { world.SaveAndStop().GetAwaiter().GetResult(); }
                catch (Exception) { return 5; }
                sampler.Dispose();File.WriteAllText(world.At("run/parts.json"),System.Text.Json.JsonSerializer.Serialize(peaks));File.WriteAllText(world.At("run/working-set.txt"),peak.ToString());
                if(unexpected)return 8;
            }
            return result;
        }
        finally { world.StopOwned(); }
    }
}
