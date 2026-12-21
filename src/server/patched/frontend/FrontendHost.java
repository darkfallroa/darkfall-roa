package dfhost.frontend;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

import dfhost.cluster.NodeLink;
import dfhost.net.FrontendListener;
import dfhost.net.Handshake;
import dfhost.net.Record;
import dfhost.net.ServerSideHandshake;
import dfhost.net.TransportPackets;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import dfhost.proxy.Roa64WorldEntry;

public final class FrontendHost implements ServerSideHandshake.SetupHook, FrontendListener.ApplicationHandler,
        FrontendListener.CloseHandler, NodeLinks.Sink {

    public static final class Config {
        public int clientPort = 21000;
        public String bind = java.net.InetAddress.getLoopbackAddress().getHostAddress();

        public int nodeId = 1;
        public String peers = "";
        public String listen = "";



        public File accountsFile = new File(dfhost.Home.path("Source/server_host/accounts/accounts.properties"));
        public boolean autoCreateAccounts = true;

        public boolean trustClientCharacter = false;

        public String clientCheck = "warn";

        public File patchRoot = new File(dfhost.Home.path("dist/patchroot"));

        public int accessLevel = 0;
        public long gldGuid = Guid.make(101, 8, 8);

        public long frontendGuid = Guid.make(1, 1800, 1);
        public long gldTimeoutMs = 5000;

        public boolean gldFallback = false;
        public int defaultServerNode = 300;

        public String cmqOn = "setup";
        public int clientNodeMin = 1024, clientNodeMax = 2047;
        public boolean rabbit = false;
        public String fileKeysXml = dfhost.Home.path("Build/All/Bin/standalone.xml");
        public String logFile = dfhost.Home.path("data/frontend_host.log");

        public String recordTypesCsv = dfhost.Home.path("Source/catalog/proxy_table.csv");
        public String setupText = "";

        public boolean decodeAll = false;

        public boolean logFrames = false;
        public boolean logRecords = false;
        public boolean echoToStdout = true;
        public int dumpBytes = 32;
        public long fileKeyDelayMs = 300;
        public int maxSeconds = 0;

        public boolean bounces = true;

        public int bounceRate = 200;

        public String broadcastNodes = "";

        public File statusFile = null;
        public long statusIntervalMs = 10000;

        public int maxCharactersPerAccount = AccountStore.maxCharactersPerAccount();

        public long createTimeoutMs = 60000;

        public static Config fromSystemProperties() {
            Config c = new Config();
            c.clientPort = Integer.getInteger("dfhost.clientPort", c.clientPort);
            c.bind = java.net.InetAddress.getLoopbackAddress().getHostAddress();
            c.nodeId = Integer.getInteger("dfhost.nodeId", c.nodeId);
            c.peers = System.getProperty("dfhost.peers", c.peers);
            c.listen = System.getProperty("dfhost.listenPort", c.listen);
            c.accountsFile = new File(System.getProperty("dfhost.accounts", c.accountsFile.getPath()));
            c.autoCreateAccounts = bool("dfhost.autoCreateAccounts", c.autoCreateAccounts);
            c.trustClientCharacter = false;
            c.clientCheck = System.getProperty("dfhost.clientCheck", c.clientCheck).trim().toLowerCase(java.util.Locale.ROOT);
            c.patchRoot = new File(System.getProperty("dfhost.patchRoot", c.patchRoot.getPath()));
            c.accessLevel = Integer.getInteger("dfhost.accessLevel", c.accessLevel);
            c.gldGuid = Guid.parse(System.getProperty("dfhost.gldAddress", "101,8,8"));
            c.frontendGuid = Guid.parse(System.getProperty("dfhost.frontendGuid", c.nodeId + ",1800,1"));
            c.gldTimeoutMs = Long.getLong("dfhost.gldTimeoutMs", c.gldTimeoutMs);
            c.gldFallback = bool("dfhost.gldFallback", c.gldFallback);
            c.defaultServerNode = Integer.getInteger("dfhost.defaultServerNode", c.defaultServerNode);
            c.cmqOn = System.getProperty("dfhost.cmqOn", c.cmqOn);
            String range = System.getProperty("dfhost.clientNodeRange");
            if (range != null) {
                String[] r = range.split("-");
                c.clientNodeMin = Integer.parseInt(r[0].trim());
                c.clientNodeMax = Integer.parseInt(r[1].trim());
            }
            c.rabbit = "rabbit".equalsIgnoreCase(System.getProperty("dfhost.cipher", "rc4"));
            c.fileKeysXml = System.getProperty("dfhost.filekeys", c.fileKeysXml);
            c.logFile = System.getProperty("dfhost.log", c.logFile);
            c.recordTypesCsv = System.getProperty("dfhost.recordTypes", c.recordTypesCsv);
            if (c.recordTypesCsv != null && c.recordTypesCsv.length() == 0) {
                c.recordTypesCsv = null;
            }
            c.setupText = System.getProperty("dfhost.setupText", c.setupText);
            c.decodeAll = bool("dfhost.decodeAll", c.decodeAll);
            c.logRecords = bool("dfhost.logRecords", c.logRecords);
            c.logFrames = bool("dfhost.logFrames", c.logRecords);
            c.echoToStdout = bool("dfhost.log.console", c.echoToStdout);
            c.dumpBytes = Integer.getInteger("dfhost.dump", c.dumpBytes);
            c.fileKeyDelayMs = Long.getLong("dfhost.filekeyDelay", c.fileKeyDelayMs);
            c.maxSeconds = Integer.getInteger("dfhost.maxSeconds", c.maxSeconds);
            c.bounces = bool("dfhost.bounces", c.bounces);
            c.bounceRate = Integer.getInteger("dfhost.bounceRate", c.bounceRate);
            c.broadcastNodes = System.getProperty("dfhost.broadcastNodes", c.broadcastNodes);
            String sf = System.getProperty("dfhost.statusFile", dfhost.Home.path("data/frontend_status")
                    + (c.clientPort == 21000 ? "" : "_" + c.clientPort) + ".properties");
            c.statusFile = sf.length() == 0 ? null : new File(sf);
            c.statusIntervalMs = Math.max(1000L, Long.getLong("dfhost.statusIntervalMs", c.statusIntervalMs));
            c.createTimeoutMs = Math.max(0L, Long.getLong("dfhost.createTimeoutMs", c.createTimeoutMs));
            return c;
        }

        private static boolean bool(String k, boolean def) {
            String v = System.getProperty(k);
            return v == null ? def : v.length() == 0 || Boolean.parseBoolean(v);
        }
    }

    private final Config cfg;
    private final int gldNode;
    private FrontendListener listener;
    private NodeLinks links;
    private Msgs msgs;
    private AccountStore store;
    private final Map<Integer, ClientSession> sessions = new ConcurrentHashMap<Integer, ClientSession>();
    private final Map<ServerSideHandshake, ClientSession> byConn = new ConcurrentHashMap<ServerSideHandshake, ClientSession>();
    private final Map<String, AtomicLong> counters = new ConcurrentHashMap<String, AtomicLong>();
    private final MulticastGroups multicast = new MulticastGroups();
    private ConnectionSensors sensors;
    private final AtomicLong bounceWindowStart = new AtomicLong(), bouncesInWindow = new AtomicLong();
    private int nodeCursor;
    private volatile boolean stopped;

    private final Object loginLock = new Object();

    private final LoginGuard authGuard = new LoginGuard();

    public FrontendHost(Config cfg) {
        this.cfg = cfg;
        this.gldNode = Guid.node(cfg.gldGuid);
        this.nodeCursor = cfg.clientNodeMin;
    }

    public Config config() {
        return cfg;
    }

    public AccountStore accounts() {
        return store;
    }

    public FrontendListener listener() {
        return listener;
    }

    public NodeLinks links() {
        return links;
    }

    public Msgs msgs() {
        return msgs;
    }

    public ClientSession session(int nodeId) {
        return sessions.get(nodeId);
    }

    public List<ClientSession> sessions() {
        return new ArrayList<ClientSession>(sessions.values());
    }

    private boolean roa64Client;
    private dfhost.proxy.Roa64SpawnMarkers spawnMarkers;
    private dfhost.proxy.Roa64WorldEditMarkers worldEditMarkers;

    public synchronized void start() throws IOException {

        roa64Client = ServerSideHandshake.configuredAppVersion() == 0x29;
        if (roa64Client && !"false".equals(System.getProperty("dfhost.roa64.spawnMarkers"))) {
            try {
                spawnMarkers = dfhost.proxy.Roa64SpawnMarkers.load(new File(System.getProperty("dfhost.dataRoot", dfhost.Home.win("data\\dev\\dfdata"))));
                log("RoA monster map feed: " + spawnMarkers.size() + " markers, " + spawnMarkers.placements
                        + " world placements, " + spawnMarkers.empty + " empty definitions omitted");
            } catch (Exception error) {
                throw new IOException("Cannot load RoA monster map feed", error);
            }
        }
        if (roa64Client && System.getProperty("dfhost.worldEdit.file") != null) {
            try {
                worldEditMarkers = new dfhost.proxy.Roa64WorldEditMarkers(
                        new File(System.getProperty("dfhost.worldEdit.file")),
                        new File(System.getProperty("dfhost.dataRoot", dfhost.Home.win("data\\dev\\dfdata"))));
            } catch (Exception error) {
                throw new IOException("Cannot load saved world editor map feed", error);
            }
            try {
                worldEditMarkers.refresh();
                log("RoA shared world editor map feed: " + worldEditMarkers.snapshot().size() + " saved objects");
            } catch (Exception error) {
                log("RoA shared world editor map feed pending; will retry without blocking login: " + error);
            }
        }
        store = new AccountStore(cfg.accountsFile, cfg.accessLevel);
        store.setLog(new StoreLog());
        msgs = new Msgs(new ProxyCodec(ProxyTable.loadDefault()));
        ingress = new IngressPolicy(new Msgs(new ProxyCodec(msgs.codec().table())), gldNode);
        FrontendListener.Options o = new FrontendListener.Options();
        o.port = cfg.clientPort;
        o.bind = cfg.bind;
        o.logFile = cfg.logFile;
        o.fileKeysXml = cfg.fileKeysXml;
        o.rabbit = cfg.rabbit;
        o.serverNodeId = cfg.nodeId;
        o.clientNodeIdBase = cfg.clientNodeMin;
        o.proxyTable = cfg.recordTypesCsv;
        o.dumpBytes = cfg.dumpBytes;
        o.fileKeyDelayMs = cfg.fileKeyDelayMs;
        o.setupText = cfg.setupText;
        o.echoToStdout = cfg.echoToStdout;
        o.logRecords = cfg.logRecords;
        o.secretProvider = new ServerSideHandshake.SecretProvider() {
            public List<String> secretsFor(String accountName) {
                return FrontendHost.this.secretsFor(accountName);
            }
        };
        o.setupHook = this;
        o.authGuard = authGuard;
        listener = new FrontendListener(o);
        listener.setApplicationHandler(this);
        listener.setCloseHandler(this);
        log("Frontend host node" + cfg.nodeId + ": gld " + Guid.str(cfg.gldGuid) + ", own GUID " + Guid.str(cfg.frontendGuid)
                + ", " + store.size() + " accounts in " + store.file() + ", client nodes " + cfg.clientNodeMin + ".."
                + cfg.clientNodeMax + ", cmq on " + cfg.cmqOn + ", gld timeout " + cfg.gldTimeoutMs + " ms"
                + (cfg.gldFallback ? " (fallback jE(M))" : "") + ", auto-create accounts " + cfg.autoCreateAccounts
                + ", accounts re-read live when the file changes" + (cfg.statusFile == null ? "" : ", status file " + cfg.statusFile));
        if (clockModesSet()) log("clock modes: " + clockModes().replace('\n', ' '));
        sensors = new ConnectionSensors(this, msgs, cfg.nodeId, new SensorOut());
        links = new NodeLinks(cfg.nodeId, cfg.peers, cfg.listen, this);
        sensors.start();
        listener.start();
        if (spawnMarkers != null || worldEditMarkers != null || roa64Client) {
            Thread markers = new SpawnMarkerWriter();
            markers.setDaemon(true);
            markers.start();
        }
        if (cfg.statusFile != null) {
            Thread t = new StatusWriter();
            t.setDaemon(true);
            t.start();
        }
        if (cfg.createTimeoutMs > 0) {
            Thread w = new CreateWatchdog();
            w.setDaemon(true);
            w.start();
        }
        log("characters per account: " + (cfg.maxCharactersPerAccount > 0 ? "at most " + cfg.maxCharactersPerAccount
                : "no limit") + " (dfhost.maxCharactersPerAccount); creation answer timeout " + cfg.createTimeoutMs + " ms");
        log(ingress.describe());
        for (String m : ingress.drainMessages()) log(m);
        log(authGuard.describe());
    }

    private final class StoreLog implements AccountStore.Log {
        public void log(String msg) {
            FrontendHost.this.log(msg);
        }
    }

    private final class SpawnMarkerWriter extends Thread {
        SpawnMarkerWriter() { super("roa-monster-map"); }
        public void run() {
            Map<ClientSession, dfhost.proxy.Roa64WorldEditMarkers.Delivery> deliveries =
                    new java.util.IdentityHashMap<ClientSession, dfhost.proxy.Roa64WorldEditMarkers.Delivery>();
            long refreshAt = 0, errorAt = 0;
            long skinRefreshAt=0;
            while (!stopped) {
                long now = System.currentTimeMillis();
                if(roa64Client&&now>=skinRefreshAt){
                    skinRefreshAt=now+1000;
                    try{dfhost.appearance.PremiumSkins.instance().refresh();
                        for(ClientSession s:sessions.values())synchronized(s){
                            if(s.state!=ClientSession.State.CONNECTED||s.conn.isClosed())continue;
                            List<Record> updates=new ArrayList<Record>();
                            for(dfhost.proxy.Roa64SkinFeed.Update update:s.skinFeed.pending(msgs.codec()))
                                updates.add(new Record(368,update.payload,update.source,update.destination));
                            if(!updates.isEmpty()){
                                s.conn.send(updates);s.recordsOut+=updates.size();
                                count("RoA live skin refresh delivered",updates.size()+" native appearance observer(s) on client node"+s.nodeId);
                            }
                        }
                    }catch(Exception error){if(now>=errorAt){errorAt=now+30000;count("RoA skin refresh failed",String.valueOf(error));}}
                }
                if (worldEditMarkers != null && now >= refreshAt) {
                    refreshAt = now + 1000;
                    try {
                        if (worldEditMarkers.refresh()) count("RoA world editor map changed",
                                worldEditMarkers.snapshot().size() + " saved markers; broadcasting to all in-world clients");
                    } catch (Exception error) {
                        if (now >= errorAt) {
                            errorAt = now + 30000;
                            count("RoA world editor map refresh failed", "Previous markers retained: " + error);
                        }
                    }
                    deliveries.keySet().retainAll(sessions.values());
                }
                for (ClientSession s : sessions.values()) {
                    if (s.state == ClientSession.State.CLOSED || s.conn.isClosed()) { deliveries.remove(s); continue; }
                    try {
                        synchronized (s) {
                            if (s.spawnMarkersReadyAt == 0 || System.currentTimeMillis() < s.spawnMarkersReadyAt) continue;
                            List<Record> batch = new ArrayList<Record>();
                            int baselineSize = spawnMarkers == null ? 0 : spawnMarkers.size();
                            int prior = s.spawnMarkerCursor;
                            int end = Math.min(prior + 32, baselineSize);
                            for (int i = s.spawnMarkerCursor; i < end; i++)
                                batch.add(new Record(dfhost.proxy.Roa64SpawnMarkers.PROXY, spawnMarkers.payload(i), cfg.frontendGuid,
                                        dfhost.proxy.Roa64SpawnMarkers.destination(s.nodeId)));
                            dfhost.proxy.Roa64WorldEditMarkers.Delivery delivery = deliveries.get(s);
                            if (delivery == null) {
                                delivery = new dfhost.proxy.Roa64WorldEditMarkers.Delivery();
                                deliveries.put(s, delivery);
                            }
                            List<dfhost.proxy.Roa64WorldEditMarkers.Change> changes = java.util.Collections.emptyList();
                            if (worldEditMarkers != null && batch.size() < 32) {
                                changes = delivery.pending(worldEditMarkers.snapshot(), s.worldMarkerEpoch, 32 - batch.size());
                                for (dfhost.proxy.Roa64WorldEditMarkers.Change change : changes)
                                    batch.add(new Record(change.marker.proxy, change.payload(), cfg.frontendGuid,
                                            dfhost.proxy.Roa64SpawnMarkers.destination(s.nodeId)));
                            }
                            if (batch.isEmpty()) continue;
                            s.conn.send(batch);
                            s.recordsOut += batch.size();
                            s.spawnMarkerCursor = end;
                            delivery.acknowledge(changes);
                            if (end == baselineSize && prior < end) count("RoA monster map feed completed", "client node" + s.nodeId + ": " + end + " markers delivered");
                            if (!changes.isEmpty()) count("RoA world editor map delivered", "client node" + s.nodeId
                                    + ": " + changes.size() + " shared marker updates/removals, world epoch " + s.worldMarkerEpoch);
                        }
                    } catch (IOException error) {
                        s.spawnMarkersReadyAt = 0;
                        count("RoA monster map feed failed", "client node" + s.nodeId + ": " + error);
                    }
                }
                try { Thread.sleep(50); } catch (InterruptedException error) { return; }
            }
        }
    }

    private final class StatusWriter extends Thread {
        StatusWriter() {
            super("frontend-status");
        }

        public void run() {
            while (!stopped) {
                try {
                    writeStatus(true);
                } catch (Exception e) {
                    log("status file " + cfg.statusFile + " not written: " + e);
                }
                try {
                    Thread.sleep(cfg.statusIntervalMs);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

    public int onlineCount() {
        int n = 0;
        for (ClientSession s : sessions.values()) {
            if (s.state != ClientSession.State.CLOSED) {
                n++;
            }
        }
        return n;
    }

    private static final boolean MOB_PLAYBACK=Boolean.getBoolean("dfhost.ai.patrolIdleRecovery");
    private static final boolean PLAYER_PLAYBACK = Boolean.getBoolean("dfhost.movementClock.playerPlayback")
            && "roa".equals(System.getProperty("dfhost.df64instance"));
    private static final boolean MOB_SMOOTH = Boolean.getBoolean("dfhost.movementClock.mobPlayback")
            && "roa".equals(System.getProperty("dfhost.df64instance"));

    private static int mobPlaybackStep(ClientSession session,long destination,boolean roa64) {
        return mobPlaybackStep(roa64 && MOB_PLAYBACK,destination,session.conn.clockMillis());
    }

    static int mobPlaybackStep(boolean enabled,long destination,long connectionMs) {
        int space=Guid.os(destination);
        return enabled && space>=1100000 && space<1200000
                ?(int)Math.min(Integer.MAX_VALUE,Math.max(0L,connectionMs/40)):-1;
    }

    private static int connectionStep(ClientSession s) {
        return (int)Math.min(Integer.MAX_VALUE, Math.max(0L, s.conn.clockMillis() / 40));
    }

    private int positionStep(ClientSession s, long destination, int source, long now) {
        MovementClock clock = s.movementClock;
        if (roa64Client && PLAYER_PLAYBACK && clock.tracksPlayer(destination)) {
            long rtt = s.conn.stats().stabilizedRttMs();
            int mapped = clock.live(destination, source, now, connectionStep(s), rtt);
            if (rtt >= 40 && dfhost.services.ArrowReplay.ENABLED)
                clock.notePlayerFlightOffset(mapped, s.conn.clockMillis(), now);
            if (rtt > 0 && s.playerPlaybackTraceCount < 24) {
                s.playerPlaybackTraceCount++;
                log("RoA player playback: observer=" + s.nodeId + " mesh=" + Guid.str(destination) + " rtt=" + rtt
                        + "ms source=" + source + " mapped=" + mapped + " connectionStep=" + s.conn.clockMillis() / 40);
            }
            return mapped;
        }
        if (roa64Client && MOB_SMOOTH) {
            if (PlayerPlaybackClock.remoteMobMesh(s.nodeId, destination, -1)) clock.trackMob(destination);
            if (clock.tracksMob(destination))
                return clock.mobLive(destination, source, now, connectionStep(s), s.conn.stats().stabilizedRttMs());
        }
        return clock.live(destination, source, now, mobPlaybackStep(s,destination,roa64Client));
    }

    static boolean clockModesSet() {
        return Boolean.getBoolean("dfhost.movementClock.normalizeReceiverStep") || GankTimerClock.enabled();
    }

    static String clockModes() {
        return "movementClock.normalizeReceiverStep=" + Boolean.getBoolean("dfhost.movementClock.normalizeReceiverStep")
                + "\nmovementClock.receiverStepOffset=" + System.getProperty("dfhost.movementClock.receiverStepOffset", "100")
                + "\nmovementClock.npcPlayback=" + MOB_PLAYBACK
                + "\nmovementClock.testMobSmooth=" + MOB_SMOOTH
                + "\nmovementClock.playerPlayback=" + PLAYER_PLAYBACK
                + "\ngankTimers.clientClock=" + GankTimerClock.enabled()
                + "\ngankTimers.releaseSeconds=" + GankTimerClock.RELEASE_DELAY;
    }

    void writeStatus(boolean up) throws IOException {
        if (cfg.statusFile == null) {
            return;
        }
        if (up) {
            store.reloadIfChanged();
        }
        String text = "# dfhost Frontend status for the web gate (dfhost.webgate.AccountWeb); rewritten every " + cfg.statusIntervalMs
                + " ms\n" + "online=" + (up ? onlineCount() : 0) + "\ntime=" + System.currentTimeMillis() + "\nup=" + up
                + "\naccounts=" + store.size() + "\nintervalMs=" + cfg.statusIntervalMs + "\nclientPort=" + cfg.clientPort + "\n"
                + (clockModesSet() ? clockModes() + "\n" : "");
        File f = cfg.statusFile;
        if (f.getParentFile() != null) {
            f.getParentFile().mkdirs();
        }
        File tmp = new File(f.getPath() + ".tmp");
        java.io.OutputStream out = new java.io.FileOutputStream(tmp);
        try {
            out.write(text.getBytes("UTF-8"));
        } finally {
            out.close();
        }
        AccountStore.replace(tmp, f);
    }

    ConnectionSensors sensors() {
        return sensors;
    }

    private final class SensorOut implements ConnectionSensors.Out {
        public boolean deliver(int proxyId, byte[] payload, long src, long dst, String what) {
            return deliverOut(proxyId, payload, src, dst, what);
        }

        public void log(String msg) {
            FrontendHost.this.log(msg);
        }
    }

    public void stop() {
        synchronized (this) {
            if (stopped) {
                return;
            }
            stopped = true;
        }
        if (sensors != null) {
            sensors.stop();
        }
        if (listener != null) {
            listener.stop();
        }
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        log(report());
        try {
            writeStatus(false);
        } catch (Exception e) {

        }
        if (links != null) {
            links.close();
        }
    }

    public int clientPort() {
        return listener.localPort();
    }

    List<String> secretsFor(String accountName) {
        return TicketBridge.secrets(accountName);
    }

    private long baseStamp = Long.MIN_VALUE;
    private String baseId, baseVersion;

    synchronized String[] currentBase() {
        File mf = new File(cfg.patchRoot, "manifest.json");
        if (!mf.isFile()) {
            return null;
        }
        long st = mf.lastModified() * 31 + mf.length();
        if (st != baseStamp) {
            try {
                java.io.InputStream in = new java.io.FileInputStream(mf);
                java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
                java.io.ByteArrayOutputStream tail = new java.io.ByteArrayOutputStream();
                try {
                    byte[] buf = new byte[1 << 16];
                    int n;
                    while ((n = in.read(buf)) > 0) {
                        md.update(buf, 0, n);
                        tail.write(buf, 0, n);
                        if (tail.size() > (1 << 20)) {
                            byte[] t = tail.toByteArray();
                            tail.reset();
                            tail.write(t, t.length - 4096, 4096);
                        }
                    }
                } finally {
                    in.close();
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : md.digest()) {
                    sb.append(String.format("%02x", b & 0xff));
                }
                java.util.regex.Matcher vm = java.util.regex.Pattern.compile("\"version\"\\s*:\\s*\"([^\"]{1,100})\"")
                        .matcher(new String(tail.toByteArray(), "UTF-8"));
                String v = null;
                while (vm.find()) {
                    v = vm.group(1);
                }
                baseId = sb.substring(0, 16);
                baseVersion = v == null ? "?" : v;
                baseStamp = st;
            } catch (Exception e) {
                log("client check: cannot read " + mf + ": " + e);
                return null;
            }
        }
        return new String[] {baseId, baseVersion};
    }

    String clientVersionProblem(String name, String token, AccountStore.Account a) {
        if ("off".equals(cfg.clientCheck)) {
            return null;
        }
        String[] base = currentBase();
        if (base == null) {
            return null;
        }
        String t = token == null ? "" : token.trim();
        String why;
        if (t.startsWith("dfi1:")) {
            String v = t.substring(5);
            if (v.equals(base[0])) {
                return null;
            }
            if (v.equals("dev")) {
                if (a.accessLevel >= 15) {
                    log("client check: '" + name + "' plays a DEV install (staff account) - allowed");
                    return null;
                }
                why = "a developer install";
            } else {
                why = "client " + v;
            }
        } else {
            why = "no client version (an older launcher, or started without the launcher)";
        }
        log("client check: '" + name + "' has " + why + ", this server runs " + base[1] + " (" + base[0] + ") - "
                + ("strict".equals(cfg.clientCheck) ? "REFUSED" : "allowed (dfhost.clientCheck=" + cfg.clientCheck + ")"));
        if (!"strict".equals(cfg.clientCheck)) {
            return null;
        }
        return "This server runs client " + base[1] + ". Start the game with the Darkfall Roa launcher - it updates your game "
                + "files to exactly this version.";
    }

    public ServerSideHandshake.SetupValues beforeSetupResponse(ServerSideHandshake c, String name) {
        TransportPackets.ConnectionSetupRequest req = c.setupRequest();
        int lobbyM = req == null ? 0 : req.lobbyId;
        AccountStore.Account a;
        try {
            a = store.getOrCreate(name, cfg.autoCreateAccounts);
        } catch (IOException e) {
            log("account store write failed: " + e);
            return ServerSideHandshake.SetupValues.refuse("Account database error");
        }
        if (a == null) {
            return ServerSideHandshake.SetupValues.refuse("Unknown account");
        }

        String banned = dfhost.dbgate.AccountBans.refusal(store.file(), a.accountId);
        if (banned != null) {
            log("login '" + name + "' refused: " + banned);
            count("login refused: account banned", null);
            return ServerSideHandshake.SetupValues.refuse(banned);
        }

        String versionProblem = clientVersionProblem(name, req == null ? null : req.token, a);
        if (versionProblem != null) {
            return ServerSideHandshake.SetupValues.refuse(versionProblem);
        }

        int m = lobbyM;
        if (m != 0) {
            if (Guid.homeNode(m) < 0) {
                return ServerSideHandshake.SetupValues.refuse("Invalid character id " + m + " (use 0 to create a character)");
            }
            if (!a.owns(m)) {
                AccountStore.Account owner = store.ownerOf(m);
                if (owner != null || !cfg.trustClientCharacter) {
                    return ServerSideHandshake.SetupValues.refuse("Character " + m + " is not on account " + name
                            + " (characters " + a.characters() + "; 0 = create one)");
                }
                try {
                    store.addCharacter(name, m);
                    log("trustClientCharacter: character " + m + " recorded for account '" + name + "'");
                } catch (IOException e) {
                    log("account store write failed: " + e);
                }
            }
        }

        if (m == 0 && cfg.maxCharactersPerAccount > 0 && a.characters().size() >= cfg.maxCharactersPerAccount) {
            log("login '" + name + "' (character creation) refused: " + a.characters().size() + " character(s) "
                    + a.characters() + ", limit " + cfg.maxCharactersPerAccount);
            return ServerSideHandshake.SetupValues.refuse(
                    AccountStore.characterLimitMessage(a.characters().size(), cfg.maxCharactersPerAccount));
        }

        int access = TicketBridge.level(name);
        int nodeId;
        ClientSession s;

        synchronized (loginLock) {
            for (ClientSession other : sessions.values()) {
                if (other.account.accountId == a.accountId && other.state != ClientSession.State.CLOSED) {
                    count("login refused: account already connected", null);
                    return ServerSideHandshake.SetupValues.refuse("Account is already connected.");
                }
            }
            nodeId = allocateNode();
            if (nodeId < 0) {
                return ServerSideHandshake.SetupValues.refuse("Server full");
            }
            s = new ClientSession(c, nodeId, a, m, access);
            sessions.put(nodeId, s);
            byConn.put(c, s);
        }
        log("login '" + name + "' (gP " + a.accountId + ", M " + m + (m == 0 ? " = character creation" : ", home node "
                + Guid.homeNode(m)) + ") -> client node" + nodeId + "; asking the gld for the server node");
        int lf = queryServerNode(s);
        if (lf <= 0) {
            sessions.remove(nodeId);
            byConn.remove(c);
            s.state = ClientSession.State.CLOSED;
            return ServerSideHandshake.SetupValues.refuse("Login service unavailable");
        }
        if (links.hasLink(lf) && !links.isConnected(lf)) {

            sessions.remove(nodeId);
            byConn.remove(c);
            s.state = ClientSession.State.CLOSED;
            log("login '" + name + "' refused: the link to server node " + lf + " is down (GameLogic not running)");
            return ServerSideHandshake.SetupValues.refuse("The game world is restarting. Try again in a minute.");
        }
        s.serverNode = lf;
        if (m != 0 && lf != Guid.homeNode(m)) {
            log("WARNING: gld answered server node " + lf + " but character " + m + " belongs to node " + Guid.homeNode(m)
                    + " (jE(M)); the GL will compute a different SystemOSGUID for this client (login_sequence 3.1)");
        }
        ServerSideHandshake.SetupValues v = new ServerSideHandshake.SetupValues();
        v.clientNodeId = nodeId;
        v.value34 = lf;
        v.value38 = access;
        v.text = cfg.setupText;
        return v;
    }

    public void afterSetupResponse(ServerSideHandshake c) {
        ClientSession s = byConn.get(c);
        if (s == null) {
            return;
        }
        s.state = ClientSession.State.SETUP_SENT;
        log(s + ": 2008 sent (NodeID " + s.nodeId + ", ServerNodeID " + s.serverNode + ", access " + s.accessLevel
                + "), client system OS " + Guid.str(s.systemOsGuid()));
        if ("setup".equalsIgnoreCase(cfg.cmqOn)) {
            sendCmq(s, true);
        }
    }

    private synchronized int allocateNode() {
        int span = cfg.clientNodeMax - cfg.clientNodeMin + 1;
        for (int i = 0; i < span; i++) {
            int n = nodeCursor;
            nodeCursor = nodeCursor >= cfg.clientNodeMax ? cfg.clientNodeMin : nodeCursor + 1;
            if (!sessions.containsKey(n)) {
                return n;
            }
        }
        return -1;
    }

    private int queryServerNode(ClientSession s) {
        return queryServerNode(s,false);
    }

    private int queryServerNode(ClientSession s,boolean requireAssignment) {
        long t0 = System.currentTimeMillis();
        java.util.concurrent.CountDownLatch answer=s.gldAnswer;
        try {
            if (!links.hasLink(gldNode)) {
                log("no node link for the gld (node" + gldNode + "); configure -Ddfhost.peers=" + gldNode + "=host:port");
                return requireAssignment?-1:fallbackServerNode(s);
            }
            if (!links.awaitConnected(gldNode, cfg.gldTimeoutMs)) {
                log("node link to the gld (node" + gldNode + ") is not connected after " + cfg.gldTimeoutMs + " ms");
                return requireAssignment?-1:fallbackServerNode(s);
            }
            Object q = msgs.create(Msgs.P_GXB, cfg.frontendGuid, cfg.gldGuid);
            msgs.set(q, "gP", s.account.accountId);
            msgs.set(q, "M", s.characterId);
            msgs.set(q, "NodeID", s.nodeId);
            msgs.set(q, "lf", 0);
            NodeLink.Frame f = msgs.toFrame(q);
            links.send(gldNode, f);
            log(">> node" + gldNode + " " + msgs.describe(q) + " " + Guid.str(f.src) + " -> " + Guid.str(f.dst));
            long left = cfg.gldTimeoutMs - (System.currentTimeMillis() - t0);
            if (answer.await(Math.max(1, left), TimeUnit.MILLISECONDS)) {
                log("gld answered 269 for client node" + s.nodeId + ": lf = " + s.answeredServerNode + " after "
                        + (s.gldAnsweredAt - t0) + " ms");
                return s.answeredServerNode;
            }
            log("no 269 answer from the gld within " + cfg.gldTimeoutMs + " ms for client node" + s.nodeId);
            return requireAssignment?-1:fallbackServerNode(s);
        } catch (Exception e) {
            log("269 query failed: " + e);
            return requireAssignment?-1:fallbackServerNode(s);
        }
    }

    private int fallbackServerNode(ClientSession s) {
        if (!cfg.gldFallback) {
            return -1;
        }
        int n = s.characterId != 0 ? Guid.homeNode(s.characterId) : cfg.defaultServerNode;
        log("gldFallback: using server node " + n + " for client node" + s.nodeId);
        return n;
    }

    void sendCmq(ClientSession s, boolean connect) {
        try {
            Object m = msgs.create(Msgs.P_CMQ, cfg.frontendGuid, cfg.gldGuid);
            msgs.set(m, "gP", s.account.accountId);
            msgs.set(m, "gS", s.account.name);

            msgs.set(m, "dMT", "");
            msgs.set(m, "dMS", s.accessLevel >= 16);
            msgs.set(m, "M", s.characterId);
            msgs.set(m, "OO", "");
            msgs.set(m, "dMP", connect);
            msgs.set(m, "dMQ", Math.min(15, s.accessLevel));
            msgs.set(m, "NodeID", s.nodeId);

            msgs.set(m, "dMR", s.account.newbieProtection);
            NodeLink.Frame f = msgs.toFrame(m);
            if (!links.send(gldNode, f)) {
                log("cannot send 258 cmq: no link to node" + gldNode);
                return;
            }
            if (connect) {
                s.cmqConnectSent = true;
                s.state = ClientSession.State.CONNECTED;
            } else {
                s.cmqDisconnectSent = true;
            }
            log(">> node" + gldNode + " " + msgs.describe(m) + " " + Guid.str(f.src) + " -> " + Guid.str(f.dst));
        } catch (Exception e) {
            log("258 cmq failed: " + e);
        }
    }

    public void onRecord(ServerSideHandshake c, Record r) {
        ClientSession s = byConn.get(c);
        if (s == null) {
            count("client record without session", "drop " + r.type);
            return;
        }
        s.recordsIn++;

        String refused = ingress == null ? null : ingress.check(s.nodeId, r.type, r.src, r.dst, r.payload);
        if (refused != null && refuseIngress(s, r, refused)) return;

        if(s.nativeExistingEntry&&r.type==640&&r.src==Guid.make(s.nodeId,21,3)&&r.dst==cfg.gldGuid){
            count("native lobby existing character completion consumed",null);return;
        }
        if (roa64Client) {
            if(r.type==dfhost.proxy.Roa64HarvestNodes.WATCH||r.type==dfhost.proxy.Roa64HarvestNodes.UNWATCH){
                try{
                    if(s.characterId<=0||Guid.node(r.src)!=s.nodeId)throw new IllegalArgumentException("Unauthenticated node subscription");
                    byte[] body=dfhost.proxy.Roa64HarvestNodes.envelope(r.type,r.payload);
                    links.send(gldNode,new NodeLink.Frame(dfhost.proxy.Roa64HarvestNodes.INTERNAL,0,r.src,Guid.make(gldNode,8,1),body));
                }catch(Exception error){count("RoA node subscription refused",error.getMessage());}
                return;
            }
            if (r.type == dfhost.proxy.Roa64PetCollection.REQUEST) {
                try {
                    byte[] body = dfhost.proxy.Roa64PetCollection.authenticated(s.nodeId, s.characterId,
                            s.serverNode, s.account.accountId, r.src, r.dst, r.payload);
                    if (!links.send(s.serverNode, new NodeLink.Frame(dfhost.proxy.Roa64PetCollection.INTERNAL, 0, r.src, r.dst, body)))
                        throw new IllegalStateException("Pet collection server unavailable");
                    count("RoA pet collection request forwarded", null);
                } catch (Exception error) {
                    try {
                        sendToClient(s, dfhost.proxy.Roa64PetCollection.REPLY,
                                dfhost.proxy.Roa64PetCollection.reply(java.util.Collections.<String,String>emptyMap(), "", "pet_error_retry"),
                                r.dst, dfhost.proxy.Roa64PetCollection.clientManager(Guid.make(s.nodeId, 0, 0)));
                    } catch (Exception ignored) { }
                    count("RoA pet collection request refused", "Pet collection request refused: " + error.getMessage());
                }
                return;
            }
            if(dfhost.proxy.Roa64Store.handles(r.type)){
                try{
                    if(s.characterId<=0||Guid.node(r.src)!=s.nodeId||Guid.node(r.dst)!=s.serverNode||Guid.os(r.dst)!=s.characterId)
                        throw new IllegalArgumentException("Character service must target your own character");
                    byte[] body=dfhost.proxy.Roa64Store.envelope(r.type,s.account.accountId,r.payload);
                    if(!links.send(s.serverNode,new NodeLink.Frame(dfhost.proxy.Roa64Store.INTERNAL,0,r.src,r.dst,body)))
                        throw new IllegalStateException("Character server unavailable; your token was kept");
                    count("RoA character token request forwarded "+r.type,null);
                }catch(Exception error){
                    int response=r.type==dfhost.proxy.Roa64Store.NAME?dfhost.proxy.Roa64Store.NAME_REPLY:dfhost.proxy.Roa64Store.RACE_REPLY;
                    sendToClient(s,response,dfhost.proxy.Roa64Store.reply(false,error.getMessage()),r.dst,r.src);
                    count("RoA character token request refused","Character token request refused: "+error.getMessage());
                }
                return;
            }
            if (r.type == 649) {
                try {
                    if (!dfhost.proxy.Roa64Crafting.ownedTarget(s.nodeId,s.characterId,s.serverNode,r.src,r.dst))
                        throw new IllegalArgumentException("Crafting request must target its authenticated player");
                    r=new Record(r.type,dfhost.proxy.Roa64Crafting.request(msgs.codec(),r.payload,r.src,r.dst),r.src,r.dst);
                    count("RoA crafting menu request translated",null);
                }catch(Exception error){
                    count("RoA crafting menu request refused","RoA crafting menu refused: "+error.getMessage());return;
                }
            }
            if (r.type == 1374 || r.type == 1375) {
                try {
                    if (Guid.node(r.src) != s.nodeId || (Guid.node(r.dst) != s.serverNode && Guid.node(r.dst) != gldNode))
                        throw new IllegalArgumentException("Position query does not belong to this connection");
                    r = new Record(r.type, s.positionQueries.fromClient(msgs.codec(),r.type,r.payload,r.src,r.dst,System.nanoTime()/1000000),r.src,r.dst);
                    count("RoA position query input translated", null);
                } catch (Exception error) {
                    count("RoA position query refused", "position query refused: " + error.getMessage());
                    return;
                }
            }
            try {
                if (r.type == 669 || r.type == 577 || r.type == 929 || r.type == 1486) {
                    if (s.characterId <= 0 || Guid.os(r.dst) != s.characterId || Guid.node(r.dst) != s.serverNode)
                        throw new IllegalArgumentException("Action must target this player's game objects");
                    if (r.type == 1486 && (Guid.node(r.src) != s.nodeId || Guid.obj(r.dst) != 10023))
                        throw new IllegalArgumentException("Player command must target its authenticated player object");
                    byte[] translated = r.type == 669
                            ? dfhost.proxy.Roa64Actions.request(msgs.codec(), r.payload, r.src, r.dst)
                            : dfhost.proxy.Roa64Commands.request(msgs.codec(), r.type, r.payload, r.src, r.dst, s.accessLevel);
                    r = new Record(r.type, translated, r.src, r.dst);
                    count("RoA action/command translated " + r.type, null);
                } else if (dfhost.proxy.Roa64Chat.requestType(r.type)) {
                    r = new Record(r.type, dfhost.proxy.Roa64Chat.request(msgs.codec(), r.type, r.payload, r.src, r.dst), r.src, r.dst);
                    if (r.type == 230) {
                        Object chat = msgs.decode(r.type, r.payload, r.src, r.dst);
                        Object line = msgs.get(chat, "dNk");
                        if (line instanceof String && ((String)line).trim().toLowerCase(java.util.Locale.ROOT).startsWith("!gm")) {
                            if (Guid.node(r.src) != s.nodeId || s.characterId <= 0) return;
                            int command = GmCommand.parse(s.accessLevel, (String)line);
                            if (command < 0) log("GM denied player");
                            if (command == 0) log("GM online count " + sessions.size());
                            if (command > 0) {
                                for (ClientSession target : sessions.values()) {
                                    if (GmCommand.permits(s.accessLevel, s.characterId, command, target.accessLevel, target.characterId)) {
                                        target.conn.close();
                                        log("GM disconnected character " + command);
                                        break;
                                    }
                                }
                            }
                            return;
                        }
                        if (line instanceof String && ((String)line).startsWith(dfhost.cluster.RayContact.COMMAND)) {
                            if (Guid.node(r.src) == s.nodeId && dfhost.cluster.RayContact.receive(s, (String)line))
                                count("PvP ray contact received", null);
                            return;
                        }
                    }
                    count("RoA chat request translated", null);
                }
            } catch (Exception error) {
                count("RoA boundary request refused " + r.type, "RoA request " + r.type + " refused: " + error.getMessage());
                return;
            }
            if (dfhost.proxy.Roa64Party.requestType(r.type)) {
                try {
                    if (s.characterId <= 0 || Guid.os(r.dst) != s.characterId || Guid.obj(r.dst) != 50
                            || Guid.node(r.dst) != s.serverNode && Guid.node(r.dst) != gldNode)
                        throw new IllegalArgumentException("Party request does not target its own character");
                    r = new Record(r.type, dfhost.proxy.Roa64Party.request(msgs.codec(), r.type, r.payload, r.src, r.dst), r.src, r.dst);
                    count("RoA classic party request translated", "RoA party request " + r.type + " translated for character " + s.characterId);
                } catch (Exception error) {
                    count("RoA party request refused", "RoA party request refused: " + error.getMessage());
                    return;
                }
            }
            if (r.type == 749) {
                try {
                    if (s.characterId <= 0 || Guid.node(r.src) != s.nodeId
                            || Guid.node(r.dst) != s.serverNode || Guid.os(r.dst) != s.characterId)
                        throw new IllegalArgumentException("Confirmation must target the authenticated character session");
                    r = new Record(r.type, dfhost.proxy.Roa64Party.confirmationReply(msgs.codec(), r.payload, r.src, r.dst), r.src, r.dst);
                    count("RoA confirmation reply translated", null);
                } catch (Exception error) {
                    count("RoA confirmation reply refused", "RoA confirmation reply refused: " + error.getMessage());
                    return;
                }
            }
            if (r.type == 802) {
                try {
                    if (s.characterId <= 0 || Guid.node(r.src) != s.nodeId
                            || Guid.node(r.dst) != s.serverNode || Guid.os(r.dst) != s.characterId)
                        throw new IllegalArgumentException("Trade confirmation must target its own character session");
                    r = new Record(r.type, dfhost.proxy.Roa64Trade.accept(msgs.codec(), r.payload, r.src, r.dst), r.src, r.dst);
                    count("RoA trade acceptance translated", null);
                } catch (Exception error) {
                    count("RoA trade acceptance refused", "RoA trade acceptance refused: " + error.getMessage());
                    return;
                }
            }
            if (r.type == dfhost.proxy.Roa64Journal.REQUEST) {
                try {
                    dfhost.proxy.Roa64Journal.request(r.payload);
                    if (s.characterId <= 0 || Guid.node(r.src) != s.nodeId
                            || Guid.os(r.dst) != s.characterId || Guid.obj(r.dst) != 50
                            || Guid.node(r.dst) != s.serverNode && Guid.node(r.dst) != gldNode)
                        throw new IllegalArgumentException("Journal request does not belong to this character");
                    if (links.send(Guid.node(r.dst), new NodeLink.Frame(dfhost.proxy.Roa64Journal.INTERNAL, 0, r.src, r.dst, r.payload)))
                        count("RoA native journal request forwarded", null);
                } catch (Exception error) { count("RoA native journal request refused", "journal request refused: " + error.getMessage()); }
                return;
            }
            if (r.type == 561) {
                try {
                    if(Guid.node(r.src)!=s.nodeId || Guid.node(r.dst)!=s.serverNode || Guid.os(r.dst)!=s.characterId)
                        throw new IllegalArgumentException("Split must target the authenticated character inventory");
                    r=new Record(r.type,dfhost.proxy.Roa64Inventory.split(msgs.codec(),r.payload,r.src,r.dst),r.src,r.dst);
                    count("RoA item split translated",null);
                }catch(Exception error){count("RoA item split refused","RoA split refused: "+error.getMessage());return;}
            }
            if (r.type == 389) {
                try {
                    r = new Record(r.type, dfhost.proxy.Roa64Inventory.move(msgs.codec(), r.payload, r.src, r.dst,
                            s.nodeId,s.characterId,s.serverNode), r.src, r.dst);
                    count("RoA item-move request translated", null);
                } catch (Exception e) {
                    count("unsupported RoA item move refused", "RoA item move refused: " + e.getMessage());
                    return;
                }
            }
            if (r.type == 471) {
                try {
                    r = new Record(r.type, dfhost.proxy.Roa64Skills.request(msgs.codec(), r.payload, r.src, r.dst), r.src, r.dst);
                    if (s.recallTraceCount < 32) {
                        Object skill = msgs.decode(r.type, r.payload, r.src, r.dst);
                        int skillType = msgs.getInt(skill, "SkillType");
                        if (skillType == 800747944 || skillType == 936711360) {
                            s.recallTraceCount++;
                            log("RoA recall ingress: skill=" + skillType + " session=" + msgs.getInt(skill, "hQ") + " from=" + Guid.str(r.src) + " to=" + Guid.str(r.dst));
                        }
                    }
                    count("RoA legacy skill request translated", null);
                } catch (Exception e) {
                    count("unsupported RoA skill request refused", "RoA skill request refused: " + e.getMessage());
                    return;
                }
            }
            if (r.type == 799) {
                try {
                    r = new Record(r.type, dfhost.proxy.Roa64PlayerObjects.movement(msgs.codec(), r.payload, r.src, r.dst), r.src, r.dst);
                } catch (Exception e) {
                    count("unsupported RoA movement refused", null);
                    return;
                }
            }
            ProxyTable.ProxyClass proxy = msgs.codec().table().byId(r.type);
            if (proxy == null) {
                count("unsupported RoA message " + r.type, "RoA message " + r.type + " has no server implementation yet; not forwarded");
                return;
            }
            if (proxy.javaMessageId >= 7936 && proxy.javaMessageId < 8192) {
                try {
                    msgs.decode(r.type, r.payload, r.src, r.dst);
                } catch (Exception e) {
                    count("unsupported RoA inventory request refused", "RoA inventory request " + r.type + " refused: " + e.getMessage());
                    return;
                }
            }
        }
        if (r.type == P_JEP) logoutGuard(s);
        if (r.type == 799 && Guid.node(r.src) == s.nodeId && Guid.os(r.src) == s.characterId) {
            try {
                Object movement = msgs.get(msgs.decode(r.type, r.payload, r.src, r.dst), "aQa");
                if (movement != null) s.movementClock.observe(msgs.getInt(movement, "vS"), System.nanoTime());
            } catch (Exception e) { count("invalid client movement clock", null); }
        }
        int dn = Guid.node(r.dst), dos = Guid.os(r.dst), dob = Guid.obj(r.dst);
        if (Guid.node(r.src) != s.nodeId && r.src != 0) {
            count("client src node mismatch", "client node" + s.nodeId + " sent src " + Guid.str(r.src));
        }
        if (dn == s.nodeId && dos == 1 && dob == 1) {
            nativeEndpoint(s, r);
            return;
        }
        if (dn == s.nodeId || dn == ALL_FRONTENDS) {

            if (dos == Guid.NATIVE_OS && dob == 2 && r.type == Msgs.P_BSU) {
                sensors.onRequest(r.payload, r.src, r.dst, s);
                return;
            }
            notImplemented("client native service " + Guid.str(Guid.make(dn == s.nodeId ? 0 : dn, dos, dob)) + " <- "
                    + msgs.name(r.type), r.type, r.src, r.dst);
            return;
        }
        if (dn == MulticastGroups.GROUP_NODE) {
            multicastSend("client node" + s.nodeId, r.type, r.payload, r.src, r.dst);
            return;
        }
        if (dn == BROADCAST_NODE) {
            broadcast("client node" + s.nodeId, -1, r.type, r.payload, r.src, r.dst);
            return;
        }
        if (Guid.isClientNode(dn)) {
            ClientSession t = sessions.get(dn);
            if (t == null || t.state == ClientSession.State.CLOSED) {
                count("no such client", "client node" + s.nodeId + " -> node" + dn + " " + msgs.name(r.type));
                bounce(r.type, r.src, r.dst, "client node" + dn + " not connected");
                return;
            }
            sendToClient(t, r.type, r.payload, r.src, r.dst);
            return;
        }
        if (dos == Guid.NATIVE_OS && !links.hasLink(dn)) {
            notImplemented("native service " + Guid.str(r.dst) + " <- " + msgs.name(r.type), r.type, r.src, r.dst);
            return;
        }
        int flags = dfhost.cluster.RayViewTiming.outboundFlags(roa64Client, s, r);
        if (roa64Client && dfhost.cluster.RayContact.ENABLED && r.type == 474 &&
                dfhost.cluster.RayViewTiming.belongsTo(r.src, r.dst, s.nodeId, s.characterId, s.serverNode)) {
            try {
                Object cast = msgs.decode(r.type, r.payload, r.src, r.dst);
                if (Boolean.TRUE.equals(msgs.get(cast, "hS"))) {
                    dfhost.cluster.RayContact contact = dfhost.cluster.RayContact.take(s, msgs.getInt(cast, "hQ"), msgs.getInt(cast, "SkillType"));
                    if (contact != null && links.send(dn, new NodeLink.Frame(dfhost.cluster.RayContact.RELEASE,
                            flags, r.src, r.dst, contact.envelope(r.payload)))) {
                        count("PvP ray contact matched to release", null);
                        return;
                    }
                }
            } catch (Exception ignored) {   }
        }
        if (PLAYER_PLAYBACK && dfhost.services.ArrowReplay.ENABLED && flags != 0 && r.type == 474) {
            int delay = s.movementClock.playerFlightOffset(System.nanoTime());
            byte[] wrapped = delay > 0 ? dfhost.cluster.ArrowViewTiming.envelope(r.payload, delay) : null;
            if (wrapped != null && links.send(dn, new NodeLink.Frame(dfhost.cluster.ArrowViewTiming.RELEASE,
                    flags, r.src, r.dst, wrapped))) return;
        }
        if (links.send(dn, new NodeLink.Frame(r.type, flags, r.src, r.dst, r.payload))) {
            count("client -> node" + dn, null);
            if (cfg.decodeAll) {
                logDecoded("client node" + s.nodeId + " -> node" + dn, r.type, r.payload, r.src, r.dst);
            }
            return;
        }
        if (dn == 103 || dn == 104) {
            notImplemented("DB/storage node" + dn + " <- " + msgs.name(r.type), r.type, r.src, r.dst);
            return;
        }
        count("no node link", "client node" + s.nodeId + " -> node" + dn + " " + msgs.name(r.type) + " dropped");
        bounce(r.type, r.src, r.dst, "no link to node" + dn);
    }

    private volatile IngressPolicy ingress;
    private final AtomicLong ingressLogWindow = new AtomicLong(), ingressLogsInWindow = new AtomicLong();

    public IngressPolicy ingress() {
        return ingress;
    }

    private boolean refuseIngress(ClientSession s, Record r, String reason) {
        boolean enforce = ingress.mode() == IngressPolicy.Mode.ENFORCE;
        int n = ++s.ingressRefused;
        count(enforce ? "ingress refused" : "ingress would refuse (mode log)", null);
        count((enforce ? "ingress refused: " : "ingress would refuse: ") + msgs.name(r.type) + " -> " + ingress.destClass(s.nodeId, Guid.node(r.dst)), null);
        for (String m : ingress.drainMessages()) log(m);
        if (n <= 5 || n % 100 == 0) {
            long now = System.currentTimeMillis(), ws = ingressLogWindow.get();
            if (now - ws >= 1000 && ingressLogWindow.compareAndSet(ws, now)) ingressLogsInWindow.set(0);
            if (ingressLogsInWindow.incrementAndGet() <= 20) {
                log("ingress " + (enforce ? "REFUSED" : "would refuse (mode log)") + " #" + n + " account '" + s.account.name + "' client node"
                        + s.nodeId + " M " + s.characterId + ": " + msgs.name(r.type) + " " + Guid.str(r.src) + " -> " + Guid.str(r.dst) + " ("
                        + reason + ")");
            }
        }
        if (!enforce) return false;
        if (ingress.closeAfter > 0 && n == ingress.closeAfter) {
            log("ingress: closing " + s + " after " + n + " refused records");
            count("ingress sessions closed", null);
            try {
                s.conn.send(dfhost.net.TransportPackets.fatalError("Disconnected: the client sent records the server does not accept."));
            } catch (Exception e) {

            }
            s.conn.close();
        }
        return true;
    }

    private void nativeEndpoint(ClientSession s, Record r) {
        try {
            if (r.type == Msgs.P_BNA) {
                Object m = msgs.decode(r.type, r.payload, r.src, r.dst);
                long gq = msgs.getGuid(m, "gQ");
                s.bnaSeen = true;
                log("client node" + s.nodeId + " 264 bna character select gQ=" + Guid.str(gq) + " consumed (session M "
                        + s.characterId + ")");

                if (s.characterId == 0 && Guid.os(gq) != 0) {
                    log("client node" + s.nodeId + " 264 bna names character " + Guid.os(gq) + " in a session without a character: not adopted");
                    count("264 bna character not adopted", null);
                }
                if ("bna".equalsIgnoreCase(cfg.cmqOn) && !s.cmqConnectSent) {
                    sendCmq(s, true);
                }
                return;
            }
            if (r.type == Msgs.P_EVO) {

                int have = s.account.characters().size();
                if (cfg.maxCharactersPerAccount > 0 && have >= cfg.maxCharactersPerAccount) {
                    failCreate(s, AccountStore.characterLimitMessage(have, cfg.maxCharactersPerAccount));
                    return;
                }
                if (s.serverNode > 0 && links.hasLink(s.serverNode) && !links.isConnected(s.serverNode)) {
                    failCreate(s, "The game world is restarting. Your character was not created - try again in a minute.");
                    return;
                }

                s.createSentAt = System.currentTimeMillis();
                s.createAnswered = false;
                Object m = msgs.decode(r.type, r.payload, r.src, r.dst);
                msgs.set(m, "gP", s.account.accountId);
                msgs.setHeaderGuid(m, 1, cfg.gldGuid);
                NodeLink.Frame f = msgs.toFrame(m);
                boolean sent = links.send(gldNode, f);
                log("client node" + s.nodeId + " 262 evo character create (" + r.payload.length + " bytes) -> "
                        + (sent ? "forwarded to " + Guid.str(f.dst) + " from " + Guid.str(f.src) : "NOT forwarded (no gld link)"));
                return;
            }
            count("native endpoint (C,1,1)", "client node" + s.nodeId + " " + msgs.name(r.type) + " to (C,1,1) not handled");
        } catch (Exception e) {
            log("client node" + s.nodeId + " native endpoint: " + msgs.name(r.type) + " failed: " + e);
        }
    }

    public void onClosed(ServerSideHandshake c, Throwable cause) {
        ClientSession s = byConn.remove(c);
        if (s == null) {
            return;
        }
        s.state = ClientSession.State.CLOSED;
        sessions.remove(s.nodeId);
        if (s.cmqConnectSent && !s.cmqDisconnectSent) {
            sendCmq(s, false);
        }
        if (sensors != null) {
            sensors.onClientClosed(s.nodeId);
        }
        int pruned = multicast.removeNode(s.nodeId);
        if (pruned > 0) {
            log(s + ": removed from " + pruned + " multicast group membership(s)");
        }
        log(s + " gone after " + (System.currentTimeMillis() - s.createdAt) + " ms (" + s.recordsIn + " records in, "
                + s.recordsOut + " out)");
    }

    public void onNodeFrame(int fromNode, NodeLink link, NodeLink.Frame f) {
        int dn = Guid.node(f.dst), dos = Guid.os(f.dst), dob = Guid.obj(f.dst);
        String from = fromNode < 0 ? link.name() : "node" + fromNode;
        if (cfg.logFrames) {
            log("<< " + from + " " + msgs.name(f.proxyId) + " len " + f.payload.length + " " + Guid.str(f.src) + " -> "
                    + Guid.str(f.dst));
        }
        if (cfg.decodeAll) {
            logDecoded(from, f.proxyId, f.payload, f.src, f.dst);
        }
        if (dn == cfg.nodeId) {
            toFrontend(from, f);
            return;
        }
        if (Guid.isClientNode(dn)) {
            toClient(from, f);
            return;
        }
        if (dn == MulticastGroups.GROUP_NODE) {
            multicastSend(from, f.proxyId, f.payload, f.src, f.dst);
            return;
        }
        if (dn == ALL_FRONTENDS) {
            frontendService(from, f);
            return;
        }
        if (dn == BROADCAST_NODE) {
            broadcast(from, fromNode, f.proxyId, f.payload, f.src, f.dst);
            return;
        }
        if (dos == Guid.NATIVE_OS) {
            if (dob == 6 && f.proxyId == Msgs.P_HTD) {
                multicastOp(from, fromNode, f);
            } else if (dn != fromNode && links.hasLink(dn) && links.send(dn, f)) {
                count(from + " -> native service of node" + dn + " (relayed)", null);
            } else {
                notImplemented("native service " + Guid.str(f.dst) + " <- " + msgs.name(f.proxyId), f.proxyId, f.src, f.dst);
            }
            return;
        }
        if (Guid.isPseudoNode(dn)) {
            notImplemented("pseudo-node " + dn + " <- " + msgs.name(f.proxyId), f.proxyId, f.src, f.dst);
            return;
        }
        if (dn != fromNode && links.send(dn, f)) {
            count(from + " -> node" + dn + " (relayed)", null);
            return;
        }
        if (dn == 103 || dn == 104) {
            notImplemented("DB/storage node" + dn + " <- " + msgs.name(f.proxyId), f.proxyId, f.src, f.dst);
            return;
        }
        count("no node link", from + " -> node" + dn + " " + msgs.name(f.proxyId) + " dropped");
        bounce(f.proxyId, f.src, f.dst, "no link to node" + dn);
    }

    static final int ALL_FRONTENDS = 65533;

    static final int BROADCAST_NODE = 65534;

    private void frontendService(String from, NodeLink.Frame f) {
        int dos = Guid.os(f.dst), dob = Guid.obj(f.dst);
        if (dos == Guid.NATIVE_OS && dob == 2 && f.proxyId == Msgs.P_BSU) {
            sensors.onRequest(f.payload, f.src, f.dst, null);
            return;
        }
        if (dos == Guid.NATIVE_OS && f.proxyId == Msgs.P_DSW) {
            String cmd = "?";
            try {
                Object m = msgs.decode(f.proxyId, f.payload, f.src, f.dst);
                cmd = msgs.get(m, "bmM") + " " + msgs.get(m, "ID") + " '" + msgs.get(m, "eyn") + "'";
            } catch (Exception e) {
                cmd = "undecodable: " + e;
            }
            notImplemented("admin command 273 dsw to all Frontends " + Guid.str(f.dst) + " (no 274 answer; " + cmd + ")",
                    f.proxyId, f.src, f.dst);
            return;
        }
        notImplemented("native service " + Guid.str(f.dst) + " <- " + msgs.name(f.proxyId), f.proxyId, f.src, f.dst);
    }

    private void broadcast(String from, int fromNode, int proxyId, byte[] payload, long src, long dst) {
        List<Integer> targets = broadcastTargets(fromNode, Guid.node(src));
        StringBuilder sb = new StringBuilder();
        for (int t : targets) {
            long d = retarget(dst, t);
            if (links.send(t, new NodeLink.Frame(proxyId, 0, src, d, payload))) {
                sb.append(sb.length() == 0 ? "" : " ").append("node").append(t);
            }
        }
        count("broadcast 65534 <- " + msgs.name(proxyId), from + " " + msgs.name(proxyId) + " " + Guid.str(src) + " -> "
                + Guid.str(dst) + ": broadcast to [" + sb + "]");
        count("broadcast 65534 copies", null, targets.size());
    }

    List<Integer> broadcastTargets(int fromNode, int srcNode) {
        List<Integer> l = new ArrayList<Integer>();
        if (cfg.broadcastNodes != null && cfg.broadcastNodes.trim().length() > 0) {
            for (String p : cfg.broadcastNodes.split(",")) {
                if (p.trim().length() > 0) {
                    int n = Integer.parseInt(p.trim());
                    if (n != fromNode && n != srcNode && links.hasLink(n)) {
                        l.add(n);
                    }
                }
            }
            return l;
        }
        for (int n : links.connectedNodes()) {
            if (n != fromNode && n != srcNode && n != gldNode && n != 103 && n != 104 && n != 105 && !Guid.isClientNode(n)) {
                l.add(n);
            }
        }
        return l;
    }

    private static long retarget(long g, int node) {
        int os = Guid.os(g), obj = Guid.obj(g);
        if (os >= 50 && os <= 99 && obj <= 300) {
            os += Guid.osOffset(node);
        }
        return Guid.make(node, os, obj);
    }

    private void multicastSend(String from, int proxyId, byte[] payload, long src, long group) {
        List<Long> members = multicast.membersForSend(group);
        if (members == null) {
            count("multicast to an unknown group", from + " " + msgs.name(proxyId) + " to unknown multicast group "
                    + Guid.str(group) + " dropped");
            bounce(proxyId, src, group, "unknown multicast group");
            return;
        }
        int sent = 0;
        for (long m : members) {
            if (deliverOut(proxyId, payload, src, m, null)) {
                sent++;
            } else {
                count("multicast member unreachable", from + " " + msgs.name(proxyId) + " group " + Guid.str(group)
                        + ": member " + Guid.str(m) + " unreachable");
                bounce(proxyId, src, m, "multicast member unreachable");
            }
        }
        count("multicast fan-out <- " + msgs.name(proxyId), from + " " + msgs.name(proxyId) + " " + Guid.str(src) + " -> group "
                + Guid.str(group) + ": " + sent + " of " + members.size() + " member copies delivered");
    }

    boolean deliverOut(int proxyId, byte[] payload, long src, long dst, String what) {
        int n = Guid.node(dst);
        if (Guid.isClientNode(n)) {
            ClientSession t = sessions.get(n);
            if (t == null || t.state == ClientSession.State.CLOSED) {
                return false;
            }
            sendToClient(t, proxyId, payload, src, dst);
            return true;
        }
        if (n == cfg.nodeId || links == null) {
            return false;
        }
        return links.send(n, new NodeLink.Frame(proxyId, 0, src, dst, payload));
    }

    void bounce(int proxyId, long src, long dst, String reason) {
        if (!cfg.bounces || proxyId == Msgs.P_DKY || src == 0 || src == -1L) {
            return;
        }
        int sn = Guid.node(src);
        if (sn == 0 || sn == cfg.nodeId || Guid.isPseudoNode(sn)) {
            return;
        }
        long now = System.currentTimeMillis();
        long ws = bounceWindowStart.get();
        if (now - ws >= 1000 && bounceWindowStart.compareAndSet(ws, now)) {
            bouncesInWindow.set(0);
        }
        if (bouncesInWindow.incrementAndGet() > cfg.bounceRate) {
            count("270 dky bounces suppressed (rate limit)", "270 dky bounce rate limit " + cfg.bounceRate + "/s reached");
            return;
        }
        try {
            Object m = msgs.create(Msgs.P_DKY, dst, src);
            msgs.set(m, "eud", msgs.className(proxyId));
            msgs.set(m, "eub", src);
            msgs.set(m, "euc", dst);
            msgs.set(m, "eue", proxyId);
            NodeLink.Frame f = msgs.toFrame(m);
            if (deliverOut(f.proxyId, f.payload, f.src, f.dst, "270 dky")) {
                count("270 dky bounce: " + reason, "270 dky bounce to " + Guid.str(src) + ": " + msgs.name(proxyId) + " to "
                        + Guid.str(dst) + " undeliverable (" + reason + ")");
            } else {
                count("270 dky bounce undeliverable", null);
            }
        } catch (Exception e) {
            log("270 dky failed: " + e);
        }
    }

    private void toFrontend(String from, NodeLink.Frame f) {
        if (f.proxyId == Msgs.P_BSU && Guid.os(f.dst) == Guid.NATIVE_OS && Guid.obj(f.dst) == 2) {
            sensors.onRequest(f.payload, f.src, f.dst, null);
            return;
        }
        if (f.proxyId == Msgs.P_GXB) {
            try {
                Object m = msgs.decode(f.proxyId, f.payload, f.src, f.dst);
                int node = msgs.getInt(m, "NodeID");
                int lf = msgs.getInt(m, "lf");
                log("<< " + from + " " + msgs.describe(m) + " " + Guid.str(f.src) + " -> " + Guid.str(f.dst));
                ClientSession s = sessions.get(node);
                java.util.concurrent.CountDownLatch answer=s==null?null:s.gldAnswer;
                if (answer == null || answer.getCount() == 0) {
                    log("269 answer for client node" + node + " that is not waiting; ignored");
                    return;
                }
                s.answeredServerNode = lf;
                s.gldAnsweredAt = System.currentTimeMillis();
                answer.countDown();
            } catch (Exception e) {
                log("269 answer undecodable: " + e);
            }
            return;
        }
        count("to the Frontend itself", from + " " + msgs.name(f.proxyId) + " to " + Guid.str(f.dst) + " not handled");
    }

    private void toClient(String from, NodeLink.Frame f) {
        int dn = Guid.node(f.dst);
        ClientSession s = sessions.get(dn);

        try {
            if (f.proxyId == Msgs.P_FJO) {
                if (s != null) {
                    s.createAnswered = true;
                }
                Object m = msgs.decode(f.proxyId, f.payload, f.src, f.dst);
                log("client node" + dn + " is kicked by " + from + ": 265 fjo M=" + msgs.getInt(m, "M") + " '" + msgs.get(m, "ml")
                        + "' (forwarded; the client native shows it)");

                if (s != null && KICK_CLOSE && s.state != ClientSession.State.CLOSED) {
                    Object ml = msgs.get(m, "ml");
                    String why = dfhost.dbgate.AccountBans.refusal(store.file(), s.account.accountId);
                    Thread t = new KickCloser(s, why != null ? why : ml == null || String.valueOf(ml).length() == 0 ? "Disconnected by the server."
                            : String.valueOf(ml));
                    t.setDaemon(true);
                    t.start();
                }
            } else if (f.proxyId == Msgs.P_AKJ && s != null) {

                boolean expected = s.createSentAt > 0 && !s.createAnswered;
                s.createAnswered = true;
                Object m = msgs.decode(f.proxyId, f.payload, f.src, f.dst);
                long gq = msgs.getGuid(m, "gQ");
                log("client node" + dn + " 263 akj character created gQ=" + Guid.str(gq));
                if (expected) learnCharacter(s, Guid.os(gq), "263 akj");
                else {
                    log("client node" + dn + " 263 akj without an open creation request: character " + Guid.os(gq) + " not adopted");
                    count("263 akj character not adopted", null);
                }
            }
        } catch (Exception e) {
            log("inspecting " + msgs.name(f.proxyId) + " for client node" + dn + " failed: " + e);
        }
        if (s == null || s.state == ClientSession.State.CLOSED) {
            count("client gone", from + " -> client node" + dn + " " + msgs.name(f.proxyId) + " dropped");
            bounce(f.proxyId, f.src, f.dst, "client node" + dn + " not connected");
            return;
        }
        sendToClient(s, f.proxyId, f.payload, f.src, f.dst);
    }

    final java.util.concurrent.atomic.AtomicLong posDataToClients = new java.util.concurrent.atomic.AtomicLong();

    static final int MISSILE_OBJECT_TYPE = 70;

    static final int MISSILE_GLOBAL_START_TIME = 4;

    final java.util.concurrent.atomic.AtomicLong missileStartsRewritten = new java.util.concurrent.atomic.AtomicLong();

    static final int TIMED_MOVE_PROXY = 1087;

    static final int HOUSE_DOOR_PROXY = 1479;

    private boolean missileStartToClientClock(ClientSession s, Object message, int type, Object[] properties)
            throws dfhost.proxy.ProxyCodecException {
        if (properties == null || msgs.getInt(message, "ObjectType") != MISSILE_OBJECT_TYPE) return false;
        if (type == 368 && (msgs.getInt(message, "aGI") & 1) == 0) return false;
        boolean changed = false;
        for (Object property : properties) {
            if (property == null || !property.getClass().getName().equals("fm")
                    || msgs.getInt(property, "tj") != MISSILE_GLOBAL_START_TIME) continue;
            Object serverStart = msgs.get(property, "iX");
            noteServerClock(s, serverStart);
            double clientStart = s.conn.clockMillis() / 1000.0;
            msgs.set(property, "iX", Double.valueOf(clientStart));
            missileStartsRewritten.incrementAndGet();
            count("missile GlobalStartTime mapped to the client clock", "missile " + Guid.str(msgs.getGuid(message, "bT"))
                    + " to client node" + s.nodeId + ": GlobalStartTime " + serverStart + " (server clock) -> " + clientStart
                    + " (client clock)");
            changed = true;
        }
        return changed;
    }

    static final int EFFECT_CONFIG_PROXY = 823;

    static final int EFFECT_STATE_OBJECT_TYPE = 73;
    final java.util.concurrent.atomic.AtomicLong effectStartsRewritten = new java.util.concurrent.atomic.AtomicLong();

    private volatile double serverClockOffset = Double.NaN;

    private void noteServerClock(ClientSession s, Object serverStart) {
        if (serverStart instanceof Number) serverClockOffset = ((Number) serverStart).doubleValue() - System.currentTimeMillis() / 1000.0;
    }

    private boolean effectStartToClientClock(ClientSession s, Object config, boolean fresh) throws dfhost.proxy.ProxyCodecException {
        if (!(config instanceof spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig)) return false;
        spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig c =
                (spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig) config;
        double serverStart = c.StartTime;
        double clientNow = s.conn.clockMillis() / 1000.0;
        double age = 0;
        if (fresh) noteServerClock(s, Double.valueOf(serverStart));
        else if (!Double.isNaN(serverClockOffset)) age = Math.max(0, System.currentTimeMillis() / 1000.0 + serverClockOffset - serverStart);
        double clientStart = Math.max(0.1, clientNow - age);
        c.StartTime = clientStart;
        effectStartsRewritten.incrementAndGet();
        count(fresh ? "effect StartTime mapped to the client clock" : "lasting effect StartTime mapped to the client clock",
                "effect type " + c.SpecialEffectType + " to client node" + s.nodeId + ": StartTime " + serverStart + " (server clock) -> "
                + clientStart + " (client clock" + (age > 0 ? String.format(", age %.1f s", age) : "") + ")");
        return true;
    }

    private boolean effectStateStartToClientClock(ClientSession s, Object message, int type, Object[] properties)
            throws dfhost.proxy.ProxyCodecException {
        if (properties == null || msgs.getInt(message, "ObjectType") != EFFECT_STATE_OBJECT_TYPE) return false;
        if (type == 368 && (msgs.getInt(message, "aGI") & 1) == 0) return false;
        boolean changed = false;
        for (Object property : properties) {
            if (property == null || !property.getClass().getName().equals("izl")) continue;
            if (effectStartToClientClock(s, msgs.get(property, "jqx"), false)) changed = true;
        }
        return changed;
    }

    static final int P_JEP = 46, P_WR = 47;

    static final long LOGOUT_FALLBACK_MS = Long.getLong("dfhost.logoutFallbackMs", 10000L);

    private void logoutGuard(final ClientSession s) {
        s.logoutAskedAt = System.currentTimeMillis();
        s.logoutAnswered = false;
        if (LOGOUT_FALLBACK_MS <= 0) return;
        final long asked = s.logoutAskedAt;
        Thread t = new Thread("logout-guard-node" + s.nodeId) {
            @Override public void run() {
                try { Thread.sleep(LOGOUT_FALLBACK_MS); } catch (InterruptedException e) { return; }
                if (s.logoutAnswered || s.state == ClientSession.State.CLOSED || s.logoutAskedAt != asked) return;
                try {
                    int sn = s.serverNode > 0 ? s.serverNode : 300;
                    Object m = msgs.create(P_WR, Guid.make(sn, s.characterId, 50), s.systemOsGuid());
                    msgs.set(m, "Vv", Boolean.TRUE);
                    NodeLink.Frame f = msgs.toFrame(m);
                    sendToClient(s, f.proxyId, f.payload, f.src, f.dst);
                    count("logout fallback 11024 wr", null);
                    log("logout guard: " + s + " asked to log out " + LOGOUT_FALLBACK_MS + " ms ago and got no 11024 wr from node" + sn
                            + " (GameLogic down or stuck) - sent 11024 wr{Vv=true} so the client closes");
                } catch (Exception e) {
                    log("logout guard: " + s + " fallback wr failed: " + e);
                }
            }
        };
        t.setDaemon(true);
        t.start();
    }

    static final int P_IBS = 411;
    static final String BROWSER_URL_BASE = System.getProperty("dfhost.browserUrlBase", "");

    private void sendToClient(ClientSession s, int type, byte[] payload, long src, long dst) {

        if (type == P_WR) s.logoutAnswered = true;
        try {
            if (type == 418 && GankTimerClock.enabled()) {

                final byte[] original = payload;
                try {
                    Object message=msgs.decode(type,payload,src,dst);
                    double expiry=((Number)msgs.get(message,"huh")).doubleValue();
                    double release=((Number)msgs.get(message,"hui")).doubleValue();
                    double now=s.conn.clockMillis()/1000.0;
                    double[] mapped=GankTimerClock.map(expiry,release,now);
                    if(mapped!=null){
                        msgs.set(message,"huh",Double.valueOf(mapped[0]));msgs.set(message,"hui",Double.valueOf(mapped[1]));
                        payload=msgs.toFrame(message).payload;
                        count("gank deadlines mapped to client clock","gmw client node"+s.nodeId+" release "+release+" -> "+mapped[1]+" expiry "+expiry+" -> "+mapped[0]+" clientNow "+now);
                    }
                } catch (Exception e) {
                    payload = original;
                    count("gank deadline translation failed, original forwarded", "gmw client node" + s.nodeId + ": " + e);
                }
            } else if (type == P_IBS && BROWSER_URL_BASE.length() > 0) {

                final byte[] original = payload;
                try {
                    Object message = msgs.decode(type, payload, src, dst);
                    Object was = msgs.get(message, "iIU");
                    if (!BROWSER_URL_BASE.equals(was)) {
                        msgs.set(message, "iIU", BROWSER_URL_BASE);
                        payload = msgs.toFrame(message).payload;
                        count("browser url base rewritten", "ibs client node" + s.nodeId + " iIU '" + was + "' -> '" + BROWSER_URL_BASE + "'");
                    }
                } catch (Exception e) {
                    payload = original;
                    count("browser url base rewrite failed, original forwarded", "ibs client node" + s.nodeId + ": " + e);
                }
            } else if (type == dfhost.cluster.PosData.TYPE) {

                if (payload.length != dfhost.cluster.PosData.LENGTH) {
                    count("PosData of unexpected length", "PosData len " + payload.length + " to " + Guid.str(dst) + " dropped");
                    return;
                }
                dfhost.cluster.PosData.Entry entry = dfhost.cluster.PosData.decode(payload);
                int producerStep = entry.step;
                entry.step = positionStep(s, dst, entry.step, System.nanoTime());
                if (entry.step < 0) return;
                payload = roa64Client ? dfhost.cluster.PosData.toRoaJwuPayload(entry) : dfhost.cluster.PosData.toJwuPayload(entry);
                type = dfhost.cluster.PosData.JWU;
                posDataToClients.incrementAndGet();
            } else if (type == 368 || type == 758) {

                Object message = msgs.decode(type, payload, src, dst);
                long object = msgs.getGuid(message, "bT");
                if (type == 368 && msgs.getInt(message, "aGI") == 2) s.movementClock.remove(object);
                else if (roa64Client && PLAYER_PLAYBACK && (type == 758 || (msgs.getInt(message, "aGI") & 1) != 0)
                        && PlayerPlaybackClock.remotePlayerMesh(s.nodeId, s.characterId, object, msgs.getInt(message, "ObjectType")))
                    s.movementClock.trackPlayer(object);
                else if (roa64Client && MOB_SMOOTH && (type == 758 || (msgs.getInt(message, "aGI") & 1) != 0)
                        && PlayerPlaybackClock.remoteMobMesh(s.nodeId, object, msgs.getInt(message, "ObjectType")))
                    s.movementClock.trackMob(object);
                Object[] properties = (Object[])msgs.get(message, "Li");
                boolean changed = false;
                if (properties != null) for (Object property : properties) {
                    if(roa64Client && property!=null && msgs.codec().classOf(property).id==249){
                        Object buff=msgs.get(property,"iHn");
                        if(buff!=null){
                            double begin=((Number)msgs.get(buff,"lpr")).doubleValue();
                            double duration=((Number)msgs.get(buff,"lps")).doubleValue();
                            double serverNow=Double.isNaN(serverClockOffset)?Double.NaN:System.currentTimeMillis()/1000.0+serverClockOffset;
                            double[] mapped=s.buffClock.map(begin,duration,s.conn.clockMillis()/1000.0,serverNow);
                            msgs.set(buff,"lpr",Double.valueOf(mapped[0]));
                            msgs.set(buff,"lps",Double.valueOf(mapped[1]));changed=true;
                            count("RoA buff clock mapped","RoA buff timing serverStart="+begin+" duration="+duration
                                +" -> clientStart="+mapped[0]+" duration="+mapped[1]+" serverClockSample="+serverNow);
                        }
                    }
                    if (roa64Client && property != null && msgs.codec().classOf(property).id == 1595
                            && (msgs.getInt(property, "SkillType") == 800747944 || msgs.getInt(property, "SkillType") == 936711360)) {
                        double begin = ((Number)msgs.get(property, "anS")).doubleValue();
                        double end = ((Number)msgs.get(property, "mM")).doubleValue();
                        if (end > begin) {
                            double[] mapped = s.recallCooldownClock.map(msgs.getInt(property, "SkillType"), begin, end, s.conn.clockMillis() / 1000.0);
                            msgs.set(property, "anS", Double.valueOf(mapped[0]));
                            msgs.set(property, "mM", Double.valueOf(mapped[1]));
                            changed = true;
                            count("RoA recall cooldown clock mapped", "client node" + s.nodeId + " recall cooldown " + (end - begin) + " seconds");
                        }
                    }
                    if (property == null || !property.getClass().getName().equals("ckd")) continue;
                    Object movement = msgs.get(property, "dHj");
                    if (movement == null) continue;
                    MovementClock clock = s.movementClock;
                    long now = System.nanoTime();
                    if (roa64Client && MOB_SMOOTH && PlayerPlaybackClock.remoteMobMesh(s.nodeId, object, -1))
                        clock.trackMob(object);
                    int mapped = roa64Client && PLAYER_PLAYBACK && clock.tracksPlayer(object)
                            ? clock.snapshot(object, now, connectionStep(s), s.conn.stats().stabilizedRttMs())
                            : roa64Client && MOB_SMOOTH && clock.tracksMob(object)
                            ? clock.mobSnapshot(object, now, connectionStep(s), s.conn.stats().stabilizedRttMs()) : clock.snapshot(object, now);
                    msgs.set(movement, "vS", Integer.valueOf(mapped));
                    changed = true;
                }
                if (missileStartToClientClock(s, message, type, properties)) changed = true;
                if (effectStateStartToClientClock(s, message, type, properties)) changed = true;
                if (changed) payload = msgs.toFrame(message).payload;
            } else if (type == TIMED_MOVE_PROXY || type == HOUSE_DOOR_PROXY) {

                Object message = msgs.decode(type, payload, src, dst);
                Object serverStart = msgs.get(message, "StartTime");
                double clientStart = s.conn.clockMillis() / 1000.0;
                msgs.set(message, "StartTime", Double.valueOf(clientStart));
                payload = msgs.toFrame(message).payload;
                count(type == HOUSE_DOOR_PROXY ? "house door StartTime mapped to the client clock" : "timed move StartTime mapped to the client clock", (type == HOUSE_DOOR_PROXY ? "jag to " : "tp to ") + Guid.str(dst) + " client node" + s.nodeId
                        + ": StartTime " + serverStart + " (server clock) -> " + clientStart + " (client clock)");
            } else if (type == EFFECT_CONFIG_PROXY) {

                Object message = msgs.decode(type, payload, src, dst);
                if (effectStartToClientClock(s, msgs.get(message, "dxf"), true)) payload = msgs.toFrame(message).payload;
            } else if (type == dfhost.cluster.PosData.JWU) {
                Object message = msgs.decode(type, payload, src, dst);
                int mapped = positionStep(s, dst, msgs.getInt(message, "vS"), System.nanoTime());
                if (mapped < 0) return;
                msgs.set(message, "vS", Integer.valueOf(mapped));
                if (roa64Client) msgs.set(message, "lN", Integer.valueOf(-1));
                payload = msgs.toFrame(message).payload;
            }
            if (roa64Client && type == 368) {
                Object message = msgs.decode(type, payload, src, dst);
                synchronized(s){s.skinFeed.observe(msgs.codec(),message,src,dst);}
                if (s.appearanceTraceCount < 24) {
                    Object[] values = (Object[])msgs.get(message,"Li");
                    if (values != null) for (Object value : values) {
                        if (value == null || msgs.codec().classOf(value).id != 792) continue;
                        Object weapon = msgs.get(value,"Ub");
                        if (weapon == null) continue;
                        s.appearanceTraceCount++;
                        log("RoA weapon appearance: object=" + Guid.str(msgs.codec().table().guidValue(msgs.get(message,"bT")))
                                + " resource=" + msgs.getInt(weapon,"ResourceType") + " flags=" + msgs.getInt(value,"aGI")
                                + " sheathed=" + msgs.get(weapon,"cRu"));
                        if(s.appearanceTraceCount>=24)break;
                    }
                }
                payload = dfhost.proxy.Roa64State.snapshot(msgs.codec(), message);
            }
            if (roa64Client && type == 1481) {
                payload = dfhost.proxy.Roa64Skills.result(msgs.codec(), payload, src, dst);
                count("RoA duration skill completion translated", null);
            }
            if (roa64Client && type == Roa64WorldEntry.PROXY_ID) {
                payload = Roa64WorldEntry.translate(msgs.codec(), payload, src, dst);
                count("RoA world-entry translated", "proxy 411 extended for client node" + s.nodeId);
            }
            if (roa64Client) {
                if (type == 466) {
                    payload = dfhost.proxy.Roa64Physics.impulse(msgs.codec(), payload, src, dst);
                    count("RoA movement force translated", null);
                }
                if(type==418){
                    payload=dfhost.proxy.Roa64Death.knockdown(msgs.codec(),payload,src,dst);
                    count("RoA knockdown release timers translated",null);
                }
                if (type == 1716) {
                    payload = dfhost.proxy.Roa64Effects.direct(msgs.codec(),payload,src,dst);
                    count("RoA direct special-effect translated", null);
                }
                if (type == 649) {
                    payload = dfhost.proxy.Roa64Crafting.response(msgs.codec(),payload,src,dst);
                    count("RoA static crafting session translated", null);
                }
                if (type >= 821 && type <= 824) {
                    payload = dfhost.proxy.Roa64Effects.record(msgs.codec(),type,payload,src,dst);
                    count("RoA special-effect config translated", null);
                }
                if (type == 1087 || type == 1836) {
                    payload = dfhost.proxy.Roa64MovementReplies.response(msgs.codec(),type,payload,src,dst);
                    count("RoA movement/status reply translated " + type, null);
                }
                if (type == 1374 || type == 1375) {
                    payload = s.positionQueries.toClient(msgs.codec(),type,payload,src,dst,System.nanoTime()/1000000);
                    count("RoA position query output translated", null);
                }
                if (type == 1652) {
                    msgs.codec().decode(1652,payload,new long[]{src,dst});
                    payload = markerForClient(payload);
                }
                if (type == 489) {
                    payload = dfhost.proxy.Roa64Controllers.response(msgs.codec(), payload, src, dst);
                    count("RoA external controller handoff translated", null);
                }
                if (dfhost.proxy.Roa64Notifications.carriesNotification(type))
                    payload = dfhost.proxy.Roa64Notifications.translate(msgs.codec(), type, payload, src, dst);
                if(type==562)payload=dfhost.proxy.Roa64Inventory.splitReply(msgs.codec(),payload,src,dst);
                payload = dfhost.proxy.Roa64Party.response(msgs.codec(), type, payload, src, dst);
                if (type == 704) payload = dfhost.proxy.Roa64Actions.menu(msgs.codec(), payload, src, dst);
                payload = dfhost.proxy.Roa64Chat.response(msgs.codec(), type, payload, src, dst);
            }
            if ((spawnMarkers != null || worldEditMarkers != null) && type == Roa64WorldEntry.PROXY_ID) {
                synchronized (s) {
                    s.spawnMarkersReadyAt = 0;
                    s.spawnMarkerCursor = 0;
                    s.worldMarkerEpoch++;
                    s.conn.send(new Record(type, payload, src, dst));
                    s.recordsOut++;
                    s.spawnMarkersReadyAt = System.currentTimeMillis() + 1000;
                }
            } else {
                s.conn.send(new Record(type, payload, src, dst));
                s.recordsOut++;
            }
            if (roa64Client && type == Roa64WorldEntry.PROXY_ID && s.characterId >= 50000) {
                Object sync = msgs.create(471, Guid.make(s.nodeId, s.characterId, 0), Guid.make(s.serverNode, s.characterId, 50));
                msgs.set(sync, "SkillType", Integer.valueOf(-0x52430005));
                if (!links.send(s.serverNode, msgs.toFrame(sync)))
                    count("RoA recall cooldown sync failed", "client node" + s.nodeId + ": game link unavailable");
            }
        } catch (Exception e) {
            count("client send failed", "client node" + s.nodeId + ": " + e);
        }
    }

    private void learnCharacter(ClientSession s, int m, String via) {
        if (Guid.homeNode(m) < 0) {
            log("character id " + m + " from " + via + " is outside 50000..0xFFFFF; not recorded");
            return;
        }

        AccountStore.Account owner = store.ownerOf(m);
        if (owner != null && owner.accountId != s.account.accountId) {
            count("character adoption refused", null);
            log(s + ": REFUSED character " + m + " from " + via + " owned by '" + owner.name + "' (account '" + s.account.name
                    + "'); closing the session");
            try {
                s.conn.send(dfhost.net.TransportPackets.fatalError("Character " + m + " is not on this account."));
            } catch (Exception e) {

            }
            s.conn.close();
            return;
        }
        s.characterId = m;
        try {
            if (store.addCharacter(s.account.name, m)) {
                log("account '" + s.account.name + "' now owns character " + m + " (from " + via + ", home node "
                        + Guid.homeNode(m) + ")");
            }
        } catch (IOException e) {
            log("account store write failed: " + e);
        }
        if (Guid.homeNode(m) != s.serverNode) {
            log("WARNING: new character " + m + " has home node " + Guid.homeNode(m) + " but the client was started with "
                    + "ServerNodeID " + s.serverNode + " (login_sequence 6: jE(M) must equal G)");
        }
    }

    void failCreate(ClientSession s, String why) {
        s.createAnswered = true;
        count("character creation failed by the Frontend", null);
        log(s + ": character creation failed: " + why);
        try {
            Object m = msgs.create(Msgs.P_FJO, cfg.gldGuid, Guid.make(s.nodeId, 1800, 1));
            msgs.set(m, "M", 0);
            msgs.set(m, "ml", why);
            NodeLink.Frame f = msgs.toFrame(m);
            sendToClient(s, f.proxyId, f.payload, f.src, f.dst);
        } catch (Exception e) {
            log(s + ": 265 fjo not sent: " + e);
        }
        Thread t = new CreateFailCloser(s, why);
        t.setDaemon(true);
        t.start();
    }

    static final boolean KICK_CLOSE = !"false".equalsIgnoreCase(System.getProperty("dfhost.kick.close", "true"));
    static final long KICK_CLOSE_MS = Long.getLong("dfhost.kick.closeMs", 3000L);

    private final class KickCloser extends Thread {
        private final ClientSession s;
        private final String why;

        KickCloser(ClientSession s, String why) {
            super("kick-close-" + s.nodeId);
            this.s = s;
            this.why = why;
        }

        public void run() {
            try {
                Thread.sleep(KICK_CLOSE_MS);
                if (s.state == ClientSession.State.CLOSED) {
                    return;
                }
                s.conn.send(dfhost.net.TransportPackets.fatalError(why));
                Thread.sleep(300);
                log(s + ": closed after the kick (" + why + ")");
                count("session closed after a kick", null);
                s.conn.close();
            } catch (Exception e) {
                log(s + ": close after the kick: " + e);
            }
        }
    }

    private final class CreateFailCloser extends Thread {
        private final ClientSession s;
        private final String why;

        CreateFailCloser(ClientSession s, String why) {
            super("create-fail-" + s.nodeId);
            this.s = s;
            this.why = why;
        }

        public void run() {
            try {
                Thread.sleep(3000);
                if (s.state == ClientSession.State.CLOSED || s.characterId != 0) {
                    return;
                }
                s.conn.send(dfhost.net.TransportPackets.fatalError(why));
                Thread.sleep(300);
                log(s + ": closed after the failed character creation");
                s.conn.close();
            } catch (Exception e) {
                log(s + ": close after the failed creation: " + e);
            }
        }
    }

    private final class CreateWatchdog extends Thread {
        CreateWatchdog() {
            super("frontend-create-watchdog");
        }

        public void run() {
            while (!stopped) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    return;
                }
                long now = System.currentTimeMillis();
                for (ClientSession s : sessions.values()) {
                    if (s.state != ClientSession.State.CLOSED && s.createSentAt > 0 && !s.createAnswered
                            && now - s.createSentAt > cfg.createTimeoutMs) {
                        failCreate(s, "The game server did not answer. Your character was not created - try again in a minute.");
                    }
                }
            }
        }
    }

    private void multicastOp(String from, int fromNode, NodeLink.Frame f) {
        try {
            Object m = msgs.decode(f.proxyId, f.payload, f.src, f.dst);
            int op = msgs.getInt(m, "gdp");
            long group = msgs.getGuid(m, "izc");
            Object arr = msgs.get(m, "aCu");
            List<Long> members = new ArrayList<Long>();
            if (arr != null) {
                for (int i = 0; i < java.lang.reflect.Array.getLength(arr); i++) {
                    members.add(msgs.codec().table().guidValue(java.lang.reflect.Array.get(arr, i)));
                }
            }
            StringBuilder note = new StringBuilder();
            int size = multicast.apply(op, group, members, fromNode > 0 ? fromNode : Guid.node(f.src), note);
            long n = multicast.ops.get();
            if (n <= 200 || n % 500 == 0) {
                StringBuilder sb = new StringBuilder();
                for (Long g : members) {
                    sb.append(sb.length() == 0 ? "" : " ").append(Guid.str(g));
                }
                log("multicast #" + n + " " + from + " 281 htd " + MulticastGroups.opName(op) + " group " + Guid.str(group)
                        + " members [" + sb + "] -> " + (size < 0 ? "group gone" : "group size " + size) + note);
            }
        } catch (Exception e) {
            log("281 htd undecodable: " + e);
        }
    }

    private void logDecoded(String where, int proxyId, byte[] payload, long src, long dst) {
        try {
            log("   " + where + " " + msgs.describe(msgs.decode(proxyId, payload, src, dst)));
        } catch (Exception e) {
            log("   " + where + " proxy " + proxyId + " undecodable: " + e);
        }
    }

    private void notImplemented(String what, int type, long src, long dst) {
        count("service not implemented: " + what, "service not implemented: " + what + " (" + Guid.str(src) + " -> "
                + Guid.str(dst) + ")");
    }

    private void count(String key, String firstLine) {
        count(key, firstLine, 1);
    }

    private void count(String key, String firstLine, long by) {
        AtomicLong n = counters.get(key);
        if (n == null) {
            synchronized (counters) {
                n = counters.get(key);
                if (n == null) {
                    n = new AtomicLong();
                    counters.put(key, n);
                }
            }
        }
        if (n.getAndAdd(by) == 0 && firstLine != null) {
            log(firstLine + " (further ones counted)");
        }
    }

    public long counter(String key) {
        AtomicLong n = counters.get(key);
        return n == null ? 0 : n.get();
    }

    public long countersStartingWith(String prefix) {
        long sum = 0;
        for (Map.Entry<String, AtomicLong> e : counters.entrySet()) {
            if (e.getKey().startsWith(prefix)) {
                sum += e.getValue().get();
            }
        }
        return sum;
    }

    public int multicastGroupSize(long group) {
        return multicast.size(group);
    }

    public String report() {
        StringBuilder sb = new StringBuilder("frontend report: " + sessions.size() + " client(s), links: "
                + (links == null ? "-" : links.report()));
        sb.append("\n   services: ").append(sensors == null ? "-" : sensors.report()).append("; ").append(multicast.report())
                .append("; PosData->jwu to clients: ").append(posDataToClients.get())
                .append("; ").append(authGuard.report()).append(listener == null ? "" : "; " + listener.guardReport());
        for (Map.Entry<String, AtomicLong> e : new TreeMap<String, AtomicLong>(counters).entrySet()) {
            sb.append("\n   ").append(e.getValue().get()).append("  ").append(e.getKey());
        }
        return sb.toString();
    }

    public void log(String msg) {
        if (listener != null) {
            listener.log("[fe] " + msg);
        } else {
            System.out.println("[fe] " + msg);
        }
    }

    public static void main(String[] args) throws Exception {
        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if (a.startsWith("--") && a.length() > 2) {
                String key = a.substring(2);
                String v = i + 1 < args.length && !args[i + 1].startsWith("--") ? args[++i] : "true";
                System.setProperty(key.startsWith("dfhost.") ? key : "dfhost." + key, v);
            } else {
                throw new IllegalArgumentException("unexpected argument " + a + " (use --name value or -Ddfhost.name=value)");
            }
        }
        final FrontendHost h = new FrontendHost(Config.fromSystemProperties());
        Runtime.getRuntime().addShutdownHook(new Thread("frontend-host-shutdown") {
            public void run() {
                h.stop();
            }
        });
        h.start();
        int max = h.cfg.maxSeconds;
        long end = max > 0 ? System.currentTimeMillis() + max * 1000L : Long.MAX_VALUE;
        long nextReport = System.currentTimeMillis() + 60000;

        String stopFile = System.getProperty("dfhost.stopFile", "");
        java.io.File stopReq = stopFile.length() == 0 ? null : new java.io.File(stopFile);
        if (stopReq != null && stopReq.exists() && !stopReq.delete()) h.log("stop file " + stopReq + " exists and cannot be deleted");
        while (System.currentTimeMillis() < end) {
            Thread.sleep(200);
            if (stopReq != null && stopReq.exists()) {
                h.log("stop file " + stopReq + " found: closing every client connection (logout) and stopping");
                stopReq.delete();
                break;
            }
            if (System.currentTimeMillis() >= nextReport) {
                nextReport += 60000;
                h.log(h.report());
            }
        }
        h.stop();
        System.exit(0);
    }

    // Native marker order adds qzf before the GUID and ajwp, dnq and dno before Position.
    static byte[] markerForClient(byte[] data) {
        int length=(data[1]&255)|((data[2]&255)<<8);
        int start=3;
        if(length==65535) length=0;
        else if(length==65281){
            length=java.nio.ByteBuffer.wrap(data).order(java.nio.ByteOrder.LITTLE_ENDIAN).getInt(3);
            start+=4;
        }
        int guid=start+length+8;
        int position=guid+((data[guid]==-1&&data[guid+1]==-1)?2:10)+4;
        byte[] result=new byte[data.length+18];
        System.arraycopy(data,0,result,0,guid);
        System.arraycopy(data,guid,result,guid+4,position-guid);
        System.arraycopy(data,position,result,position+18,data.length-position);
        return result;
    }
}
