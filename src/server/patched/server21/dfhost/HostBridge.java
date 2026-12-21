package dfhost;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import spenefett.airesponse.SFAIResponseBase;
import spenefett.executioncontrol.SFExecutionStub;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;
import spenefett.hid.input.util.SFInputEvent;
import spenefett.inputresponse.SFInputResponse;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.windowresponse.SFWindowResponse;








public final class HostBridge {
    private HostBridge() {}


    static final String DATA_ROOT = System.getProperty("dfhost.dataRoot", dfhost.Home.win("data\\dev\\dfdata"));
    static final String CONFIG_DIR = System.getProperty("dfhost.configDir", dfhost.Home.win("Build\\All\\Bin"));
    static final String LOG_FILE = System.getProperty("dfhost.log", dfhost.Home.win("data\\dfhost_1.log"));
    static final int NODE_ID = Integer.getInteger("dfhost.nodeId", 300);
    static final int SERVER_NODE_ID = Integer.getInteger("dfhost.serverNodeId", 300);
    static final String JAVA_CONFIG = System.getProperty("dfhost.javaConfig", "configuration_server_local.xml");
    static final long SYSTEM_GUID = Long.getLong("dfhost.systemGuid", 0L);
    static final int ACCESS_LEVEL = Integer.getInteger("dfhost.accessLevel", 0);
    static final int TICK_HZ = Integer.getInteger("dfhost.tickHz", 50);
    static final int MAX_TICKS = Integer.getInteger("dfhost.maxTicks", 0);





    static final String AI_ANNOUNCE = System.getProperty("dfhost.aiAnnounce", "gld");
    static final int AI_ANNOUNCE_DELAY = Integer.getInteger("dfhost.aiAnnounceDelayTicks", 100);
    private static int runMode = 0;
    private static boolean aiAnnounced = false;


    private static PrintStream logOut;
    private static volatile boolean shutdownRequested = false;
    private static long startNanos = System.nanoTime();
    private static long lastTickNanos = startNanos;
    private static int tickCount = 0;
    private static double totalTime = 0.0;

    private static final List<SFMessageBase> qMessages = new ArrayList<SFMessageBase>();
    private static final List<SFMiddlewareMessage> qMiddleware = new ArrayList<SFMiddlewareMessage>();
    private static final List<SFResponseBase> qResponses = new ArrayList<SFResponseBase>();
    private static final List<Object> qOther = new ArrayList<Object>();
    private static final Map<String, Integer> fileIds = new HashMap<String, Integer>();
    private static final Map<Integer, String> idFiles = new HashMap<Integer, String>();
    private static long sentTotal = 0, sentUnknown = 0;




    private static final Object LOG_LOCK = new Object();
    private static final Object QUEUE_LOCK = new Object();

    private static void ensureLog() {
        synchronized (LOG_LOCK) { ensureLogLocked(); }
    }

    private static void ensureLogLocked() {
        if (logOut == null) {
            try {

                logOut = AsyncLogStream.printStream(new FileOutputStream(LOG_FILE, true), "log", "UTF-8");
                AsyncLogStream.installStdout();
            } catch (IOException e) {
                logOut = System.out;
            }
        }
    }



    static final boolean LOG_CONSOLE = !"false".equalsIgnoreCase(System.getProperty("dfhost.log.console", "true"));


    static void appendSeconds(StringBuilder sb, long nanos) {
        if (nanos < 0) { sb.append(String.format("%8.3f", nanos / 1e9)); return; }
        long ms = (nanos + 500000L) / 1000000L;
        long whole = ms / 1000L;
        int frac = (int) (ms % 1000L);
        int digits = whole < 10 ? 1 : whole < 100 ? 2 : whole < 1000 ? 3 : whole < 10000 ? 4 : Long.toString(whole).length();
        for (int pad = 8 - (digits + 4); pad > 0; pad--) sb.append(' ');
        sb.append(whole).append('.');
        if (frac < 100) sb.append('0');
        if (frac < 10) sb.append('0');
        sb.append(frac);
    }

    private static String prefix(String kind, int extra) {
        StringBuilder sb = new StringBuilder(24 + extra);
        sb.append('[').append(kind).append(' ');
        appendSeconds(sb, System.nanoTime() - startNanos);
        sb.append(" t").append(tickCount).append("] ");
        return sb.toString();
    }

    public static void hostLog(String msg) {
        String line = prefix("host", msg == null ? 4 : msg.length()) + msg;
        synchronized (LOG_LOCK) {
            ensureLogLocked();
            logOut.println(line);
            if (LOG_CONSOLE) System.out.println(line);
        }
    }

    public static void log(Object self, int level, String tag, String msg) {
        ensureLog();
        String line = prefix("java", 16) + "(" + level + ") [" + tag + "] " + msg;
        logOut.println(line);
        if (level >= 4) System.out.println(line);
        if (runMode == 10) SaveRelay.onLog(tag, msg);
    }


    public static int run(Object self, int mode) {
        hostLog("run(mode=" + mode + ") nodeId=" + NODE_ID + " serverNodeId=" + SERVER_NODE_ID + " config=" + JAVA_CONFIG + " dataRoot=" + DATA_ROOT);
        try {
            SFExecutionStub stub = new SFExecutionStub();
            SFGameTime t = nextGameTime();
            boolean ok = stub.initialize(NODE_ID, SERVER_NODE_ID, mode, JAVA_CONFIG, t, SYSTEM_GUID,
                    SERVER_NODE_ID != 0, 0, 0, 0, 0, ACCESS_LEVEL);
            hostLog("SFExecutionStub.initialize -> " + ok);
            if (!ok) return 1;
            runMode = mode;
            if (mode == 10) pushClusterNodeList();
            if (Boolean.getBoolean("dfhost.forceSpawn")) forceGlobalSpawning();
            int[] states = {SFExecutionStub.csInitialize, SFExecutionStub.csReady, SFExecutionStub.csRun};
            for (int s : states) {
                int waited = 0;
                while (!stub.canChangeState(s)) {
                    stub.tick(nextGameTime());
                    sleepTick();
                    if (++waited % (TICK_HZ * 5) == 0) hostLog("still waiting to enter state " + s + " (" + waited + " ticks)");
                    if (shutdownRequested) { hostLog("shutdown requested while waiting for state " + s); return 2; }
                }
                stub.changeState(s);
                hostLog("entered native controller state " + s + " (" + stateName(s) + ")");
            }
            hostLog("RUNNING - ticking at " + TICK_HZ + " Hz" + (MAX_TICKS > 0 ? " for " + MAX_TICKS + " ticks" : ""));
            int ran = 0;
            final HostErrorPolicy errPolicy = HostErrorPolicy.INSTANCE;
            hostLog("host error policy: " + (errPolicy.continueOnError ? "a failed tick is logged and the host keeps running" : "dfhost.errors.policy=fatal (every error ends the host)")
                    + "; fatal: OutOfMemoryError/InternalError" + (errPolicy.fatalOnStackOverflow ? "/StackOverflowError" : "") + ", storm > " + errPolicy.stormPerSecond
                    + " errors/s for " + errPolicy.stormSeconds + " s; repeat summaries every " + errPolicy.summarySeconds + " s");
            final TickStats ts = TickStats.ENABLED || TickStats.FIXED ? new TickStats(TICK_HZ) : null;
            while (!shutdownRequested && (MAX_TICKS == 0 || ran < MAX_TICKS)) {
                try {
                    long tickStart = ts != null ? ts.startTick() : 0L;
                    stub.tick(nextGameTime());
                    injectTestError(true);
                    if (ts != null) ts.endWork(tickStart);
                    if (TickStats.FIXED) ts.sleepFixed(tickStart); else sleepTick();
                    ran++;
                    if (mode == 11 && !aiAnnounced && ran >= AI_ANNOUNCE_DELAY) announceAiNode();
                    if (mode == 11) GmSpawnRelay.drain();
                    if (mode == 11) spawnHealthTick();
                    if (mode == 9 || mode == 10) RecallRelay.drain(mode);
                    if (mode == 9) PortalRelay.drain(mode);
                    if (mode == 9) Roa64SessionRelay.tick();
                    if (mode == 9) Roa64StoreRelay.tick();
                    if (mode == 9) Roa64PetRelay.tick();
                    if (mode == 10) Roa64HarvestRelay.tick();
                    if (mode == 9 || mode == 11) Roa64PetWorldRelay.tick(mode);
                    if (mode == 9 || mode == 10) Roa64JournalRelay.tick();
                    if (mode == 10) SaveRelay.drain(mode);
                    if (mode == 10) SessionKeys.drain(mode);
                    errPolicy.flush(System.currentTimeMillis());
                    if (ran % (TICK_HZ * 30) == 0) hostLog("alive: ticks=" + ran + " sent=" + sentTotal + " unknownSent=" + sentUnknown + " queued msgs=" + qMessages.size()
                            + (router != null ? " | " + router.snapshot() : "") + " | " + mcPosReport() + " | " + errPolicy.report()
                            + (TickStats.ENABLED ? " | " + ts.reportAndReset() : ""));
                } catch (Throwable e) {

                    HostErrorPolicy.Verdict v = errPolicy.onError(e, errorContext(mode, ran), System.currentTimeMillis());
                    if (v == HostErrorPolicy.Verdict.EXIT_FATAL) {
                        if (errPolicy.continueOnError) { hostLog(errPolicy.report() + " - exiting rc=4"); return 4; }
                        if (e instanceof Error) throw (Error) e;
                        throw new RuntimeException(e);
                    }
                    if (v == HostErrorPolicy.Verdict.EXIT_STORM) {
                        saveBeforeStormExit(stub, mode);
                        hostLog(errPolicy.report() + " - exiting rc=5");
                        return 5;
                    }
                    sleepTick();
                    ran++;
                }
            }
            hostLog("leaving run loop (shutdownRequested=" + shutdownRequested + ", ticks=" + ran + ") sent=" + sentTotal
                    + " unknownSent=" + sentUnknown + " queued: msgs=" + qMessages.size() + " mw=" + qMiddleware.size()
                    + " resp=" + qResponses.size() + " other=" + qOther.size());
            hostLog(sendHistogramReport(Integer.getInteger("dfhost.histogramTop", 25)));
            if (mode == 11 && aiAnnounced) announceAiDisconnect();
            if (router != null) hostLog(router.report());
            if (mode == 11) hostLog(GmSpawnRelay.report());
            if (mode == 11 && spawnHealthTick != null) { try { hostLog(String.valueOf(Class.forName("DfSpawnHealth").getMethod("report").invoke(null))); } catch (Throwable shEx) { } }
            if (mode == 9 || mode == 10) hostLog(RecallRelay.report());
            if (mode == 9) hostLog(PortalRelay.report());
            if (mode == 10) hostLog(SaveRelay.report());
            try {
                stub.shutdown(nextGameTime());
            } catch (Throwable e) {
                hostLog("shutdown threw " + e + " (ignored)");
            }
            hostLog("host error policy: " + errPolicy.report());
            return 0;
        } catch (Throwable e) {
            hostLog("FATAL in run: " + e);
            e.printStackTrace(System.out);
            if (logOut != null) e.printStackTrace(logOut);
            return e instanceof OutOfMemoryError ? 4 : 3;
        }
    }



    private static volatile SFMessageBase[] lastBatch = null;
    private static volatile SFMiddlewareMessage[] lastMwBatch = null;
    private static volatile int lastBatchTick = -1, lastMwBatchTick = -1;

    private static String batchSummary(Object[] a) {
        Map<String, Integer> m = new java.util.TreeMap<String, Integer>();
        for (Object o : a) { String n = o == null ? "null" : o.getClass().getName(); Integer c = m.get(n); m.put(n, c == null ? 1 : c + 1); }
        StringBuilder sb = new StringBuilder().append(a.length).append(" msgs [");
        int i = 0;
        for (Map.Entry<String, Integer> e : m.entrySet()) {
            if (i++ > 0) sb.append(", ");
            if (i > 10) { sb.append("..."); break; }
            sb.append(e.getKey()).append(e.getValue() > 1 ? " x" + e.getValue() : "");
        }
        return sb.append(']').toString();
    }


    static String errorContext(int mode, int ran) {
        int t = tickCount;
        StringBuilder sb = new StringBuilder("[mode=" + mode + " tick=" + t + " loop=" + ran);
        SFMessageBase[] b = lastBatch;
        if (b != null && lastBatchTick >= t - 1) sb.append(" messages(tick ").append(lastBatchTick).append("): ").append(batchSummary(b));
        SFMiddlewareMessage[] mw = lastMwBatch;
        if (mw != null && lastMwBatchTick >= t - 1) sb.append(" middleware(tick ").append(lastMwBatchTick).append("): ").append(batchSummary(mw));
        return sb.append(']').toString();
    }






    private static void saveBeforeStormExit(SFExecutionStub stub, int mode) {
        int wait = Integer.getInteger("dfhost.errors.stormSaveSeconds", 30);
        if (wait <= 0 || (mode != 9 && mode != 10)) { hostLog("storm exit: no save-all requested (mode " + mode + ", stormSaveSeconds " + wait + ")"); return; }
        try {
            File own = new File(LOG_FILE).getAbsoluteFile();
            String base = own.getName().endsWith(".log") ? own.getName().substring(0, own.getName().length() - 4) : own.getName();
            String gldBase = mode == 10 ? base : base.replaceFirst("^dfhost_gl\\d*_", "dfhost_gld_");
            File req = new File(System.getProperty("dfhost.errors.stormSaveRequest", new File(own.getParentFile(), gldBase + ".saveall.request").getPath()));
            if (mode == 9 && gldBase.equals(base) && System.getProperty("dfhost.errors.stormSaveRequest") == null) {
                hostLog("storm exit: cannot derive the gld's save request file from log " + own + " (set dfhost.errors.stormSaveRequest) - no save-all");
                return;
            }
            String reqPath = req.getPath();
            File done = new File(reqPath.endsWith(".request") ? reqPath.substring(0, reqPath.length() - 8) + ".done" : reqPath + ".done");
            String tok = "storm" + System.currentTimeMillis();
            if (done.exists()) done.delete();
            FileOutputStream fo = new FileOutputStream(req);
            try { fo.write(tok.getBytes("UTF-8")); } finally { fo.close(); }
            hostLog("storm exit: save-all requested through " + req + " (token " + tok + "), waiting up to " + wait + " s");
            long end = System.currentTimeMillis() + wait * 1000L;
            while (System.currentTimeMillis() < end) {
                try { stub.tick(nextGameTime()); } catch (Throwable ignored) { }
                try { if (mode == 10) SaveRelay.drain(mode); } catch (Throwable ignored) { }
                sleepTick();
                if (done.isFile()) {
                    String d = new String(readAll(done), "UTF-8");
                    if (d.indexOf("token=" + tok + " ") >= 0) { hostLog("storm exit: save-all result: " + d.trim()); return; }
                }
            }
            hostLog("storm exit: WARNING no save-all result after " + wait + " s (the gld may be down); exiting anyway");
        } catch (Throwable e) {
            hostLog("storm exit: save-all request failed: " + e);
        }
    }



    private static final String[] INJECT = System.getProperty("dfhost.test.inject", "").trim().length() == 0 ? new String[0]
            : System.getProperty("dfhost.test.inject").trim().split(";");
    private static int injectedCount = 0, injectLastTick = -1;

    private static void injectTestError() { injectTestError(false); }


    private static void injectTestError(boolean post) {
        if (INJECT.length == 0) return;
        int t = tickCount;
        if (t == injectLastTick) return;
        for (String spec : INJECT) {
            String[] a = spec.split("@");
            if (a.length != 2 || a[0].trim().startsWith("post-") != post) continue;
            if (post) a[0] = a[0].trim().substring(5);
            String[] b = a[1].split("/");
            int start = Integer.parseInt(b[0].trim());
            int every = b.length > 1 ? Integer.parseInt(b[1].trim()) : 0;
            boolean hit = t == start || (every > 0 && t > start && (t - start) % every == 0);
            if (!hit) continue;
            injectLastTick = t;
            injectedCount++;
            String k = a[0].trim();
            if (injectedCount <= 5 || injectedCount % 100 == 0) hostLog("test inject: " + k + " at tick " + t + " (#" + injectedCount + ")");
            if (k.equals("cce")) throw new ClassCastException("test injected: ayz cannot be cast to jfa");
            if (k.equals("ncdf")) throw new NoClassDefFoundError("test/injected$1");
            if (k.equals("oom")) throw new OutOfMemoryError("test injected");
            if (k.equals("so")) throw new StackOverflowError();
            throw new RuntimeException("test injected");
        }
    }






    private static void pushClusterNodeList() {
        try {
            String list = System.getProperty("dfhost.gameLogicNodes", "300");
            String[] ids = list.split(",");
            SFNodeInfo[] infos = new SFNodeInfo[ids.length];
            for (int i = 0; i < ids.length; i++) {
                SFNodeInfo ni = new SFNodeInfo();
                ni.setNodeID(Integer.parseInt(ids[i].trim()));
                ni.setNodeType(SFNodeInfo.GAMELOGIC);
                ni.setNodeState(SFNodeInfo.STATE_RUN);
                infos[i] = ni;
            }
            Class<?> koe = Class.forName("koe");
            java.lang.reflect.Constructor<?> ctor = koe.getDeclaredConstructor();
            ctor.setAccessible(true);
            Object msg = ctor.newInstance();
            java.lang.reflect.Method b = koe.getDeclaredMethod("b", SFNodeInfo[].class);
            b.setAccessible(true);
            b.invoke(msg, (Object) infos);


            String[] addr = System.getProperty("dfhost.gldAddress", "101,8,8").split(",");
            SFMiddlewareMessage mm = (SFMiddlewareMessage) msg;
            mm.hD(new spenefett.util.SFGUID(Integer.parseInt(addr[0].trim()), Integer.parseInt(addr[1].trim()), Integer.parseInt(addr[2].trim())));
            mm.l(new spenefett.util.SFGUID(0, 0, 0));
            synchronized (QUEUE_LOCK) { qMiddleware.add(mm); }
            hostLog("pushed cluster node list (257 koe) to (" + System.getProperty("dfhost.gldAddress", "101,8,8") + "): GameLogic nodes " + list);
        } catch (Throwable e) {
            hostLog("could not push node list: " + e);
        }
    }
















    private static void announceAiNode() {
        aiAnnounced = true;
        if ("none".equalsIgnoreCase(AI_ANNOUNCE)) { hostLog("ai node: announcement disabled (dfhost.aiAnnounce=none)"); return; }
        try {
            spenefett.util.SFGUID from = new spenefett.util.SFGUID(NODE_ID, 1800, 1);
            if ("direct".equalsIgnoreCase(AI_ANNOUNCE)) {
                Object cyr = newAiAccountInfo();
                SFMiddlewareMessage ljo = (SFMiddlewareMessage) newMessage("ljo");
                setField(ljo, "llP", cyr);
                setField(ljo, "dMP", Boolean.TRUE);
                ljo.hD(new spenefett.util.SFGUID(SERVER_NODE_ID, 8, 1));
                ljo.l(from);
                send(null, new Object[] { ljo }, 1);
                hostLog("ai node: sent 11059 ljo{dMP=true, cyr NodeID=" + NODE_ID + " gS=AI} directly to (" + SERVER_NODE_ID + ",8,1)");
                return;
            }
            String[] addr = System.getProperty("dfhost.gldAddress", "101,8,8").split(",");
            spenefett.util.SFGUID gld = new spenefett.util.SFGUID(Integer.parseInt(addr[0].trim()), Integer.parseInt(addr[1].trim()), Integer.parseInt(addr[2].trim()));
            SFMiddlewareMessage gxb = (SFMiddlewareMessage) newMessage("gxb");
            setField(gxb, "gP", Integer.valueOf(0));
            setField(gxb, "M", Integer.valueOf(0));
            setField(gxb, "NodeID", Integer.valueOf(NODE_ID));
            setField(gxb, "lf", Integer.valueOf(0));
            gxb.hD(gld); gxb.l(from);
            SFMiddlewareMessage cmq = (SFMiddlewareMessage) newMessage("cmq");
            setField(cmq, "dMP", Boolean.TRUE);
            setField(cmq, "NodeID", Integer.valueOf(NODE_ID));
            setField(cmq, "gP", Integer.valueOf(0));
            setField(cmq, "M", Integer.valueOf(0));
            setField(cmq, "gS", "AI");
            setField(cmq, "dMT", "");
            setField(cmq, "dMS", Boolean.FALSE);
            setField(cmq, "dMQ", Integer.valueOf(0));
            setField(cmq, "dMR", Integer.valueOf(0));
            setField(cmq, "OO", "");
            cmq.hD(gld); cmq.l(from);
            send(null, new Object[] { gxb, cmq }, 2);
            hostLog("ai node: sent 269 gxb{M=0, NodeID=" + NODE_ID + "} and 258 cmq{dMP=true, gP=0, gS=AI, NodeID=" + NODE_ID
                    + "} from " + from + " to the gld " + gld);
        } catch (Throwable e) {
            hostLog("ai node: announcement failed: " + e);
        }
    }







    private static void announceAiDisconnect() {
        try {
            spenefett.util.SFGUID from = new spenefett.util.SFGUID(NODE_ID, 1800, 1);
            if ("direct".equalsIgnoreCase(AI_ANNOUNCE)) {
                SFMiddlewareMessage ljo = (SFMiddlewareMessage) newMessage("ljo");
                setField(ljo, "llP", newAiAccountInfo());
                setField(ljo, "dMP", Boolean.FALSE);
                ljo.hD(new spenefett.util.SFGUID(SERVER_NODE_ID, 8, 1)); ljo.l(from);
                send(null, new Object[] { ljo }, 1);
                hostLog("ai node: sent 11059 ljo{dMP=false} (disconnect) directly to (" + SERVER_NODE_ID + ",8,1)");
            } else if (!"none".equalsIgnoreCase(AI_ANNOUNCE)) {
                String[] addr = System.getProperty("dfhost.gldAddress", "101,8,8").split(",");
                spenefett.util.SFGUID gld = new spenefett.util.SFGUID(Integer.parseInt(addr[0].trim()), Integer.parseInt(addr[1].trim()), Integer.parseInt(addr[2].trim()));
                SFMiddlewareMessage cmq = (SFMiddlewareMessage) newMessage("cmq");
                setField(cmq, "dMP", Boolean.FALSE);
                setField(cmq, "NodeID", Integer.valueOf(NODE_ID));
                setField(cmq, "gP", Integer.valueOf(0)); setField(cmq, "M", Integer.valueOf(0));
                setField(cmq, "gS", "AI"); setField(cmq, "dMT", ""); setField(cmq, "OO", "");
                cmq.hD(gld); cmq.l(from);
                send(null, new Object[] { cmq }, 1);
                hostLog("ai node: sent 258 cmq{dMP=false, gP=0, gS=AI, NodeID=" + NODE_ID + "} (disconnect) to the gld " + gld);
            }
            Thread.sleep(500);
        } catch (Throwable e) {
            hostLog("ai node: disconnect announcement failed: " + e);
        }
    }


    private static Object newAiAccountInfo() throws Exception {
        Class<?> cyrCls = Class.forName("cyr");
        Class<?> lvl = spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType.class;
        Object cyr = cyrCls.getConstructor(lvl).newInstance(spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType.PLAYER);
        setField(cyr, "NodeID", Integer.valueOf(NODE_ID));
        setField(cyr, "gP", Integer.valueOf(0));
        setField(cyr, "M", Integer.valueOf(0));
        setField(cyr, "gS", "AI");
        setField(cyr, "OO", "");
        return cyr;
    }

    private static Object newMessage(String cls) throws Exception {
        java.lang.reflect.Constructor<?> c = Class.forName(cls).getDeclaredConstructor();
        c.setAccessible(true);
        return c.newInstance();
    }

    private static void setField(Object o, String name, Object value) throws Exception {
        for (Class<?> c = o.getClass(); c != null; c = c.getSuperclass()) {
            try {
                java.lang.reflect.Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                f.set(o, value);
                return;
            } catch (NoSuchFieldException e) {   }
        }
        throw new NoSuchFieldException(o.getClass().getName() + "." + name);
    }

    private static Object getField(Object o, String name) throws Exception {
        for (Class<?> c = o.getClass(); c != null; c = c.getSuperclass()) {
            try {
                java.lang.reflect.Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                return f.get(o);
            } catch (NoSuchFieldException e) {   }
        }
        throw new NoSuchFieldException(o.getClass().getName() + "." + name);
    }






    private static void forceGlobalSpawning() {
        try {
            Class.forName("hpf").getField("iue").setBoolean(null, true);
            hostLog("forceSpawn: hpf.iue (ENABLE_GLOBAL_SPAWNING) = true");
        } catch (Throwable e) {
            hostLog("forceSpawn failed: " + e);
        }
    }

    private static String stateName(int s) {
        switch (s) {
            case 0: return "csBoot"; case 1: return "csInitialize"; case 2: return "csLoadStage1"; case 3: return "csLoadStage1Done";
            case 4: return "csLoad"; case 5: return "csReady"; case 6: return "csRun"; case 7: return "csShutdown"; default: return "?";
        }
    }

    private static void sleepTick() {
        try { Thread.sleep(Math.max(1, 1000 / TICK_HZ)); } catch (InterruptedException ignored) { }
    }

    private static SFGameTime nextGameTime() {
        long now = System.nanoTime();
        double delta = (now - lastTickNanos) / 1e9;
        lastTickNanos = now;
        totalTime += delta;
        tickCount++;
        return new SFGameTime(delta, totalTime, tickCount, (int) ((now - startNanos) / 1000000L));
    }

    public static SFGameTime tick(Object self) { return nextGameTime(); }

    public static double gameTimeSeconds() { return totalTime; }

    public static int initialize(Object self, int a, int b, Object o) {
        hostLog("SFJNStub.initialize(" + a + "," + b + "," + o + ") -> 0 (client renderer path, nothing to do)");
        return 0;
    }

    public static void shutdown(Object self) { hostLog("shutdown() requested by Java"); shutdownRequested = true; }
    public static void errorExit(Object self, String msg) { hostLog("errorExit: " + msg); shutdownRequested = true; }


    public static synchronized void send(Object self, Object[] objs) { send(self, objs, 0); }

    private static final Map<String, Integer> sendHistogram = new HashMap<String, Integer>();

    private static void count(Object o) {
        String dest = "?";
        try {
            spenefett.util.SFGUID to = null;
            if (o instanceof SFMessageBase) to = ((SFMessageBase) o).alC();
            else if (o instanceof SFMiddlewareMessage) to = ((SFMiddlewareMessage) o).alC();
            if (to != null) dest = "node" + to.getNodeID();
        } catch (Throwable ignored) { }
        String key = dest + " <- " + o.getClass().getName();
        Integer n = sendHistogram.get(key);
        sendHistogram.put(key, n == null ? 1 : n + 1);
    }

    public static synchronized String sendHistogramReport(int top) {
        List<Map.Entry<String, Integer>> es = new ArrayList<Map.Entry<String, Integer>>(sendHistogram.entrySet());
        java.util.Collections.sort(es, new java.util.Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) { return b.getValue() - a.getValue(); }
        });
        StringBuilder sb = new StringBuilder("send histogram (destination <- class): " + es.size() + " distinct\n");
        for (int i = 0; i < Math.min(top, es.size()); i++) sb.append("   ").append(es.get(i).getValue()).append("  ").append(es.get(i).getKey()).append('\n');
        return sb.toString();
    }

    private static dfhost.cluster.Router router;
    private static boolean routerTried = false;

    private static dfhost.cluster.Router router() {
        if (!routerTried) {
            routerTried = true;
            if (System.getProperty("dfhost.peers") != null || System.getProperty("dfhost.listenPort") != null) {
                try { router = dfhost.cluster.Router.get(); } catch (Throwable e) { hostLog("router unavailable: " + e); }
            }
        }
        return router;
    }



    public interface RequestHandler { boolean handle(Object request); }
    private static volatile RequestHandler requestHandler;
    private static boolean handlerTried = false;

    private static RequestHandler handler() {
        if (!handlerTried) {
            handlerTried = true;
            String cls = System.getProperty("dfhost.requestHandler");
            if (cls != null) {
                try { requestHandler = (RequestHandler) Class.forName(cls).newInstance(); hostLog("request handler: " + cls); }
                catch (Throwable e) { hostLog("request handler " + cls + " unavailable: " + e); }
            }
        }
        return requestHandler;
    }

    public static void setRequestHandler(RequestHandler h) { requestHandler = h; handlerTried = true; }


    public static void enqueueResourceResponse(SFResourceResponseBase r) { synchronized (QUEUE_LOCK) { qResourceResponses.add(r); } }
    public static void enqueueAIResponse(SFAIResponseBase r) { synchronized (QUEUE_LOCK) { qAIResponses.add(r); } }
    public static void enqueueResponse(SFResponseBase r) { synchronized (QUEUE_LOCK) { qResponses.add(r); } }
    public static void enqueueMessage(SFMessageBase m) { synchronized (QUEUE_LOCK) { qMessages.add(m); } }
    public static void enqueueMiddlewareMessage(SFMiddlewareMessage m) { synchronized (QUEUE_LOCK) { qMiddleware.add(m); } }
    private static final List<SFResourceResponseBase> qResourceResponses = new ArrayList<SFResourceResponseBase>();
    private static final List<SFAIResponseBase> qAIResponses = new ArrayList<SFAIResponseBase>();






    public interface Observer {
        void onDelivered(Object o);

        void onSent(Object o);

        void onMCPosUpdate(long dest, int typeClass, float x, float y, float z);

        void onRemoteMove(long engineGuid, float x, float y, float z, float qx, float qy, float qz, float qw);
        void onRemoteState(long engineGuid, byte[] payload);
    }
    public static volatile Observer observer;


    public static synchronized void deliverFromRemote(Object o) {
        if (runMode == 9 && !Roa64SessionRelay.allow(o)) return;
        Observer ob = observer;
        if (ob != null) { try { ob.onDelivered(o); } catch (Throwable ignored) { } }


        if (GmSpawnRelay.offer(o, runMode, NODE_ID)) return;
        if (RecallRelay.offer(o, runMode, NODE_ID)) return;
        PortalRelay.offer(o, runMode);
        if (runMode == 11 && "gxb".equals(o.getClass().getName())) {
            try {
                hostLog("ai node: gld answered 269 gxb: lf (assigned GameLogic node) = " + getField(o, "lf") + ", NodeID=" + getField(o, "NodeID"));
            } catch (Throwable e) { hostLog("ai node: gld answered 269 gxb (" + e + ")"); }
            return;
        }
        synchronized (QUEUE_LOCK) {
            if (o instanceof SFMessageBase) qMessages.add((SFMessageBase) o);
            else if (o instanceof SFMiddlewareMessage) qMiddleware.add((SFMiddlewareMessage) o);
            else if (o instanceof SFResponseBase) qResponses.add((SFResponseBase) o);
            else qOther.add(o);
        }
    }






    public static synchronized void send(Object self, Object[] objs, int count) {
        if (objs == null) return;
        int n = (count <= 0 || count > objs.length) ? objs.length : count;
        dfhost.cluster.Router r = router();
        for (int i = 0; i < n; i++) {
            Object o = objs[i];
            if (o == null) continue;
            sentTotal++;
            count(o);
            Observer ob = observer;
            if (ob != null) { try { ob.onSent(o); } catch (Throwable ignored) { } }
            if (r != null && r.route(o)) continue;
            RequestHandler h = handler();
            if (h != null && !(o instanceof SFMessageBase) && !(o instanceof SFMiddlewareMessage) && h.handle(o)) continue;
            synchronized (QUEUE_LOCK) {
                if (o instanceof SFMessageBase) qMessages.add((SFMessageBase) o);
                else if (o instanceof SFMiddlewareMessage) qMiddleware.add((SFMiddlewareMessage) o);
                else if (o instanceof SFResponseBase) qResponses.add((SFResponseBase) o);
                else { sentUnknown++; qOther.add(o); }
            }
            if (!(o instanceof SFMessageBase) && !(o instanceof SFMiddlewareMessage) && !(o instanceof SFResponseBase) && sentUnknown <= 20) hostLog("send: unrouted object " + o.getClass().getName());
        }
    }

    public static SFMessageBase[] recvMessages(Object self) {
        injectTestError();
        synchronized (QUEUE_LOCK) {
            SFMessageBase[] a = qMessages.toArray(new SFMessageBase[qMessages.size()]); qMessages.clear();
            if (a.length > 0) { lastBatch = a; lastBatchTick = tickCount; }
            return a;
        }
    }
    public static SFMiddlewareMessage[] recvMiddlewareMessages(Object self) {
        synchronized (QUEUE_LOCK) {
            SFMiddlewareMessage[] a = qMiddleware.toArray(new SFMiddlewareMessage[qMiddleware.size()]); qMiddleware.clear();
            if (a.length > 0) { lastMwBatch = a; lastMwBatchTick = tickCount; }
            return a;
        }
    }
    public static SFResponseBase[] recvResponses(Object self) {
        synchronized (QUEUE_LOCK) { SFResponseBase[] a = qResponses.toArray(new SFResponseBase[qResponses.size()]); qResponses.clear(); return a; }
    }
    public static Object[] recvErrorObjects(Object self) { return new Object[0]; }
    public static SFResourceResponseBase[] recvResourceResponses(Object self) {
        synchronized (QUEUE_LOCK) { SFResourceResponseBase[] a = qResourceResponses.toArray(new SFResourceResponseBase[qResourceResponses.size()]); qResourceResponses.clear(); return a; }
    }
    public static SFRenderResponseBase[] recvRenderResponses(Object self) { return new SFRenderResponseBase[0]; }
    public static SFAIResponseBase[] recvAIResponses(Object self) {
        synchronized (QUEUE_LOCK) { SFAIResponseBase[] a = qAIResponses.toArray(new SFAIResponseBase[qAIResponses.size()]); qAIResponses.clear(); return a; }
    }
    public static SFInputResponse[] recvInputResponses(Object self) { return new SFInputResponse[0]; }
    public static SFWindowResponse[] recvWindowResponses(Object self) { return new SFWindowResponse[0]; }
    public static SFNodeInfo[] getNodeInfoObjects(Object self) { return new SFNodeInfo[0]; }
    public static boolean hasProxy(Object self, Object o) { return o instanceof SFMessageBase || o instanceof SFMiddlewareMessage; }
    public static boolean tryConvert(Object self, int id, Object o) { return false; }
    public static void setLoadScreenVisible(Object self, boolean v) { }


    private static byte[] readAll(File f) throws IOException {
        FileInputStream in = new FileInputStream(f);
        try {
            byte[] buf = new byte[(int) f.length()];
            int off = 0;
            while (off < buf.length) {
                int n = in.read(buf, off, buf.length - off);
                if (n < 0) break;
                off += n;
            }
            return buf;
        } finally { in.close(); }
    }

    private static File resolve(String name) {
        if (name == null) return null;
        String n = name.replace('\\', '/');
        while (n.startsWith("./")) n = n.substring(2);
        if (n.startsWith("dfdata/")) n = n.substring(7);
        File f = new File(n);
        if (f.isAbsolute()) return f;
        String overlay = System.getProperty("dfhost.dataOverlay", "");
        if (overlay.length() > 0) {
            try {
                File directory = new File(overlay).getCanonicalFile();
                File replacement = new File(directory, n).getCanonicalFile();
                if (!replacement.getPath().startsWith(directory.getPath() + File.separator))
                    throw new IllegalArgumentException("Data overlay path escapes its root");
                if (replacement.isFile()) return replacement;
            } catch (IOException error) { throw new IllegalStateException("Cannot resolve data overlay", error); }
        }
        return new File(DATA_ROOT, n);
    }

    public static boolean fileExists(Object self, String name) {
        File f = resolve(name);
        return f != null && f.isFile();
    }

    public static byte[] readFile(Object self, String name) {
        File f = resolve(name);
        if (f == null || !f.isFile()) { log(self, 4, "SFNativeFile", "Could not open native file " + name); return null; }
        try { return readAll(f); } catch (IOException e) { log(self, 5, "SFNativeFile", "read failed " + name + ": " + e); return null; }
    }

    public static byte[] readConfigurationFile(Object self, String name) {
        File[] candidates = { new File(CONFIG_DIR, name), new File(DATA_ROOT, "xml-files/config/" + name), resolve(name) };
        for (File f : candidates) {
            if (f != null && f.isFile()) {
                try { hostLog("readConfigurationFile " + name + " <- " + f); return readAll(f); } catch (IOException e) {   }
            }
        }
        log(self, 4, "SFNativeFile", "Configuration file not found: " + name);
        return null;
    }

    public static boolean writeConfigurationFile(Object self, String name, boolean append, byte[] data) {
        try {
            File f = new File(CONFIG_DIR, name);
            FileOutputStream out = new FileOutputStream(f, append);
            out.write(data); out.close();
            return true;
        } catch (IOException e) { return false; }
    }

    public static int getFileTime(Object self, String name) {
        File f = resolve(name);
        return f != null && f.exists() ? (int) (f.lastModified() / 1000L) : 0;
    }

    public static synchronized int fileNameToID(Object self, String name) {
        String key = name == null ? "" : name.replace('\\', '/').toLowerCase();
        Integer id = fileIds.get(key);
        if (id == null) { id = fileIds.size() + 1; fileIds.put(key, id); idFiles.put(id, key); }
        return id;
    }

    public static synchronized String idToFileName(Object self, int id) { return idFiles.get(id); }


    public static void sendPosUpdates(long a, int b, int[] c, int[] d, int e, long[] f, boolean[] g, int[] h, int[] i, int[] j, int[] k, int[] l, float[] m, float[] n, float[] o, float[] p) { }

    private static long mcPosEntries = 0, mcPosSent = 0, mcPosDropped = 0, mcPosCalls = 0;
    private static final int MCPOS_LOG_FIRST = Integer.getInteger("dfhost.mcPosLogFirst", 8);











    public static void sendMCPosUpdates(long senderGuid, int count, long[] subscriberGuid, boolean[] vT, int[] vS, int[] fdQ,
            int[] vU, int[] vV, int[] vW, float[] vX, float[] vY, float[] vZ, float[] wa) {
        if (count <= 0 || subscriberGuid == null) return;
        int n = Math.min(count, subscriberGuid.length);
        dfhost.cluster.Router r = router();
        Observer ob = observer;
        synchronized (HostBridge.class) { mcPosCalls++; mcPosEntries += n; }
        for (int i = 0; i < n; i++) {
            byte[] payload = dfhost.cluster.PosData.encode(vT[i], vS[i], fdQ[i], vU[i], vV[i], vW[i], vX[i], vY[i], vZ[i], wa[i]);
            boolean sent = r != null && r.sendFrame(dfhost.cluster.PosData.TYPE, senderGuid, subscriberGuid[i], payload);
            synchronized (HostBridge.class) {
                if (sent) mcPosSent++; else mcPosDropped++;
                if (mcPosEntries - n + i < MCPOS_LOG_FIRST) {
                    hostLog("mcpos: " + (sent ? "sent" : "DROPPED") + " PosData " + new spenefett.util.SFGUID(senderGuid) + " -> "
                            + new spenefett.util.SFGUID(subscriberGuid[i]) + " step=" + vS[i] + " type=" + fdQ[i] + " stopped=" + vT[i]
                            + " at [" + vU[i] / 65536f + "," + vV[i] / 65536f + "," + vW[i] / 65536f + "] rot [" + vX[i] + "," + vY[i] + "," + vZ[i] + "," + wa[i] + "]");
                }
            }
            if (ob != null) {
                try { ob.onMCPosUpdate(subscriberGuid[i], fdQ[i], vU[i] / 65536f, vV[i] / 65536f, vW[i] / 65536f); } catch (Throwable ignored) { }
            }
        }
    }

    private static long remoteMovesIn = 0;


    public static void deliverRemoteMove(long engineGuid, byte[] payload) {
        Observer ob = observer;
        synchronized (HostBridge.class) { remoteMovesIn++; }
        if (ob == null) return;
        try {
            float[] f = dfhost.cluster.ObjectMove.decode(payload);
            ob.onRemoteMove(engineGuid, f[0], f[1], f[2], f[3], f[4], f[5], f[6]);
        } catch (Throwable ignored) { }
    }

    public static void deliverRemoteState(long engineGuid, byte[] payload) {
        Observer ob = observer;
        if (ob != null) ob.onRemoteState(engineGuid, payload);
    }


    public static dfhost.cluster.Router routerIfAny() { return router(); }


    public static synchronized String mcPosReport() {
        return "mcpos: calls=" + mcPosCalls + " entries=" + mcPosEntries + " sent=" + mcPosSent + " dropped=" + mcPosDropped + " remoteMovesIn=" + remoteMovesIn;
    }
    public static void setLogRequiredLevel(int v) { }
    public static void setProxyDebugLevel(int v) { }
    public static void setProxyAsserts(boolean v) { }
    public static void setLoginRequirement(int v) { hostLog("setLoginRequirement(" + v + ")"); }
    public static void disconnectClients(String reason) { hostLog("disconnectClients(" + reason + ")"); }
    public static void showOpenFiles() { }
    public static void printMemoryStats() { hostLog("mem used=" + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1048576 + " MB"); }
    public static void setTimeSource(String s) { }
    public static void setTimeDriftRate(int v) { }
    public static boolean setThreadPriority(int a, int b) { return true; }
    public static long browserCreate() { return 0; }
    public static String browserGetStatusText(long h) { return ""; }
    public static void browserDelete(long h) { }
    public static long browserGetDocumentSize(long h) { return 0; }
    public static void browserSetViewport(long h, int a, int b, int c, int d) { }
    public static void browserNavigate(long h, String url) { }
    public static void browserSynthesizeMessage(long h, int a, int b, int c) { }
    public static int browserGetCursorType(long h) { return 0; }
    public static String startUtils() { return ""; }
    public static String stopUtils() { return ""; }
    public static int getInputDeviceCount() { return 0; }
    public static long getInputDeviceGUID(int i) { return 0; }
    public static SFInputDeviceInfo getInputDeviceInfo(long g) { return null; }
    public static int getInputDeviceObjectCount(long g) { return 0; }
    public static SFInputDeviceObject getInputDeviceObject(long g, int i) { return null; }
    public static SFInputEvent[] readDirectInputEvents(long g) { return new SFInputEvent[0]; }
    public static SFInputEvent[] readMessageInputEvents() { return new SFInputEvent[0]; }
    public static int acquire(long g, boolean a, boolean b) { return 0; }
    public static int release(long g) { return 0; }
    public static boolean isAcquired(long g) { return false; }
    public static int getWindowState() { return 0; }
    public static SFRectangle getWindowRect() { return null; }
    public static SFRectangle getClientRect() { return null; }
    public static SFPoint getCursorPos() { return null; }
    public static void setCursorPos(int x, int y) { }
    public static String getTitle() { return "dfhost"; }
    public static void setTitle(String t) { }
    public static boolean isCursorVisible() { return false; }
    public static boolean isApplicationActive() { return true; }
    public static void setCursorVisible(boolean v) { }
    public static int getCursorType() { return 0; }
    public static void setCursorType(int t) { }
    public static boolean isMouseCaptured() { return false; }
    public static void setNewInputMethod(boolean v) { }
    public static int getSystemInfo(int what) { return 0; }


    private static java.lang.reflect.Method spawnHealthTick;
    private static boolean spawnHealthMissing;
    private static void spawnHealthTick() {
        if (spawnHealthMissing) return;
        try {
            if (spawnHealthTick == null) spawnHealthTick = Class.forName("DfSpawnHealth").getMethod("tick");
            spawnHealthTick.invoke(null);
        } catch (Throwable t) {
            spawnHealthMissing = true;
            hostLog("spawnhealth: not available: " + t);
        }
    }
}
