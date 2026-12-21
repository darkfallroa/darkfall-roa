// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.Home;
import dfhost.HostBridge;
import dfhost.services.AIService;
import dfhost.services.AiProbe;
import dfhost.services.AirService;
import dfhost.services.AreaSensorService;
import dfhost.services.CastMotion;
import dfhost.services.CombatTap;
import dfhost.services.DataFiles;
import dfhost.services.Ground;
import dfhost.services.PathProbe;
import dfhost.services.Refl;
import dfhost.services.RelationService;
import dfhost.services.RequestService;
import dfhost.services.ResourceService;
import dfhost.services.SensorService;
import dfhost.services.ShooterProbe;
import dfhost.services.ShooterService;
import dfhost.services.StallDiag;
import dfhost.services.WalkService;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class NativeServices
implements HostBridge.RequestHandler {
    static final String DATA_ROOT = System.getProperty("dfhost.dataRoot", Home.win("data\\dev\\dfdata"));
    static final boolean APPROX_SPAWN_POINTS = Boolean.getBoolean("dfhost.services.approxSpawnPoints");
    static final boolean STRAIGHT_PATHS = Boolean.getBoolean("dfhost.services.straightPaths");
    static final int VERBOSE = Integer.getInteger("dfhost.services.verbose", 3);
    static final boolean TEST_SYNC_AI = Boolean.getBoolean("dfhost.services.testSyncAI");
    static final boolean TEST_FORCE_SPAWN = Boolean.getBoolean("dfhost.services.testForceSpawn");
    static final int OWN_NODE = Integer.getInteger("dfhost.nodeId", 300);
    private boolean syncSent = false;
    static final int MAX_UNKNOWN_LOGGED = 20;
    static final int SF_OK = 0;
    static final int SF_ERROR = -1;
    static final int SF_NOT_SUPPORTED = -3;
    static final int SF_NOT_FOUND = -5;
    final DataFiles data;
    final ResourceService resource;
    final AIService ai;
    final RequestService requests;
    final SensorService sensors;
    final WalkService walk;
    final AirService air;
    final ShooterService shooter;
    final AreaSensorService areaSensors;
    final RelationService relations;
    final PathProbe probe = new PathProbe(this);
    final ShooterProbe shooterProbe = new ShooterProbe(this);
    private static volatile NativeServices instance;
    private final Map<String, Stat> stats = new TreeMap<String, Stat>();
    private int unknownLogged = 0;
    private long total = 0L;
    private long lastPeriodicReport = System.currentTimeMillis();
    private volatile long lastReportMs = System.currentTimeMillis();
    private Sink sink;
    private long staleResends = 0L;
    private final Map<String, Integer> passThrough = new TreeMap<String, Integer>();
    private final Map<IdentityKey, Boolean> handled = new LinkedHashMap<IdentityKey, Boolean>(65536, 0.75f, true){
        private static final long serialVersionUID = 1L;

        @Override
        protected boolean removeEldestEntry(Map.Entry<IdentityKey, Boolean> entry) {
            return this.size() > 200000;
        }
    };

    static NativeServices instance() {
        return instance;
    }

    public NativeServices() {
        this(new HostSink(), DATA_ROOT, true);
    }

    NativeServices(Sink sink, String string, boolean bl) {
        this.sink = sink;
        this.data = new DataFiles(string);
        this.resource = new ResourceService(this);
        this.ai = new AIService(this);
        this.requests = new RequestService(this);
        this.walk = new WalkService(this);
        this.air = new AirService(this);
        this.shooter = new ShooterService(this);
        this.areaSensors = new AreaSensorService(this);
        this.relations = new RelationService(this);
        this.sensors = new SensorService(this, bl);
        this.sensors.relations = this.relations;
        instance = this;
        NativeServices.log("native services up: dataRoot=" + string + " approxSpawnPoints=" + APPROX_SPAWN_POINTS + " straightPaths=" + STRAIGHT_PATHS + " sensorHz=" + SensorService.SENSOR_HZ + " aoiInterval=" + SensorService.AOI_INTERVAL + "s");
        if (bl) {
            try {
                HostBridge.observer = new HostBridge.Observer(){

                    @Override
                    public void onDelivered(Object object) {
                        CastMotion.delivered(object);
                        NativeServices.this.sensors.observeMessage(object);
                        CombatTap.delivered(object);
                    }

                    @Override
                    public void onSent(Object object) {
                        NativeServices.this.sensors.observeSent(object);
                        CombatTap.sent(object);
                    }

                    @Override
                    public void onMCPosUpdate(long l, int n, float f, float f2, float f3) {
                        NativeServices.this.sensors.observeMCPosUpdate(l, n, f, f2, f3);
                    }

                    @Override
                    public void onRemoteMove(long l, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
                        NativeServices.this.sensors.objectMovedRemote(l, f, f2, f3, f4, f5, f6, f7);
                    }

                    @Override
                    public void onRemoteState(long l, byte[] byArray) {
                        NativeServices.this.sensors.objectStateRemote(l, byArray);
                    }
                };
            }
            catch (Throwable throwable) {
                NativeServices.log("services: HostBridge.observer hook unavailable (" + throwable + "): player positions from 20483 exx will not reach the sensor index");
            }
            this.startIdleReport();
            StallDiag.start(this);
            this.shooterProbe.start();
            Ground.startAsync();
            Runtime.getRuntime().addShutdownHook(new Thread("dfhost-services-report"){

                @Override
                public void run() {
                    NativeServices.log(NativeServices.this.report());
                }
            });
        }
    }

    @Override
    public boolean handle(Object object) {
        long l;
        boolean bl;
        int n;
        if (object == null) {
            return false;
        }
        if (TEST_SYNC_AI && !this.syncSent) {
            this.testSyncAI();
        }
        int n2 = Refl.isA(object, "egv") ? 1 : (Refl.isA(object, "fue") ? 2 : (n = Refl.isA(object, "jad") ? 3 : 0));
        if (n == 0) {
            String string;
            Integer n3 = this.passThrough.get(string = object.getClass().getName());
            this.passThrough.put(string, n3 == null ? 1 : n3 + 1);
            if (n3 == null) {
                NativeServices.log("services: passing through " + string + " (not an egv/fue/jad request)");
            }
            return false;
        }
        if (this.alreadyHandled(object)) {
            ++this.staleResends;
            return true;
        }
        Stat stat = this.stat(object.getClass().getName());
        ++stat.seen;
        ++this.total;
        if (StallDiag.ON) {
            StallDiag.lastRequestMs = System.currentTimeMillis();
        }
        int n4 = stat.seen;
        try {
            if (n == 1) {
                bl = this.resource.handle(object, stat);
            } else if (n == 2) {
                bl = this.ai.handle(object, stat);
            } else {
                int n5 = Refl.getInt(object, "jsf");
                if (AreaSensorService.handles(n5) || n5 == 535 && this.areaSensors.owns(object)) {
                    bl = this.areaSensors.handle(object, stat);
                } else if ((n5 & 0xFF00) == 512) {
                    bl = this.sensors.handle(object, stat);
                } else if (n5 == 3350 || n5 == 3329 && this.air.ownsAttachment(object)) {
                    bl = this.air.handle(object, stat);
                } else if (n5 == 3333 || n5 == 3329) {
                    bl = this.walk.handle(object, stat);
                } else if ((n5 & 0xFF00) == 2304) {
                    bl = this.shooter.handle(object, stat);
                } else if ((n5 & 0xFF00) == 768) {
                    bl = this.relations.handle(object, stat);
                } else {
                    if ((n5 & 0xFF00) == 1024) {
                        this.observeObjectRequest(object, n5);
                    }
                    bl = this.requests.handle(object, stat);
                }
            }
        }
        catch (Throwable throwable) {
            ++stat.failed;
            NativeServices.log("services: handler threw on " + Refl.dump(object) + ": " + throwable);
            bl = true;
        }
        if (n4 <= VERBOSE) {
            NativeServices.log("services: #" + n4 + " " + Refl.dump(object));
        }
        AiProbe.maybeSample();
        if (this.total % 5000L == 0L) {
            this.lastReportMs = System.currentTimeMillis();
            NativeServices.log("services: " + this.total + " requests so far\n" + this.report());
        }
        if ((l = System.currentTimeMillis()) - this.lastPeriodicReport > 60000L) {
            this.lastPeriodicReport = l;
            this.lastReportMs = l;
            NativeServices.log("services: periodic\n" + this.report() + "\n   " + this.requests.typedReport() + "\n   " + Ground.report() + this.sensors.dump(12) + (RelationService.DIAG ? "\n" + RelationService.diagnose(3) : ""));
        }
        return bl;
    }

    private boolean alreadyHandled(Object object) {
        IdentityKey identityKey = new IdentityKey(object);
        if (this.handled.containsKey(identityKey)) {
            this.handled.get(identityKey);
            return true;
        }
        this.handled.put(identityKey, Boolean.TRUE);
        return false;
    }

    private void testSyncAI() {
        this.syncSent = true;
        if (TEST_FORCE_SPAWN) {
            try {
                Class.forName("hpf").getField("iue").setBoolean(null, true);
                NativeServices.log("services: testForceSpawn: hpf.iue (ENABLE_GLOBAL_SPAWNING) = true");
            }
            catch (Throwable throwable) {
                NativeServices.log("services: testForceSpawn failed: " + throwable);
            }
        }
        try {
            SFGUID sFGUID = (SFGUID)Refl.getStatic("bvd", "cUN");
            if (sFGUID == null) {
                NativeServices.log("services: testSyncAI: bvd.cUN not set (not an AI node?)");
                return;
            }
            Object object = Refl.newInstance("bth");
            Refl.set(object, "cPP", true);
            SFMessageBase sFMessageBase = (SFMessageBase)object;
            sFMessageBase.hD(sFGUID);
            sFMessageBase.l(sFGUID);
            HostBridge.enqueueMessage(sFMessageBase);
            NativeServices.log("services: testSyncAI: posted 11019 bth(cPP=true) to " + sFGUID);
        }
        catch (Throwable throwable) {
            NativeServices.log("services: testSyncAI failed: " + throwable);
        }
    }

    private void observeObjectRequest(Object object, int n) {
        SFGUID sFGUID = (SFGUID)Refl.getOr(object, "bT", null);
        if (sFGUID == null) {
            return;
        }
        switch (n) {
            case 1025: {
                int n2 = Refl.getInt(object, "cIB");
                if ((n2 & 8) != 0) {
                    this.sensors.objectMoved(sFGUID, Refl.getFloat(object, "cIC"), Refl.getFloat(object, "cID"), Refl.getFloat(object, "cIE"), Refl.getFloat(object, "cym"), Refl.getFloat(object, "cyn"), Refl.getFloat(object, "cyo"), Refl.getFloat(object, "cIF"));
                    break;
                }
                if ((n2 & 0x60) == 0) break;
                this.sensors.objectRotated(sFGUID, Refl.getFloat(object, "cym"), Refl.getFloat(object, "cyn"), Refl.getFloat(object, "cyo"), Refl.getFloat(object, "cIF"));
                break;
            }
            case 1037: {
                SFVector3 sFVector3 = (SFVector3)Refl.getOr(object, "Position", null);
                if (sFVector3 == null) break;
                this.sensors.objectRelocated(sFGUID, sFVector3.x, sFVector3.y, sFVector3.z);
                break;
            }
            case 1026: {
                this.sensors.objectRemoved(sFGUID);
                break;
            }
            case 1035: {
                if ((Refl.getInt(object, "cpd") & 1) == 0) break;
                this.sensors.objectTypeChanged(sFGUID, Refl.getInt(object, "ObjectType"));
                break;
            }
        }
    }

    void testSensorObjects(float f, float f2, float f3, float f4) {
        int n = NativeServices.findPlayerType();
        int n2 = SensorService.TEST_OBJECTS;
        for (int i = 0; i < n2; ++i) {
            double d = Math.PI * 2 * (double)i / (double)n2;
            double d2 = (double)f4 * 0.5 * (0.3 + 0.7 * (double)(i % 3) / 2.0);
            SFGUID sFGUID = new SFGUID(9999, 0xFFFFFF0, 7000 + i);
            SFGUID sFGUID2 = new SFGUID(9999, 50000 + i, 10400 + i);
            this.sensors.objectCreated(sFGUID, sFGUID2, null, n, new SFVector3((float)((double)f + Math.cos(d) * d2), f2, (float)((double)f3 + Math.sin(d) * d2)));
            NativeServices.log("services: testSensorObjects: synthetic player " + sFGUID2 + " (engine " + sFGUID + ", type " + n + " " + SensorService.typeName(n) + ") placed " + String.format("%.1f", d2) + " m from sensor centre [" + f + "," + f2 + "," + f3 + "]");
        }
    }

    static int findPlayerType() {
        int n;
        Object object = Refl.getStatic("lft", "kYg");
        int n2 = n = object instanceof Integer ? (Integer)object : 0;
        if (n <= 0) {
            return 0;
        }
        int n3 = n;
        int n4 = 0;
        try {
            Object object2 = Class.forName("hsj").getMethod("bvJ", new Class[0]).invoke(null, new Object[0]);
            Map map2 = (Map)Refl.get(object2, "eHs");
            Method method = object2.getClass().getMethod("f", Class.forName("fcv"));
            for (Map.Entry entry : map2.entrySet()) {
                int n5;
                int n6 = ((Number)entry.getKey()).intValue();
                if (n6 == n || !SensorService.isDescendant(n6, n)) continue;
                Object object3 = entry.getValue();
                for (n5 = 0; object3 != null && n5 < 32; ++n5) {
                    object3 = method.invoke(object2, object3);
                }
                if (n5 <= n4) continue;
                n4 = n5;
                n3 = n6;
            }
        }
        catch (Throwable throwable) {
            NativeServices.log("services: findPlayerType: " + throwable);
        }
        return n3;
    }

    public static void observeMessage(Object object) {
        NativeServices nativeServices = instance;
        if (nativeServices != null) {
            nativeServices.sensors.observeMessage(object);
        }
    }

    private void startIdleReport() {
        Thread thread = new Thread("dfhost-services-idle-report"){

            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(10000L);
                    }
                    catch (InterruptedException interruptedException) {
                        return;
                    }
                    long l = System.currentTimeMillis();
                    if (l - NativeServices.this.lastReportMs < 60000L) continue;
                    NativeServices.this.lastReportMs = l;
                    try {
                        NativeServices.log("services: idle report (no request-driven report for 60 s)\n" + NativeServices.this.report());
                        continue;
                    }
                    catch (Throwable throwable) {
                        NativeServices.log("services: idle report failed: " + throwable);
                        continue;
                    }
                    break;
                }
            }
        };
        thread.setDaemon(true);
        thread.start();
    }

    synchronized Stat statIfAny(String string) {
        return this.stats.get(string);
    }

    synchronized int totalSeen() {
        return (int)this.total;
    }

    synchronized Stat stat(String string) {
        Stat stat = this.stats.get(string);
        if (stat == null) {
            stat = new Stat();
            this.stats.put(string, stat);
        }
        return stat;
    }

    void unknown(Object object, String string) {
        if (this.unknownLogged < 20) {
            ++this.unknownLogged;
            NativeServices.log("services: UNKNOWN request #" + this.unknownLogged + " (" + string + "): " + Refl.dump(object));
        }
    }

    void sendResource(Object object) {
        this.sink.resource(object);
    }

    void sendAI(Object object) {
        this.sink.ai(object);
    }

    void sendResponse(Object object) {
        this.sink.response(object);
    }

    public static float liquidTop(float f, float f2) {
        return Ground.liquidHeight(f, f2);
    }

    static void log(String string) {
        try {
            HostBridge.hostLog(string);
        }
        catch (Throwable throwable) {
            System.out.println(string);
        }
    }

    public synchronized String report() {
        ArrayList<Map.Entry<String, Stat>> arrayList = new ArrayList<Map.Entry<String, Stat>>(this.stats.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Stat>>(){

            @Override
            public int compare(Map.Entry<String, Stat> entry, Map.Entry<String, Stat> entry2) {
                return entry2.getValue().seen - entry.getValue().seen;
            }
        });
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : arrayList) {
            Stat stat = (Stat)entry.getValue();
            n += stat.seen;
            n2 += stat.answered;
            n3 += stat.failed;
            n4 += stat.ignored;
            n5 += stat.unknown;
            stringBuilder.append(String.format("   %-6s seen=%-7d answered=%-7d nonOK=%-7d noResponse=%-7d unknown=%d%n", entry.getKey(), stat.seen, stat.answered, stat.failed, stat.ignored, stat.unknown));
        }
        return String.format("native services report: requests seen=%d answered=%d (of which non-OK status=%d) consumed-without-response=%d unknown=%d classes=%d | stale pipe re-sends dropped=%d | navmeshes loaded now=%d | assemble files resolved=%d unresolved=%d | receipts=%d%n", n, n2, n3, n4, n5, arrayList.size(), this.staleResends, this.ai.loadedCount(), this.resource.resolved, this.resource.unresolved, this.requests.receipts) + stringBuilder + "   " + this.ai.navStats() + "\n   " + this.sensors.report() + "\n   " + this.walk.report() + "\n   " + this.air.report() + "\n   " + this.shooter.report() + "\n   " + this.areaSensors.report() + "\n   " + this.relations.report() + "\n" + (CombatTap.ON ? "   " + CombatTap.report() + "\n" : "") + (this.passThrough.isEmpty() ? "" : "   passed through to HostBridge (not requests): " + this.passThrough + "\n");
    }

    static final class IdentityKey {
        final Object o;

        IdentityKey(Object object) {
            this.o = object;
        }

        public int hashCode() {
            return System.identityHashCode(this.o);
        }

        public boolean equals(Object object) {
            return object instanceof IdentityKey && ((IdentityKey)object).o == this.o;
        }
    }

    static final class HostSink
    implements Sink {
        HostSink() {
        }

        @Override
        public void resource(Object object) {
            HostBridge.enqueueResourceResponse((SFResourceResponseBase)object);
        }

        @Override
        public void ai(Object object) {
            HostBridge.enqueueAIResponse((SFAIResponseBase)object);
        }

        @Override
        public void response(Object object) {
            HostBridge.enqueueResponse((SFResponseBase)object);
        }
    }

    static interface Sink {
        public void resource(Object var1);

        public void ai(Object var1);

        public void response(Object var1);
    }

    static final class Stat {
        int seen;
        int answered;
        int failed;
        int ignored;
        int unknown;

        Stat() {
        }
    }
}

