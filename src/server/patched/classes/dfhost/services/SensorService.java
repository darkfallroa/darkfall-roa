// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.HostBridge;
import dfhost.cluster.ObjectMove;
import dfhost.cluster.ObjectState;
import dfhost.cluster.Router;
import dfhost.frontend.Guid;
import dfhost.services.ArrowReplay;
import dfhost.services.CastMotion;
import dfhost.services.CombatTap;
import dfhost.services.Ground;
import dfhost.services.GroundMobStability;
import dfhost.services.MobMovement;
import dfhost.services.NativeServices;
import dfhost.services.ObstacleSteering;
import dfhost.services.PirateDecks;
import dfhost.services.Refl;
import dfhost.services.RelationService;
import dfhost.services.ShooterService;
import dfhost.services.WalkBodies;
import dfhost.terrain.StaticWorld;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public final class SensorService {
    static final int SENSOR_HZ = Integer.getInteger("dfhost.services.sensorHz", 25);
    private long schedTicks;
    private long schedTickNs;
    private long schedLateNs;
    private long schedReportTicks;
    private long schedReportNs = -1L;
    private FixedRate sched;
    static final double AOI_INTERVAL = Double.parseDouble(System.getProperty("dfhost.services.aoiIntervalSec", "0.2"));
    static final float HYSTERESIS = Float.parseFloat(System.getProperty("dfhost.services.sensorHysteresis", "2.0"));
    static final boolean STRICT_ATTACH = Boolean.getBoolean("dfhost.services.sensorStrictAttach");
    static final boolean LOG_AOI = Boolean.getBoolean("dfhost.services.logAoi");
    static final int LOG_SENSORS = Integer.getInteger("dfhost.services.logSensors", 40);
    static final int LOG_DELTAS = Integer.getInteger("dfhost.services.logSensorDeltas", 60);
    static final int TEST_OBJECTS = Integer.getInteger("dfhost.services.testSensorObjects", 0);
    static final float CELL = 128.0f;
    static final int SENSOR_SPACE = 0xFFFFFF1;
    private final Map<Long, Obj> byEngine = new HashMap<Long, Obj>();
    private final Map<Long, Obj> byOwner = new HashMap<Long, Obj>();
    private final Map<Long, List<Obj>> bySpace = new HashMap<Long, List<Obj>>();
    private final Map<Long, List<Obj>> cells = new HashMap<Long, List<Obj>>();
    int aoiLogged = 0;
    long created;
    long moved;
    long removed;
    long typeChanges;
    long movesUnknown;
    long removesUnknown;
    long posMessages;
    long posMessagesUnknown;
    long mcUpdates;
    private int playerTypeChangesLogged;
    long feedSent;
    long feedFrames;
    long feedSkippedRate;
    long remoteMovesApplied;
    long remoteMovesUnknown;
    long remoteMovesRefused;
    long reports;
    long streamFeedRefused;
    long streamOutputRefused;
    private final LinkedHashSet<Obj> pendingFeed = new LinkedHashSet();
    private final List<Long> deletedFeed = new ArrayList<Long>();
    private long lastSnapshotNs;
    static final int FEED_HZ = Integer.getInteger("dfhost.services.moveFeedHz", 10);
    static final float TEST_NUDGE = Float.parseFloat(System.getProperty("dfhost.services.testNudge", "0"));
    private double lastNudge = -1.0;
    private int nudgesLogged = 0;
    volatile RelationService relations;
    volatile String lastRefusal = "";
    final WalkBodies walkBodies;
    private long nextSteeringPlan;
    private int steeringPlans;
    private int groundOrderReports;
    static final float SNAP_DOWN = Float.parseFloat(System.getProperty("dfhost.walk.snapDown", "0.5"));
    static final float GRAVITY = 9.81f;
    static final float FALL_STEER = 2.0f;
    static final float MAX_SLOPE_DEG = Float.parseFloat(System.getProperty("dfhost.walk.maxSlopeDeg", "60"));
    long falls;
    long landings;
    static final int SPHERE = 1;
    static final int AOI = 2;
    static final int REPORT = 3;
    private final Map<Long, Sensor> sensors = new LinkedHashMap<Long, Sensor>();
    private final List<Object> outbox = new ArrayList<Object>();
    private final List<String> logbox = new ArrayList<String>();
    private float[] pendingTest;
    private double testVerifyAt = -1.0;
    private double firstSensorAt = -1.0;
    private final NativeServices s;
    private int guidCounter = 0;
    int createdSensors;
    int deletedSensors;
    int modified;
    int notFound;
    int notifications;
    int receipts;
    int deferredToGeneric;
    private int loggedSensors;
    private int loggedDeltas;
    private double now;
    private final float[] c = new float[3];
    private final List<Obj> scratch = new ArrayList<Obj>(64);
    private Thread thread;
    private boolean testObjectsDropped;
    long invalidTypeObjects;
    private final Set<Long> invalidTypeLogged = new HashSet<Long>();
    static final double STATIC_PREFETCH_SEC = Double.parseDouble(System.getProperty("dfhost.staticWorld.prefetchSec", "1.0"));
    static final float STATIC_PREFETCH_RADIUS = Float.parseFloat(System.getProperty("dfhost.staticWorld.prefetchRadius", "300"));
    private double nextStaticPrefetch = 0.0;
    long staticPrefetches;
    private static Object tree;
    private static Method isDescendant;
    private static Method typeName;
    private static boolean treeTried;
    private final Map<Long, List<Long>> groupMembers = new HashMap<Long, List<Long>>();
    long mcGroupsCreated;
    long mcGroupsDeleted;
    long mcUpdatesApplied;
    long mcUpdatesBySpace;
    long mcUpdatesUnknown;
    long mcUpdatesGroupUnknown;
    private int mcLogged = 0;
    static final int LOG_MCPOS;

    static long cellKey(float f, float f2) {
        long l = (long)Math.floor(f / 128.0f);
        long l2 = (long)Math.floor(f2 / 128.0f);
        return SensorService.cellKey(l, l2);
    }

    static long cellKey(long l, long l2) {
        return (l << 32 ^ l2 & 0xFFFFFFFFL) * -7046029254386353131L;
    }

    static long spaceKey(SFGUID sFGUID) {
        return (long)sFGUID.getNodeID() << 32 | (long)sFGUID.getObjectSpaceGUID() & 0xFFFFFFFFL;
    }

    private void cellAdd(Obj obj) {
        obj.cell = SensorService.cellKey(obj.x, obj.z);
        List<Obj> list = this.cells.get(obj.cell);
        if (list == null) {
            list = new ArrayList<Obj>(4);
            this.cells.put(obj.cell, list);
        }
        list.add(obj);
    }

    private void cellRemove(Obj obj) {
        List<Obj> list = this.cells.get(obj.cell);
        if (list != null) {
            list.remove(obj);
            if (list.isEmpty()) {
                this.cells.remove(obj.cell);
            }
        }
    }

    synchronized List<Obj> objectsWithin(float f, float f2, float f3, float f4) {
        ArrayList<Obj> arrayList = new ArrayList<Obj>();
        long l = (long)Math.floor((f - f4) / 128.0f);
        long l2 = (long)Math.floor((f + f4) / 128.0f);
        long l3 = (long)Math.floor((f3 - f4) / 128.0f);
        long l4 = (long)Math.floor((f3 + f4) / 128.0f);
        float f5 = f4 * f4;
        for (long i = l; i <= l2; ++i) {
            for (long j = l3; j <= l4; ++j) {
                List<Obj> list = this.cells.get(SensorService.cellKey(i, j));
                if (list == null) continue;
                for (Obj obj : list) {
                    float f6;
                    float f7;
                    float f8;
                    if (obj.removed || obj.type < 0 || !((f8 = obj.x - f) * f8 + (f7 = obj.y - f2) * f7 + (f6 = obj.z - f3) * f6 <= f5)) continue;
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    synchronized Obj objectByEngineOrOwner(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        if (obj == null) {
            obj = this.byOwner.get(sFGUID.getGUID());
        }
        return obj == null || obj.removed ? null : obj;
    }

    synchronized Obj objectByEngine(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        return obj == null || obj.removed ? null : obj;
    }

    synchronized void objectModel(SFGUID sFGUID, String string) {
        Obj obj = this.objectByEngine(sFGUID);
        if (obj != null && string != null && string.length() > 0) {
            obj.model = string;
        }
    }

    synchronized boolean objectTypeChanged(SFGUID sFGUID, int n) {
        Obj obj = this.objectByEngine(sFGUID);
        if (obj == null || n <= 0) {
            return false;
        }
        if (obj.type != n) {
            ++this.typeChanges;
            int n2 = sFGUID.getObjectSpaceGUID();
            if (n2 >= 50000 && n2 < 1100000 && this.playerTypeChangesLogged++ < 24) {
                this.log("sensors: player target type " + sFGUID + ": " + obj.type + " -> " + n);
            }
        }
        obj.type = n;
        return true;
    }

    public synchronized void objectCreated(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n, SFVector3 sFVector3) {
        if (sFGUID == null) {
            return;
        }
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        for (Obj object2 : this.byEngine.values()) {
            if (!object2.remoteReplica || object2.engine.equals((Object)sFGUID) || object2.engine.getObjectSpaceGUID() != sFGUID.getObjectSpaceGUID() || object2.engine.getObjectGUID() != sFGUID.getObjectGUID()) continue;
            arrayList.add(object2.engine);
        }
        for (SFGUID sFGUID4 : arrayList) {
            this.objectRemoved(sFGUID4);
        }
        Object object3 = this.byEngine.get(sFGUID.getGUID());
        if (object3 == null) {
            object3 = new Obj(sFGUID);
            this.byEngine.put(sFGUID.getGUID(), (Obj)object3);
            ++this.created;
        } else {
            this.cellRemove((Obj)object3);
            if (((Obj)object3).owner != null) {
                this.byOwner.remove(((Obj)object3).owner.getGUID());
            }
            this.spaceRemove((Obj)object3);
        }
        ((Obj)object3).owner = sFGUID3 != null && sFGUID3.getGUID() != 0L ? sFGUID3 : sFGUID2;
        ((Obj)object3).requester = sFGUID2;
        ((Obj)object3).remoteReplica = false;
        ((Obj)object3).type = n;
        if (n < 0) {
            ++this.invalidTypeObjects;
            if (this.invalidTypeLogged.add(sFGUID.getGUID()) && this.invalidTypeLogged.size() <= 200) {
                this.log("sensors: object " + sFGUID + " (owner " + ((Obj)object3).owner + ") created with resource type " + n + " at " + sFVector3 + ": never answered in a line / disc / sphere query");
            }
        }
        if (sFVector3 != null) {
            ((Obj)object3).x = sFVector3.x;
            ((Obj)object3).y = sFVector3.y;
            ((Obj)object3).z = sFVector3.z;
        }
        ((Obj)object3).motionStartNs = ((Obj)object3).motionEndNs = (((Obj)object3).positionNs = System.nanoTime());
        ((Obj)object3).removed = false;
        if (((Obj)object3).owner != null) {
            this.byOwner.put(((Obj)object3).owner.getGUID(), (Obj)object3);
        }
        LinkedHashSet<Long> linkedHashSet = new LinkedHashSet<Long>();
        if (((Obj)object3).owner != null) {
            linkedHashSet.add(SensorService.spaceKey(((Obj)object3).owner));
        }
        if (sFGUID2 != null) {
            linkedHashSet.add(SensorService.spaceKey(sFGUID2));
        }
        ((Obj)object3).spaceKeys = new long[linkedHashSet.size()];
        int n2 = 0;
        for (Long l : linkedHashSet) {
            ((Obj)object3).spaceKeys[n2++] = l;
            List<Obj> list = this.bySpace.get(l);
            if (list == null) {
                list = new ArrayList<Obj>(2);
                this.bySpace.put(l, list);
            }
            list.add((Obj)object3);
        }
        this.cellAdd((Obj)object3);
    }

    private void spaceRemove(Obj obj) {
        for (long l : obj.spaceKeys) {
            List<Obj> list = this.bySpace.get(l);
            if (list == null) continue;
            list.remove(obj);
            if (!list.isEmpty()) continue;
            this.bySpace.remove(l);
        }
        obj.spaceKeys = new long[0];
    }

    public synchronized boolean objectMoved(SFGUID sFGUID, float f, float f2, float f3) {
        if (sFGUID == null) {
            return false;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        if (obj == null) {
            ++this.movesUnknown;
            return false;
        }
        this.move(obj, f, f2, f3);
        ++this.moved;
        return true;
    }

    synchronized void objectRelocated(SFGUID sFGUID, float f, float f2, float f3) {
        if (!this.objectMoved(sFGUID, f, f2, f3)) {
            return;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        obj.motionStartNs = obj.motionEndNs = obj.positionNs;
        obj.rayPoses = null;
        obj.playerRayPoses = null;
    }

    private void move(Obj obj, float f, float f2, float f3) {
        this.move(obj, f, f2, f3, true);
    }

    private void move(Obj obj, float f, float f2, float f3, boolean bl) {
        long l;
        if ((ShooterService.MOVING_BODIES || CastMotion.RAYS || CastMotion.MOB_ORIGIN) && !obj.remoteReplica && obj.owner != null && (obj.aiMovementStream || obj.owner.getObjectSpaceGUID() >= 50000)) {
            SensorService.noteMotion(obj, f, f2, f3, System.nanoTime());
        }
        if ((l = SensorService.cellKey(f, f3)) != obj.cell) {
            this.cellRemove(obj);
            obj.x = f;
            obj.y = f2;
            obj.z = f3;
            this.cellAdd(obj);
        } else {
            obj.x = f;
            obj.y = f2;
            obj.z = f3;
        }
        if (bl && !obj.remoteDriven && !obj.remoteReplica && FEED_HZ > 0) {
            obj.feedPending = true;
            this.pendingFeed.add(obj);
        }
        if (this.relations != null) {
            this.relations.parentMoved(obj.engine);
        }
    }

    static void noteMotion(Obj obj, float f, float f2, float f3, long l) {
        float f4 = obj.x - f;
        float f5 = obj.y - f2;
        float f6 = obj.z - f3;
        float f7 = f4 * f4 + f5 * f5 + f6 * f6;
        if (f7 != 0.0f) {
            long l2 = l - obj.positionNs;
            obj.motionStartNs = l2 > 0L && l2 <= 150000000L && f7 <= 4.0f ? obj.positionNs : l;
            obj.motionEndNs = l;
            obj.motionX = f4;
            obj.motionY = f5;
            obj.motionZ = f6;
            if (CastMotion.RAYS) {
                CastMotion.notePose(obj, f, f2, f3, l, obj.motionStartNs != l);
            }
        } else if (obj.rayPoses != null) {
            obj.rayPoses.add(l, f, f2, f3);
        }
        obj.positionNs = l;
    }

    private void rotate(Obj obj, float f, float f2, float f3, float f4, boolean bl) {
        obj.qx = f;
        obj.qy = f2;
        obj.qz = f3;
        obj.qw = f4;
        if (bl && !obj.remoteDriven && !obj.remoteReplica && FEED_HZ > 0) {
            obj.feedPending = true;
            this.pendingFeed.add(obj);
        }
        if (this.relations != null) {
            this.relations.parentMoved(obj.engine);
        }
    }

    public synchronized boolean objectMoved(SFGUID sFGUID, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (sFGUID == null) {
            return false;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        if (obj == null) {
            ++this.movesUnknown;
            return false;
        }
        this.move(obj, f, f2, f3, true);
        this.rotate(obj, f4, f5, f6, f7, true);
        ++this.moved;
        return true;
    }

    public synchronized boolean objectRotated(SFGUID sFGUID, float f, float f2, float f3, float f4) {
        if (sFGUID == null) {
            return false;
        }
        Obj obj = this.byEngine.get(sFGUID.getGUID());
        if (obj == null) {
            return false;
        }
        this.rotate(obj, f, f2, f3, f4, true);
        return true;
    }

    synchronized boolean patrol(SFGUID sFGUID, boolean bl, boolean bl2, long l) {
        Obj obj = this.objectByEngine(sFGUID);
        if (obj == null || obj.remoteReplica) {
            return false;
        }
        if (!bl) {
            obj.patrol = null;
            return false;
        }
        if (obj.patrol == null) {
            obj.patrol = new GroundMobStability.Patrol();
        }
        obj.patrol.observed = l;
        boolean bl3 = obj.patrol.waiting(l);
        obj.patrol.observeSkill(bl2, obj.x, obj.z, l);
        if (!bl3 && obj.patrol.waiting(l) && this.groundOrderReports++ < 24) {
            this.log("mob movement: stopped stationary patrol animation " + obj.engine + " type=" + obj.type + " at " + obj.pos());
        }
        return obj.patrol.signalStop(l);
    }

    synchronized boolean allowPatrol(SFGUID sFGUID, long l) {
        Obj obj = this.objectByEngine(sFGUID);
        return obj == null || obj.patrol == null || !obj.patrol.waiting(l);
    }

    synchronized void patrolStep(Obj obj, float f, boolean bl, boolean bl2, long l) {
        GroundMobStability.Patrol patrol = obj.patrol;
        if (patrol == null || l - patrol.observed > 250000000L) {
            return;
        }
        if (!bl || !bl2 && "collision-loading".equals(this.lastRefusal)) {
            patrol.reset();
            return;
        }
        if (patrol.record(obj.x, obj.z, f, l) && this.groundOrderReports++ < 24) {
            this.log("mob movement: idle patrol stalled " + obj.engine + " type=" + obj.type + " at " + obj.pos());
        }
    }

    synchronized boolean groundOrder(SFGUID sFGUID, int n, long l) {
        float f;
        GroundMobStability.State state;
        Obj obj = this.objectByEngine(sFGUID);
        if (obj == null || obj.remoteReplica || !this.walkBodies.sweep || Float.isNaN(this.walkBodies.waterLimit(obj))) {
            return true;
        }
        if (obj.groundOrder == null) {
            obj.groundOrder = new GroundMobStability.State();
        }
        if (!(state = obj.groundOrder).permits(n, obj.x, obj.z, l)) {
            return false;
        }
        if (n == 0 || !GroundMobStability.probeDue(state, l)) {
            return true;
        }
        WalkBodies.Shape shape = this.walkBodies.shapeOf(obj, l);
        if (shape == null || shape.tile != null || shape.n == 0) {
            return true;
        }
        double d = Math.atan2(2.0f * (obj.qx * obj.qz + obj.qw * obj.qy), 1.0f - 2.0f * (obj.qx * obj.qx + obj.qy * obj.qy));
        float[] fArray = GroundMobStability.heading(n, d);
        float f2 = obj.x + 0.65f * fArray[0];
        int n2 = this.walkBodies.steeringClear(obj, shape, obj.x, obj.y, obj.z, f2, f = obj.z + 0.65f * fArray[1], d);
        if (n2 != 0) {
            return true;
        }
        state.block(n, l);
        if (this.groundOrderReports++ < 24) {
            this.log("mob movement: blocked side/back step " + obj.engine + " type=" + obj.type + " direction=" + n);
        }
        return false;
    }

    synchronized void groundStopped(SFGUID sFGUID) {
        Obj obj = this.objectByEngine(sFGUID);
        if (obj != null && obj.groundOrder != null) {
            obj.groundOrder.stopped();
        }
    }

    synchronized SFVector2 steerAround(SFGUID sFGUID, SFGUID sFGUID2, SFVector2 sFVector2) {
        MobMovement mobMovement;
        boolean bl;
        Obj obj = this.objectByEngineOrOwner(sFGUID);
        if (obj == null) {
            obj = this.objectByEngineOrOwner(sFGUID2);
        }
        if (obj == null || obj.remoteReplica || !this.walkBodies.sweep || Float.isNaN(this.walkBodies.waterLimit(obj))) {
            return sFVector2;
        }
        long l = System.nanoTime();
        if (obj.steering == null) {
            obj.steering = new ObstacleSteering.State();
        }
        ObstacleSteering.State state = obj.steering;
        SFVector2 sFVector22 = state.follow(obj.x, obj.z, sFVector2.x, sFVector2.y, l);
        if (l - state.nextCheck < 0L) {
            return sFVector22 != null ? sFVector22 : (state.waitingOnBlockedGoal(sFVector2.x, sFVector2.y) ? null : sFVector2);
        }
        final Obj obj2 = obj;
        final WalkBodies.Shape shape = this.walkBodies.shapeOf(obj, l);
        if (shape == null || shape.n == 0 || shape.tile != null) {
            return sFVector2;
        }
        ObstacleSteering.Surface surface = new ObstacleSteering.Surface(){

            @Override
            public float floor(float f, float f2, float f3, float f4, float f5) {
                float f6 = Ground.walkGround(f4, f5, f2, f, f3, ((SensorService)SensorService.this).s.ai.walkSurfaces);
                return ObstacleSteering.finite(f6) && !SensorService.this.tooDeep(obj2, f4, f5, f6) ? f6 : Float.NaN;
            }

            @Override
            public int clear(float f, float f2, float f3, float f4, float f5) {
                return SensorService.this.walkBodies.steeringClear(obj2, shape, f, f2, f3, f4, f5);
            }
        };
        state.nextCheck = l + ObstacleSteering.checkDelay(true);
        if (sFVector22 != null) {
            if (ObstacleSteering.routeSegmentClear(surface, obj.x, obj.y, obj.z, sFVector22.x, sFVector22.y)) {
                return sFVector22;
            }
            state.route = null;
        }
        boolean bl2 = bl = (mobMovement = MobMovement.forType(obj.type)) == null ? ObstacleSteering.blockedAhead(surface, obj.x, obj.y, obj.z, sFVector2.x, sFVector2.y) : ObstacleSteering.blockedAhead(surface, obj.x, obj.y, obj.z, sFVector2.x, sFVector2.y, mobMovement.look);
        if (!bl) {
            state.clearBlockedGoal();
            return sFVector2;
        }
        if (l - this.nextSteeringPlan < 0L) {
            state.blockGoal(sFVector2.x, sFVector2.y);
            return state.waitingOnBlockedGoal(sFVector2.x, sFVector2.y) ? null : sFVector2;
        }
        this.nextSteeringPlan = l + 60000000L;
        float f = Math.max(0.8f, Math.min(1.6f, shape.radius() * 0.8f));
        float[] fArray = ObstacleSteering.detour(surface, obj.x, obj.y, obj.z, sFVector2.x, sFVector2.y, f);
        if (fArray == null) {
            state.nextCheck = l + ObstacleSteering.checkDelay(false);
            state.blockGoal(sFVector2.x, sFVector2.y);
            return state.waitingOnBlockedGoal(sFVector2.x, sFVector2.y) ? null : sFVector2;
        }
        state.clearBlockedGoal();
        state.begin(fArray, sFVector2.x, sFVector2.y, l);
        if (this.steeringPlans++ < 20) {
            this.log("obstacle steering: " + obj.engine + " detour " + fArray.length / 2 + " points from " + obj.pos() + " towards " + sFVector2 + ", first [" + fArray[0] + "," + fArray[1] + "]");
        }
        return state.follow(obj.x, obj.z, sFVector2.x, sFVector2.y, l);
    }

    synchronized void walkTickBegin(long l) {
        this.walkTickBegin(l, true);
    }

    synchronized void walkTickBegin(long l, boolean bl) {
        WalkBodies walkBodies = this.walkBodies;
        walkBodies.pollSwitches(l);
        if (!bl || !walkBodies.separation && !walkBodies.sweep && !walkBodies.probe) {
            return;
        }
        walkBodies.gridClear();
        for (Obj obj : this.byEngine.values()) {
            walkBodies.gridAdd(obj);
        }
        walkBodies.maybeProbe(l);
    }

    private float[] freeStep(Obj obj, float f, float f2) {
        WalkBodies walkBodies = this.walkBodies;
        if (!walkBodies.active()) {
            return Ground.walkStep(obj.x, obj.y, obj.z, f, f2);
        }
        float[] fArray = walkBodies.step(obj, f, f2);
        if (fArray == null && "body".equals(walkBodies.lastHit)) {
            ++walkBodies.refusedBody;
        }
        return fArray;
    }

    synchronized boolean walk(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        return this.walk(sFGUID, sFVector3, f, null, 0.0f);
    }

    synchronized boolean walk(SFGUID sFGUID, SFVector3 sFVector3, float f, float[] fArray, float f2) {
        float f3;
        float[] fArray2;
        Obj obj = this.objectByEngine(sFGUID);
        if (obj == null || obj.remoteReplica) {
            this.lastRefusal = "noobject";
            return false;
        }
        boolean bl = fArray != null && fArray[0] != 0.0f;
        float f4 = (float)Math.sqrt(sFVector3.x * sFVector3.x + sFVector3.z * sFVector3.z);
        if (!bl && (f4 < 1.0E-6f || Float.isNaN(f) || Float.isInfinite(f))) {
            this.lastRefusal = "nodirection";
            return false;
        }
        float f5 = f4 < 1.0E-6f ? 0.0f : sFVector3.x / Math.max(1.0f, f4);
        float f6 = f4 < 1.0E-6f ? 0.0f : sFVector3.z / Math.max(1.0f, f4);
        double d = Math.atan2(2.0f * (obj.qx * obj.qz + obj.qw * obj.qy), 1.0f - 2.0f * (obj.qx * obj.qx + obj.qy * obj.qy));
        float f7 = (float)Math.cos(d);
        float f8 = (float)Math.sin(d);
        float f9 = f7 * f5 + f8 * f6;
        float f10 = -f8 * f5 + f7 * f6;
        if (bl) {
            f = Math.min(Float.isNaN(f) ? 0.0f : f, 2.0f * f2);
        }
        float f11 = obj.x + f9 * f;
        float f12 = obj.z + f10 * f;
        if (!PirateDecks.decks.isEmpty() && (fArray2 = PirateDecks.step(obj.type, obj.x, obj.y, obj.z, f11, f12)) != null) {
            if (fArray != null) {
                fArray[0] = 0.0f;
            }
            if (fArray2.length == 0) {
                this.lastRefusal = "deck";
                return false;
            }
            this.move(obj, fArray2[0], fArray2[1], fArray2[2], true);
            ++this.moved;
            return true;
        }
        float[] fArray3 = fArray2 = f > 0.0f ? this.freeStep(obj, f11, f12) : null;
        if (f > 0.0f && fArray2 == null) {
            String string = this.lastRefusal = this.walkBodies.active() && !this.walkBodies.lastHit.isEmpty() ? this.walkBodies.lastHit : "wall";
            if (!bl) {
                return false;
            }
        }
        if (fArray2 != null) {
            f11 = fArray2[0];
            f12 = fArray2[1];
        } else {
            f11 = obj.x;
            f12 = obj.z;
        }
        float f13 = Ground.walkGround(f11, f12, obj.y, obj.x, obj.z, bl ? null : this.s.ai.walkSurfaces);
        if (Float.isNaN(f13)) {
            this.lastRefusal = "noground";
            return false;
        }
        if (!bl && f > 0.0f && this.tooDeep(obj, f11, f12, f13)) {
            ++this.walkBodies.refusedWater;
            this.lastRefusal = "water";
            return false;
        }
        if (fArray != null) {
            if (bl || obj.y - f13 > SNAP_DOWN) {
                fArray[0] = fArray[0] - 9.81f * f2;
                float f14 = obj.y + fArray[0] * f2;
                if (f14 <= f13) {
                    f14 = f13;
                    fArray[0] = 0.0f;
                    ++this.landings;
                } else if (!bl) {
                    ++this.falls;
                }
                this.move(obj, f11, f14, f12, true);
                ++this.moved;
                return true;
            }
            f3 = (float)Math.hypot(f11 - obj.x, f12 - obj.z);
            if (f3 > 1.0E-4f) {
                double d2 = Math.atan2(f13 - obj.y, Math.max(f3, 0.25f));
                double d3 = Math.toRadians(MAX_SLOPE_DEG);
                double d4 = Math.abs(d2);
                float f15 = 1.0f;
                if (d4 > 0.3 * d3) {
                    f15 = (float)(1.0 - 0.3 * Math.min(1.0, (d4 - 0.3 * d3) / (0.7 * d3)));
                }
                if (d2 < 0.0) {
                    f15 = 2.0f - f15;
                }
                if (f15 != 1.0f) {
                    float f16;
                    float f17 = obj.x + (f11 - obj.x) * f15;
                    float f18 = obj.z + (f12 - obj.z) * f15;
                    float[] fArray4 = this.freeStep(obj, f17, f18);
                    float f19 = f16 = fArray4 == null ? Float.NaN : Ground.walkGround(fArray4[0], fArray4[1], obj.y, obj.x, obj.z, this.s.ai.walkSurfaces);
                    if (!Float.isNaN(f16) && obj.y - f16 <= SNAP_DOWN && !this.tooDeep(obj, fArray4[0], fArray4[1], f16)) {
                        f11 = fArray4[0];
                        f12 = fArray4[1];
                        f13 = f16;
                    }
                }
            }
        }
        if (Ground.MAX_DROP > 0.0f && obj.y - f13 > Ground.MAX_DROP && !Float.isNaN(f3 = Ground.walkGround(obj.x, obj.z, obj.y)) && obj.y - f3 <= Ground.MAX_DROP && f3 - f13 > Ground.MAX_DROP) {
            ++Ground.walkLedge;
            this.lastRefusal = "ledge";
            return false;
        }
        this.move(obj, f11, f13, f12, true);
        ++this.moved;
        return true;
    }

    private boolean tooDeep(Obj obj, float f, float f2, float f3) {
        if (!this.walkBodies.waterWall) {
            return false;
        }
        float f4 = this.walkBodies.waterLimit(obj);
        if (Float.isNaN(f4)) {
            return false;
        }
        float f5 = Ground.liquidHeight(f, f2);
        if (Float.isNaN(f5) || f5 - f3 <= f4) {
            return false;
        }
        float f6 = Ground.liquidHeight(obj.x, obj.z);
        float f7 = Float.isNaN(f6) ? 0.0f : f6 - obj.y;
        return f5 - f3 > f7 + 0.01f;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void carryDecks() {
        List<float[]> list = PirateDecks.carryPlan();
        if (list.isEmpty()) {
            return;
        }
        SensorService sensorService = this;
        synchronized (sensorService) {
            for (float[] fArray : list) {
                float f = fArray[8] - fArray[4];
                boolean bl = fArray[1] != fArray[5] || fArray[3] != fArray[7] || f != 0.0f || fArray[2] != fArray[6];
                int n = 0;
                int n2 = 0;
                String string = "";
                for (Obj obj : new ArrayList<Obj>(this.byEngine.values())) {
                    boolean bl2;
                    float[] fArray2;
                    if (obj.removed || obj.y < fArray[2] - 8.0f || obj.y > fArray[2] + 30.0f || (fArray2 = PirateDecks.toLocal(fArray[1], fArray[3], fArray[4], obj.x, obj.z))[0] < fArray[9] - 0.5f || fArray2[0] > fArray[10] + 0.5f || fArray2[1] < fArray[11] - 0.5f || fArray2[1] > fArray[12] + 0.5f) continue;
                    if (obj.remoteReplica || obj.remoteDriven) {
                        ++n2;
                        continue;
                    }
                    ++n;
                    if (string.length() == 0) {
                        string = obj.engine + " type " + obj.type + " local " + PirateDecks.f(fArray2[0]) + "," + PirateDecks.f(obj.y - fArray[2]) + "," + PirateDecks.f(fArray2[1]);
                    }
                    boolean bl3 = bl2 = fArray[14] > 0.0f && obj.type != 0 && obj.type == (int)fArray[13];
                    if (!bl && !bl2) continue;
                    float f2 = bl2 ? fArray[15] : fArray2[0];
                    float f3 = bl2 ? fArray[17] : fArray2[1];
                    float f4 = bl2 ? fArray[16] + 0.05f : obj.y - fArray[2];
                    float[] fArray3 = PirateDecks.toWorld(fArray[5], fArray[7], fArray[8], f2, f3);
                    float f5 = fArray[6] + f4;
                    if (bl2 && !bl && Math.abs(fArray3[0] - obj.x) < 0.05f && Math.abs(fArray3[1] - obj.z) < 0.05f && Math.abs(f5 - obj.y) < 0.05f) continue;
                    this.move(obj, fArray3[0], f5, fArray3[1], true);
                    if (bl2) {
                        this.rotate(obj, 0.0f, (float)Math.sin(fArray[8] / 2.0f), 0.0f, (float)Math.cos(fArray[8] / 2.0f), true);
                    } else if (f != 0.0f) {
                        float f6 = (float)Math.sin(f / 2.0f);
                        float f7 = (float)Math.cos(f / 2.0f);
                        float f8 = f7 * obj.qx + f6 * obj.qz;
                        float f9 = f7 * obj.qy + f6 * obj.qw;
                        float f10 = f7 * obj.qz - f6 * obj.qx;
                        float f11 = f7 * obj.qw - f6 * obj.qy;
                        this.rotate(obj, f8, f9, f10, f11, true);
                    }
                    ++PirateDecks.carried;
                }
                long l = System.nanoTime();
                if (l <= PirateDecks.nextCarryLog) continue;
                PirateDecks.nextCarryLog = l + 10000000000L;
                PirateDecks.log("carry deck " + (int)fArray[0] + ": pose " + PirateDecks.f(fArray[5]) + "," + PirateDecks.f(fArray[7]) + " yaw " + PirateDecks.f((float)Math.toDegrees(fArray[8])) + ", on deck " + n + " local + " + n2 + " remote objects; e.g. " + string + "; carried total " + PirateDecks.carried);
            }
        }
    }

    synchronized void moveSensorsOf(SFGUID sFGUID, float f, float f2, float f3) {
        if (sFGUID == null) {
            return;
        }
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.ada == null || sensor.attached != null || sensor.attachedGuid != null || sensor.kind != 1 || !sensor.ada.equals((Object)sFGUID)) continue;
            sensor.x = f;
            sensor.y = f2;
            sensor.z = f3;
        }
    }

    public synchronized void objectMovedRemote(long l, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean bl;
        Obj obj = this.byEngine.get(l);
        if (obj == null) {
            SFGUID sFGUID = new SFGUID(l);
            obj = this.byEngine.get(new SFGUID(NativeServices.OWN_NODE, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).getGUID());
        }
        if (obj == null) {
            ++this.remoteMovesUnknown;
            return;
        }
        int n = new SFGUID(l).getNodeID();
        int n2 = obj.engine == null ? 0 : obj.engine.getObjectSpaceGUID();
        boolean bl2 = bl = n2 >= 50000 && n2 < 1100000;
        if (!obj.remoteReplica && !bl && NativeServices.OWN_NODE >= 400 && NativeServices.OWN_NODE < 500 && n >= 300 && n < 400) {
            ++this.remoteMovesRefused;
            return;
        }
        if (obj.aiMovementStream) {
            ++this.streamFeedRefused;
            return;
        }
        if (obj.remoteReplica) {
            obj.remoteSeenNs = System.nanoTime();
        }
        obj.remoteDriven = true;
        this.pendingFeed.remove(obj);
        obj.feedPending = false;
        if (obj.x != f || obj.y != f2 || obj.z != f3) {
            this.move(obj, f, f2, f3, false);
        }
        this.rotate(obj, f4, f5, f6, f7, false);
        ++this.remoteMovesApplied;
        ++this.moved;
    }

    public synchronized void objectStateRemote(long l, byte[] byArray) {
        int n;
        Obj obj = this.byEngine.get(l);
        if (byArray.length == 0) {
            if (obj != null && obj.remoteReplica) {
                this.objectRemoved(obj.engine);
            }
            return;
        }
        float[] fArray = ObjectState.transform(byArray);
        SFGUID sFGUID = new SFGUID(l);
        Obj obj2 = this.byEngine.get(new SFGUID(NativeServices.OWN_NODE, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).getGUID());
        if (obj != null && !obj.remoteReplica || obj2 != null && !obj2.remoteReplica) {
            if (sFGUID.getNodeID() >= 400 && sFGUID.getNodeID() < 500 && NativeServices.OWN_NODE >= 300 && NativeServices.OWN_NODE < 400) {
                this.objectMovedRemote(l, fArray[0], fArray[1], fArray[2], fArray[3], fArray[4], fArray[5], fArray[6]);
            }
            return;
        }
        if (obj == null) {
            this.objectCreated(sFGUID, new SFGUID(ObjectState.getLong(byArray, 8)), new SFGUID(ObjectState.getLong(byArray, 0)), ObjectState.resourceType(byArray), new SFVector3(fArray[0], fArray[1], fArray[2]));
            obj = this.byEngine.get(l);
            obj.remoteReplica = true;
        }
        if ((n = ObjectState.resourceType(byArray)) > 0) {
            obj.type = n;
        }
        this.move(obj, fArray[0], fArray[1], fArray[2], false);
        this.rotate(obj, fArray[3], fArray[4], fArray[5], fArray[6], false);
        obj.remoteSeenNs = System.nanoTime();
    }

    synchronized List<Object[]> snapshotFeed(long l) {
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>();
        for (Long object : this.deletedFeed) {
            arrayList.add(new Object[]{object, new byte[0]});
        }
        this.deletedFeed.clear();
        if (l - this.lastSnapshotNs < 2000000000L) {
            return arrayList;
        }
        this.lastSnapshotNs = l;
        for (Obj obj : this.byEngine.values()) {
            if (obj.remoteReplica || obj.remoteDriven || obj.removed) continue;
            arrayList.add(new Object[]{obj.engine.getGUID(), ObjectState.encode(SensorService.ownerOf(obj).getGUID(), obj.requester == null ? SensorService.ownerOf(obj).getGUID() : obj.requester.getGUID(), obj.type, new float[]{obj.x, obj.y, obj.z, obj.qx, obj.qy, obj.qz, obj.qw})});
        }
        return arrayList;
    }

    private synchronized List<Object[]> drainFeed(long l) {
        if (this.pendingFeed.isEmpty()) {
            return null;
        }
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>();
        long l2 = 1000000000L / (long)Math.max(1, FEED_HZ);
        Iterator iterator = this.pendingFeed.iterator();
        while (iterator.hasNext()) {
            Obj obj = (Obj)iterator.next();
            if (obj.removed) {
                iterator.remove();
                obj.feedPending = false;
                continue;
            }
            if (l != Long.MAX_VALUE && l - obj.feedNs < l2) {
                ++this.feedSkippedRate;
                continue;
            }
            iterator.remove();
            obj.feedPending = false;
            if (obj.x == obj.fx && obj.y == obj.fy && obj.z == obj.fz && obj.qx == obj.fqx && obj.qy == obj.fqy && obj.qz == obj.fqz && obj.qw == obj.fqw) continue;
            obj.feedNs = l == Long.MAX_VALUE ? 0L : l;
            obj.fx = obj.x;
            obj.fy = obj.y;
            obj.fz = obj.z;
            obj.fqx = obj.qx;
            obj.fqy = obj.qy;
            obj.fqz = obj.qz;
            obj.fqw = obj.qw;
            arrayList.add(new Object[]{obj.engine.getGUID(), ObjectMove.encode(obj.x, obj.y, obj.z, obj.qx, obj.qy, obj.qz, obj.qw)});
        }
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void flushFeed() {
        if (FEED_HZ <= 0) {
            return;
        }
        Router router = HostBridge.routerIfAny();
        if (router == null) {
            return;
        }
        List<Integer> list = router.feedNodes();
        if (list.isEmpty()) {
            return;
        }
        for (Object[] objectArray : this.snapshotFeed(System.nanoTime())) {
            for (Integer objectArray2 : list) {
                router.sendFrame(32514, (Long)objectArray[0], new SFGUID(objectArray2.intValue(), 0, 0).getGUID(), (byte[])objectArray[1]);
            }
        }
        List<Object[]> list2 = this.drainFeed(System.nanoTime());
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int n = 0;
        for (Object[] objectArray : list2) {
            long l = (Long)objectArray[0];
            for (Integer n2 : list) {
                if (!router.sendFrame(32513, l, new SFGUID(n2.intValue(), 0, 0).getGUID(), (byte[])objectArray[1])) continue;
                ++n;
            }
        }
        SensorService sensorService = this;
        synchronized (sensorService) {
            this.feedFrames += (long)list2.size();
            this.feedSent += (long)n;
        }
    }

    synchronized int testPendingFeed() {
        return this.pendingFeed.size();
    }

    List<Object[]> testDrainFeed() {
        return this.drainFeed(Long.MAX_VALUE);
    }

    public synchronized int objectsMovedInSpace(int n, int n2, float f, float f2, float f3) {
        List<Obj> list = this.bySpace.get((long)n << 32 | (long)n2 & 0xFFFFFFFFL);
        if (list == null) {
            return 0;
        }
        for (Obj obj : list) {
            this.move(obj, f, f2, f3);
        }
        this.moved += (long)list.size();
        return list.size();
    }

    public synchronized void objectRemoved(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        Obj obj = this.byEngine.remove(sFGUID.getGUID());
        if (obj == null) {
            ++this.removesUnknown;
            return;
        }
        obj.removed = true;
        this.pendingFeed.remove(obj);
        if (!obj.remoteReplica) {
            this.deletedFeed.add(sFGUID.getGUID());
        }
        this.cellRemove(obj);
        if (obj.owner != null) {
            this.byOwner.remove(obj.owner.getGUID());
        }
        this.spaceRemove(obj);
        ++this.removed;
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.attached != obj) continue;
            sensor.attached = null;
            sensor.detached = true;
        }
    }

    public synchronized int objectCount() {
        return this.byEngine.size();
    }

    public synchronized Obj find(SFGUID sFGUID) {
        return sFGUID == null ? null : this.byEngine.get(sFGUID.getGUID());
    }

    private List<Obj> query(float f, float f2, float f3, float f4, Obj obj, List<Obj> list) {
        list.clear();
        int n = (int)Math.floor((f - f4) / 128.0f);
        int n2 = (int)Math.floor((f + f4) / 128.0f);
        int n3 = (int)Math.floor((f3 - f4) / 128.0f);
        int n4 = (int)Math.floor((f3 + f4) / 128.0f);
        float f5 = f4 * f4;
        for (int i = n; i <= n2; ++i) {
            for (int j = n3; j <= n4; ++j) {
                List<Obj> list2 = this.cells.get(SensorService.cellKey(i, j));
                if (list2 == null) continue;
                for (int i2 = 0; i2 < list2.size(); ++i2) {
                    float f6;
                    float f7;
                    float f8;
                    Obj obj2 = list2.get(i2);
                    if (obj2 == obj || obj2.removed || !((f8 = obj2.x - f) * f8 + (f7 = obj2.y - f2) * f7 + (f6 = obj2.z - f3) * f6 <= f5)) continue;
                    list.add(obj2);
                }
            }
        }
        return list;
    }

    SensorService(NativeServices nativeServices, boolean bl) {
        this.s = nativeServices;
        this.walkBodies = new WalkBodies(nativeServices);
        if (bl) {
            this.thread = new Thread("dfhost-sensors"){

                /*
                 * WARNING - Removed try catching itself - possible behaviour change.
                 */
                @Override
                public void run() {
                    long l = System.nanoTime();
                    FixedRate fixedRate = new FixedRate(SENSOR_HZ);
                    SensorService sensorService = SensorService.this;
                    synchronized (sensorService) {
                        SensorService.this.sched = fixedRate;
                    }
                    while (true) {
                        long l2;
                        try {
                            l2 = fixedRate.awaitNext();
                        }
                        catch (InterruptedException interruptedException) {
                            return;
                        }
                        long l3 = System.nanoTime();
                        try {
                            SensorService.this.tick((double)(l3 - l) / 1.0E9);
                        }
                        catch (Throwable throwable) {
                            NativeServices.log("sensors: tick threw " + throwable);
                        }
                        SensorService sensorService2 = SensorService.this;
                        synchronized (sensorService2) {
                            SensorService.this.schedTicks++;
                            SensorService.this.schedTickNs = SensorService.this.schedTickNs + (System.nanoTime() - l3);
                            SensorService.this.schedLateNs = SensorService.this.schedLateNs + l2;
                        }
                    }
                }
            };
            this.thread.setDaemon(true);
            this.thread.start();
        }
    }

    static boolean handles(int n) {
        switch (n) {
            case 517: 
            case 527: 
            case 531: 
            case 532: 
            case 533: 
            case 534: 
            case 535: 
            case 540: 
            case 541: {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    boolean handle(Object object, NativeServices.Stat stat) {
        boolean bl;
        int n = Refl.getInt(object, "jsf");
        if (!SensorService.handles(n)) {
            SensorService sensorService = this;
            synchronized (sensorService) {
                ++this.deferredToGeneric;
            }
            return this.s.requests.handle(object, stat);
        }
        SensorService sensorService = this;
        synchronized (sensorService) {
            bl = this.handleLocked(object, stat, n);
        }
        this.flush();
        return bl;
    }

    private void pickTestSensor() {
        this.testObjectsDropped = true;
        Sensor sensor = null;
        for (Sensor sensor2 : this.sensors.values()) {
            if (sensor2.kind != 1 || sensor2.attachedGuid != null && sensor2.attached == null) continue;
            if (sensor == null) {
                sensor = sensor2;
            }
            try {
                Object object = SensorService.lookup(sensor2.ada);
                if (object == null || !Refl.isA(object, "eal")) continue;
                sensor = sensor2;
                break;
            }
            catch (Throwable throwable) {
            }
        }
        if (sensor == null) {
            this.log("sensors: testSensorObjects: no live sphere sensor to drop the objects into");
            return;
        }
        this.log("sensors: testSensorObjects: dropping into " + sensor + " (requester class " + SensorService.requesterClass(sensor.ada) + ", " + this.sensors.size() + " sensors live)");
        this.pendingTest = new float[]{sensor.x, sensor.y, sensor.z, sensor.radius};
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void flush() {
        float[] fArray;
        ArrayList<String> arrayList;
        ArrayList<Object> arrayList2;
        Object object = this;
        synchronized (object) {
            if (this.outbox.isEmpty() && this.logbox.isEmpty() && this.pendingTest == null) {
                return;
            }
            arrayList2 = new ArrayList<Object>(this.outbox);
            this.outbox.clear();
            arrayList = new ArrayList<String>(this.logbox);
            this.logbox.clear();
            fArray = this.pendingTest;
            this.pendingTest = null;
        }
        for (String string : arrayList) {
            NativeServices.log(string);
        }
        for (Object e : arrayList2) {
            this.s.sendResponse(e);
        }
        if (fArray != null) {
            this.s.testSensorObjects(fArray[0], fArray[1], fArray[2], fArray[3]);
            object = this;
            synchronized (object) {
                this.testVerifyAt = this.now + 4.0;
            }
        }
    }

    private void log(String string) {
        this.logbox.add(string);
    }

    synchronized long testInvalidTypeObjects() {
        return this.invalidTypeObjects;
    }

    private boolean handleLocked(Object object, NativeServices.Stat stat, int n) {
        SFGUID sFGUID = (SFGUID)Refl.getOr(object, "ada", null);
        SFGUID sFGUID2 = (SFGUID)Refl.getOr(object, "GUID", null);
        SFGUID sFGUID3 = (SFGUID)Refl.getOr(object, "ab", null);
        int n2 = 0;
        SFGUID sFGUID4 = null;
        switch (n) {
            case 533: 
            case 534: {
                sFGUID4 = this.sensorGuid(sFGUID3, sFGUID);
                Sensor sensor = new Sensor(sFGUID4, 1, n, sFGUID, sFGUID2);
                sensor.radius = Refl.getFloat(object, "wC");
                sensor.interval = Math.max((double)Refl.getFloat(object, "wB"), 1.0 / (double)SENSOR_HZ);
                sensor.typeFilter = (int[])Refl.getOr(object, "wI", null);
                sensor.maxObjects = Refl.getInt(object, "wG");
                sensor.reportEnter = Refl.getBool(object, "wD");
                sensor.reportLeave = Refl.getBool(object, "wE");
                SFVector3 sFVector3 = (SFVector3)Refl.getOr(object, "wH", null);
                if (n == 534) {
                    SFVector3 sFVector32 = (SFVector3)Refl.getOr(object, "ggh", null);
                    if (sFVector32 != null) {
                        sensor.x = sFVector32.x;
                        sensor.y = sFVector32.y;
                        sensor.z = sFVector32.z;
                    }
                    if (sFVector3 != null) {
                        sensor.x += sFVector3.x;
                        sensor.y += sFVector3.y;
                        sensor.z += sFVector3.z;
                    }
                } else {
                    n2 = this.attach(sensor, (SFGUID)Refl.getOr(object, "dzd", null), "sphere");
                }
                if (n2 != 0) break;
                this.register(sensor, stat);
                break;
            }
            case 531: 
            case 532: {
                boolean bl;
                sFGUID4 = this.sensorGuid(sFGUID3, sFGUID);
                Sensor sensor = new Sensor(sFGUID4, 2, n, sFGUID, sFGUID2);
                sensor.inner = Refl.getFloat(object, "InnerRadius");
                sensor.outer = Refl.getFloat(object, "OuterRadius");
                if (sensor.outer < sensor.inner) {
                    sensor.inner = sensor.outer;
                }
                sensor.maskInner = Refl.getInt(object, "hKE");
                sensor.maskOuter = Refl.getInt(object, "hKF");
                sensor.typeFilter = (int[])Refl.getOr(object, "wI", null);
                sensor.reportLeave = true;
                sensor.reportEnter = true;
                sensor.interval = AOI_INTERVAL;
                if (n == 532) {
                    SFVector3 sFVector3 = (SFVector3)Refl.getOr(object, "ggh", null);
                    if (sFVector3 != null) {
                        sensor.x = sFVector3.x;
                        sensor.y = sFVector3.y;
                        sensor.z = sFVector3.z;
                    }
                } else {
                    n2 = this.attach(sensor, (SFGUID)Refl.getOr(object, "dzd", null), "area of interest");
                }
                if (n2 != 0) break;
                this.register(sensor, stat);
                boolean bl2 = bl = sensor.attached == null && sensor.attachedGuid != null;
                if (!bl && !LOG_AOI) break;
                this.log("sensors: AOI registered " + sensor + (bl ? " DORMANT (object not indexed yet)" : " attached record " + sensor.attached));
                break;
            }
            case 527: {
                Sensor sensor;
                int n3 = Refl.getInt(object, "iTW");
                if ((n3 & 1) != 0) {
                    Sensor sensor2 = new Sensor(new SFGUID(sFGUID.getNodeID(), 0xFFFFFF1, ++this.guidCounter & 0xFFFFF), 3, 527, sFGUID, sFGUID2);
                    sensor2.interval = 1.0 / (double)SENSOR_HZ;
                    n2 = this.attach(sensor2, (SFGUID)Refl.getOr(object, "dzd", null), "physics movement");
                    if (n2 != 0) break;
                    sFGUID4 = sensor2.guid;
                    this.register(sensor2, stat);
                    break;
                }
                Sensor sensor3 = sensor = sFGUID3 == null ? null : this.sensors.get(sFGUID3.getGUID());
                if (sensor == null || sensor.requestType != 527) {
                    n2 = -5;
                    ++stat.failed;
                    break;
                }
                sFGUID4 = sensor.guid;
                ++stat.answered;
                if ((n3 & 2) == 0) break;
                this.sensors.remove(sensor.guid.getGUID());
                ++this.deletedSensors;
                break;
            }
            case 517: {
                Sensor sensor;
                int n4 = Refl.getInt(object, "kmQ");
                if ((n4 & 1) != 0) {
                    int n5 = Refl.getInt(object, "kmS");
                    if (n5 != 1) {
                        n2 = -1;
                        ++stat.failed;
                        if (this.loggedSensors >= LOG_SENSORS) break;
                        ++this.loggedSensors;
                        this.log("sensors: kef create with attachment type " + n5 + " from " + sFGUID + " not supported -> SF_ERROR");
                        break;
                    }
                    Sensor sensor4 = new Sensor(new SFGUID(sFGUID != null ? sFGUID.getNodeID() : 0, 0xFFFFFF1, ++this.guidCounter & 0xFFFFF), 3, 517, sFGUID, sFGUID2);
                    sensor4.posDelta = Refl.getFloat(object, "hBu");
                    sensor4.timeDelta = Refl.getFloat(object, "hBv");
                    sensor4.window = Refl.getInt(object, "aJg");
                    sensor4.reportFlags = Refl.getInt(object, "kmR");
                    sensor4.kmT = Refl.getInt(object, "kmT");
                    sensor4.kmU = Refl.getFloat(object, "kmU");
                    sensor4.interval = 1.0 / (double)SENSOR_HZ;
                    n2 = this.attach(sensor4, (SFGUID)Refl.getOr(object, "dzd", null), "positional report");
                    if (n2 == 0) {
                        sFGUID4 = sensor4.guid;
                        this.register(sensor4, stat);
                        break;
                    }
                    ++stat.failed;
                    break;
                }
                Sensor sensor5 = sensor = sFGUID3 == null ? null : this.sensors.get(sFGUID3.getGUID());
                if (sensor == null) {
                    n2 = -5;
                    ++this.notFound;
                    ++stat.failed;
                    if (this.loggedSensors >= LOG_SENSORS) break;
                    ++this.loggedSensors;
                    this.log("sensors: kef action " + n4 + " on unknown sensor " + sFGUID3 + " from " + sFGUID + " -> SF_NOT_FOUND");
                    break;
                }
                if (sensor.kind != 3) {
                    n2 = -1;
                    ++stat.failed;
                    break;
                }
                sFGUID4 = sensor.guid;
                ++stat.answered;
                if ((n4 & 2) != 0) {
                    this.sensors.remove(sensor.guid.getGUID());
                    ++this.deletedSensors;
                    if (this.loggedSensors >= LOG_SENSORS) break;
                    ++this.loggedSensors;
                    this.log("sensors: deleted " + sensor);
                    break;
                }
                if ((n4 & 0x20) != 0) {
                    sensor.kmT = Refl.getInt(object, "kmT");
                }
                if ((n4 & 0x40) != 0) {
                    sensor.posDelta = Refl.getFloat(object, "hBu");
                }
                if ((n4 & 0x80) != 0) {
                    sensor.timeDelta = Refl.getFloat(object, "hBv");
                }
                if ((n4 & 0x100) != 0) {
                    sensor.kmU = Refl.getFloat(object, "kmU");
                }
                if ((n4 & 8) != 0) {
                    ++sensor.counter;
                }
                if ((n4 & 4) != 0 && sensor.counter > 0) {
                    --sensor.counter;
                }
                if ((n4 & 0x10) != 0) {
                    sensor.counter = 0;
                }
                if ((n4 & 0x1E0) == 0) break;
                ++this.modified;
                break;
            }
            case 535: {
                Sensor sensor;
                Sensor sensor6 = sensor = sFGUID3 == null ? null : this.sensors.remove(sFGUID3.getGUID());
                if (sensor == null) {
                    n2 = -5;
                    ++this.notFound;
                    ++stat.failed;
                    if (this.loggedSensors >= LOG_SENSORS) break;
                    ++this.loggedSensors;
                    this.log("sensors: delete of unknown sensor " + sFGUID3 + " from " + sFGUID + " -> SF_NOT_FOUND");
                    break;
                }
                sFGUID4 = sensor.guid;
                ++this.deletedSensors;
                ++stat.answered;
                if (Refl.getBool(object, "aqi")) {
                    this.lostContents(sensor);
                }
                if (this.loggedSensors >= LOG_SENSORS) break;
                ++this.loggedSensors;
                this.log("sensors: deleted " + sensor + " (" + sensor.notifications + " notifications, " + sensor.inside.size() + " inside)");
                break;
            }
            case 540: {
                Sensor sensor;
                Sensor sensor7 = sensor = sFGUID3 == null ? null : this.sensors.get(sFGUID3.getGUID());
                if (sensor == null) {
                    n2 = -5;
                    ++this.notFound;
                    ++stat.failed;
                    break;
                }
                sFGUID4 = sensor.guid;
                float f = Refl.getFloat(object, "InnerRadius");
                float f2 = Refl.getFloat(object, "OuterRadius");
                if (f2 < f) {
                    f = f2;
                }
                if (sensor.kind == 2) {
                    sensor.inner = f;
                    sensor.outer = f2;
                    sensor.maskInner = Refl.getInt(object, "hKE");
                    sensor.maskOuter = Refl.getInt(object, "hKF");
                } else {
                    sensor.radius = f2;
                }
                ++this.modified;
                ++stat.answered;
                break;
            }
            case 541: {
                Sensor sensor = sFGUID3 == null ? null : this.sensors.get(sFGUID3.getGUID());
                SFVector3 sFVector3 = (SFVector3)Refl.getOr(object, "gmY", null);
                if (sensor == null) {
                    n2 = -5;
                    ++this.notFound;
                    ++stat.failed;
                    break;
                }
                if (sensor.attachedGuid != null) {
                    n2 = -5;
                    ++stat.failed;
                    break;
                }
                sFGUID4 = sensor.guid;
                if (sFVector3 != null) {
                    sensor.x = sFVector3.x;
                    sensor.y = sFVector3.y;
                    sensor.z = sFVector3.z;
                }
                ++this.modified;
                ++stat.answered;
                break;
            }
            default: {
                return this.s.requests.handle(object, stat);
            }
        }
        this.receipt(object, sFGUID, sFGUID2, sFGUID4, n2);
        return true;
    }

    private int attach(Sensor sensor, SFGUID sFGUID, String string) {
        Obj obj;
        sensor.attachedGuid = sFGUID;
        Obj obj2 = obj = sFGUID == null ? null : this.byEngine.get(sFGUID.getGUID());
        if (obj != null) {
            sensor.attached = obj;
            sensor.x = obj.x;
            sensor.y = obj.y;
            sensor.z = obj.z;
            return 0;
        }
        if (STRICT_ATTACH || sFGUID == null) {
            this.log("sensors: could not find the object to attach the " + string + " sensor to: " + sFGUID + " (requester " + sensor.ada + ") -> SF_NOT_FOUND");
            return -5;
        }
        if (this.loggedSensors < LOG_SENSORS) {
            this.log("sensors: " + string + " sensor attached to unknown engine object " + sFGUID + " (requester " + sensor.ada + "): created dormant");
        }
        return 0;
    }

    private void register(Sensor sensor, NativeServices.Stat stat) {
        sensor.next = this.now;
        Sensor sensor2 = this.sensors.put(sensor.guid.getGUID(), sensor);
        if (sensor2 != null) {
            this.log("sensors: sensor GUID " + sensor.guid + " re-used by " + sensor.ada + " (old sensor from " + sensor2.ada + " replaced)");
        }
        ++this.createdSensors;
        ++stat.answered;
        if (this.loggedSensors < LOG_SENSORS) {
            ++this.loggedSensors;
            this.log("sensors: created " + sensor + " (requester class " + SensorService.requesterClass(sensor.ada) + ")");
        }
        if (TEST_OBJECTS > 0 && this.firstSensorAt < 0.0) {
            this.firstSensorAt = this.now;
        }
    }

    private static String requesterClass(SFGUID sFGUID) {
        try {
            Object object = SensorService.lookup(sFGUID);
            return object == null ? "?" : object.getClass().getName();
        }
        catch (Throwable throwable) {
            return "?";
        }
    }

    static Object lookup(SFGUID sFGUID) throws Exception {
        if (sFGUID == null) {
            return null;
        }
        Object object = Class.forName("jej").getField("gcl").get(null);
        if (object == null) {
            return null;
        }
        Method method = object.getClass().getMethod("bx", SFGUID.class);
        Object object2 = method.invoke(object, sFGUID);
        if (object2 == null) {
            return null;
        }
        for (Class<?> clazz = object2.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            try {
                Method method2 = clazz.getDeclaredMethod("br", SFGUID.class);
                method2.setAccessible(true);
                return method2.invoke(object2, sFGUID);
            }
            catch (NoSuchMethodException noSuchMethodException) {
                continue;
            }
        }
        return null;
    }

    private SFGUID sensorGuid(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!(sFGUID == null || sFGUID.getGUID() == 0L || sFGUID.getGUID() == -1L || sFGUID.equals((Object)SFGUID.DUMMY_GUID) || sFGUID.getNodeID() == 100 && sFGUID.getObjectSpaceGUID() == 666 && sFGUID.getObjectGUID() == 666)) {
            return sFGUID;
        }
        int n = sFGUID2 != null ? sFGUID2.getNodeID() : 0;
        return new SFGUID(n, 0xFFFFFF1, ++this.guidCounter & 0xFFFFF);
    }

    private void receipt(Object object, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n) {
        boolean bl = Refl.getBool(object, "awP");
        boolean bl2 = Refl.getBool(object, "jse");
        if (!(bl || bl2 && n != 0)) {
            return;
        }
        Object object2 = Refl.newInstance("fwe");
        Refl.set(object2, "ada", sFGUID);
        Refl.set(object2, "pt", sFGUID2);
        Refl.set(object2, "ckF", sFGUID3);
        Refl.set(object2, "cW", n);
        ++this.receipts;
        this.outbox.add(object2);
    }

    public void tick(double d) {
        if (Ground.STATIC && d >= this.nextStaticPrefetch) {
            this.nextStaticPrefetch = d + STATIC_PREFETCH_SEC;
            this.prefetchAroundPlayers();
        }
        this.s.walk.tick(d);
        this.s.air.tick(d);
        if (!PirateDecks.decks.isEmpty()) {
            this.carryDecks();
        }
        if (this.s.areaSensors != null) {
            this.s.areaSensors.tick(d);
        }
        this.s.shooter.tick(d);
        this.evaluate(d);
        this.flush();
        this.flushFeed();
        if (this.testVerifyAt > 0.0 && d > this.testVerifyAt) {
            this.testVerifyAt = -1.0;
            this.testVerify();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void prefetchAroundPlayers() {
        float[] fArray;
        StaticWorld staticWorld = Ground.worldIfUp();
        if (staticWorld == null) {
            Ground.startAsync();
            return;
        }
        int n = 0;
        SensorService sensorService = this;
        synchronized (sensorService) {
            fArray = new float[this.sensors.size() * 3];
            for (Sensor sensor : this.sensors.values()) {
                if (sensor.kind != 2 || sensor.requestType != 531) continue;
                fArray[n++] = sensor.x;
                fArray[n++] = sensor.y;
                fArray[n++] = sensor.z;
            }
        }
        for (int i = 0; i < n; i += 3) {
            if (Float.isNaN(fArray[i] + fArray[i + 1] + fArray[i + 2])) continue;
            try {
                staticWorld.prefetchReady(fArray[i], fArray[i + 1], fArray[i + 2], STATIC_PREFETCH_RADIUS);
                ++this.staticPrefetches;
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private void testVerify() {
        List<Sensor> list = this.sensorsSnapshot();
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (Sensor sensor : list) {
            if (sensor.kind != 1) continue;
            try {
                Map map2;
                Object object = SensorService.lookup(sensor.ada);
                if (object == null) continue;
                if (Refl.isA(object, "eal")) {
                    map2 = (Map)Refl.getOr(object, "fbK", null);
                    int n6 = map2 == null ? 0 : map2.size();
                    ++n;
                    if (n6 > 0) {
                        ++n2;
                        n3 += n6;
                    }
                    if (stringBuilder.length() >= 1500 || n6 <= 0 && sensor.notifications <= 0) continue;
                    stringBuilder.append("\n      spawnpoint ").append(sensor.ada).append(": sensor ").append(sensor.guid).append(" notifications=").append(sensor.notifications).append(" entered=").append(sensor.enteredTotal).append(" -> eal.fbK targets=").append(n6).append(" fbG=").append(Refl.getOr(object, "fbG", null)).append(" fbx=").append(Refl.getOr(object, "fbx", null));
                    continue;
                }
                if (!Refl.isA(object, "ahv")) continue;
                map2 = (Map)Refl.getOr(object, "ayi", null);
                ++n4;
                n5 += map2 == null ? 0 : map2.size();
            }
            catch (Throwable throwable) {
                NativeServices.log("sensors: testVerify " + sensor.ada + ": " + throwable);
            }
        }
        NativeServices.log("sensors: testVerify: " + n + " spawnpoint (eal) sphere sensors, " + n2 + " spawnpoints now hold " + n3 + " kfz targets in eal.fbK; " + n4 + " guard towers (ahv) hold " + n5 + " targets in ahv.ayi" + stringBuilder);
    }

    private synchronized void evaluate(double d) {
        this.now = d;
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        long l = System.nanoTime();
        for (Obj object : this.byEngine.values()) {
            if (!object.remoteReplica || l - object.remoteSeenNs <= 10000000000L) continue;
            arrayList.add(object.engine);
        }
        for (SFGUID sFGUID : arrayList) {
            this.objectRemoved(sFGUID);
        }
        if (TEST_OBJECTS > 0 && !this.testObjectsDropped && this.firstSensorAt >= 0.0 && d > this.firstSensorAt + 3.0) {
            this.pickTestSensor();
        }
        if (TEST_NUDGE > 0.0f && d - this.lastNudge >= 1.0) {
            this.lastNudge = d;
            this.testNudge();
        }
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.next > d) continue;
            sensor.next = d + sensor.interval;
            if (sensor.detached) {
                if (sensor.inside.isEmpty() && sensor.insideInner.isEmpty()) continue;
                this.reportAllLeft(sensor);
                continue;
            }
            if (sensor.attached == null && sensor.attachedGuid != null) {
                Obj obj = this.byEngine.get(sensor.attachedGuid.getGUID());
                if (obj == null) {
                    sensor.next = d + 1.0 / (double)SENSOR_HZ;
                    continue;
                }
                sensor.attached = obj;
                if (this.loggedSensors < LOG_SENSORS) {
                    ++this.loggedSensors;
                    this.log("sensors: dormant sensor woke up: " + sensor);
                }
            }
            if (sensor.kind == 3) {
                if (sensor.requestType == 527) {
                    this.evalMovement(sensor);
                    continue;
                }
                this.evalReport(sensor);
                continue;
            }
            if (!sensor.centre(this.c)) continue;
            if (sensor.kind == 1) {
                this.evalSphere(sensor);
                continue;
            }
            this.evalAoi(sensor);
        }
    }

    private void evalReport(Sensor sensor) {
        boolean bl;
        Obj obj = sensor.attached;
        if (obj == null) {
            return;
        }
        if (obj.removed) {
            sensor.detached = true;
            sensor.attached = null;
            return;
        }
        if (sensor.window > 0 && sensor.counter >= sensor.window) {
            return;
        }
        if (!sensor.initialReported) {
            bl = true;
        } else {
            float f = obj.x - sensor.rx;
            float f2 = obj.y - sensor.ry;
            float f3 = obj.z - sensor.rz;
            float f4 = f * f + f2 * f2 + f3 * f3;
            boolean bl2 = sensor.posDelta > 0.0f ? f4 > sensor.posDelta * sensor.posDelta : (bl = f4 > 0.0f);
            if (!(bl || (sensor.reportFlags & 2) == 0 || obj.qx == sensor.rqx && obj.qy == sensor.rqy && obj.qz == sensor.rqz && obj.qw == sensor.rqw)) {
                bl = true;
            }
            if (!bl && sensor.timeDelta > 0.0f && this.now - sensor.lastReport >= (double)sensor.timeDelta) {
                bl = true;
            }
        }
        if (!bl) {
            return;
        }
        sensor.initialReported = true;
        sensor.rx = obj.x;
        sensor.ry = obj.y;
        sensor.rz = obj.z;
        sensor.rqx = obj.qx;
        sensor.rqy = obj.qy;
        sensor.rqz = obj.qz;
        sensor.rqw = obj.qw;
        sensor.lastReport = this.now;
        ++sensor.counter;
        Object object = Refl.newInstance("dit");
        this.fillBase(object, sensor);
        Refl.set(object, "Position", new SFVector3(obj.x, obj.y, obj.z));
        Refl.set(object, "Rotation", Refl.newInstance("jei", new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE}, new Object[]{Float.valueOf(obj.qx), Float.valueOf(obj.qy), Float.valueOf(obj.qz), Float.valueOf(obj.qw)}));
        Refl.set(object, "Vs", sensor.counter);
        ++sensor.reports;
        ++this.reports;
        if (this.loggedDeltas < LOG_DELTAS) {
            ++this.loggedDeltas;
            this.log("sensors: dit to " + sensor.ada + " from report sensor " + sensor.guid + ": " + obj.engine + " at [" + obj.x + "," + obj.y + "," + obj.z + "] outstanding=" + sensor.counter);
        }
        this.outbox.add(object);
    }

    private void evalMovement(Sensor sensor) {
        boolean bl;
        Obj obj = sensor.attached;
        if (obj == null || obj.removed) {
            return;
        }
        boolean bl2 = bl = sensor.initialReported && obj.x == sensor.rx && obj.y == sensor.ry && obj.z == sensor.rz && obj.qx == sensor.rqx && obj.qy == sensor.rqy && obj.qz == sensor.rqz && obj.qw == sensor.rqw;
        if (!bl && sensor.initialReported && obj.patrol != null && obj.patrol.waiting(System.nanoTime())) {
            bl = obj.x == sensor.rx && obj.y == sensor.ry && obj.z == sensor.rz;
        }
        sensor.initialReported = true;
        sensor.rx = obj.x;
        sensor.ry = obj.y;
        sensor.rz = obj.z;
        sensor.rqx = obj.qx;
        sensor.rqy = obj.qy;
        sensor.rqz = obj.qz;
        sensor.rqw = obj.qw;
        Object object = Refl.newInstance("bcq");
        this.fillBase(object, sensor);
        Refl.set(object, "apG", Refl.newInstance("eog", new Class[]{SFVector3.class}, new Object[]{obj.pos()}));
        Refl.set(object, "Rotation", Refl.newInstance("jei", new Class[]{Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE}, new Object[]{Float.valueOf(obj.qx), Float.valueOf(obj.qy), Float.valueOf(obj.qz), Float.valueOf(obj.qw)}));
        sensor.counter = Math.max(sensor.counter + 1, (int)(this.now * 25.0));
        Refl.set(object, "vS", sensor.counter);
        Refl.set(object, "vT", bl);
        ++sensor.reports;
        ++this.reports;
        this.outbox.add(object);
    }

    private void testNudge() {
        int n = 0;
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.kind != 3 || sensor.attached == null || sensor.attached.removed) continue;
            Obj obj = sensor.attached;
            this.move(obj, obj.x + TEST_NUDGE, obj.y, obj.z, true);
            ++this.moved;
            ++n;
        }
        if (n > 0 && this.nudgesLogged++ < 5) {
            this.log("sensors: testNudge moved " + n + " report-sensed object(s) by " + TEST_NUDGE + " m");
        }
    }

    private boolean passes(Sensor sensor, Obj obj) {
        int[] nArray = sensor.typeFilter;
        if (nArray == null || nArray.length == 0) {
            return true;
        }
        for (int n : nArray) {
            if (n != obj.type && !SensorService.isDescendant(obj.type, n)) continue;
            return true;
        }
        return false;
    }

    private void evalSphere(Sensor sensor) {
        List<Obj> list = this.query(this.c[0], this.c[1], this.c[2], sensor.radius, sensor.attached, this.scratch);
        ArrayList<Obj> arrayList = null;
        ArrayList<Obj> arrayList2 = null;
        for (Obj obj : list) {
            if (!this.passes(sensor, obj) || sensor.inside.containsKey(obj.engine.getGUID())) continue;
            if (sensor.maxObjects > 0 && sensor.inside.size() >= sensor.maxObjects) break;
            sensor.inside.put(obj.engine.getGUID(), obj);
            if (arrayList == null) {
                arrayList = new ArrayList<Obj>();
            }
            arrayList.add(obj);
        }
        float f = sensor.radius + HYSTERESIS;
        float f2 = f * f;
        Iterator<Obj> iterator = sensor.inside.values().iterator();
        while (iterator.hasNext()) {
            Obj obj = iterator.next();
            float f3 = obj.x - this.c[0];
            float f4 = obj.y - this.c[1];
            float f5 = obj.z - this.c[2];
            if (!obj.removed && f3 * f3 + f4 * f4 + f5 * f5 <= f2) continue;
            iterator.remove();
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<Obj>();
            }
            arrayList2.add(obj);
        }
        if (arrayList == null && arrayList2 == null) {
            return;
        }
        if (!sensor.reportEnter) {
            arrayList = null;
        }
        if (!sensor.reportLeave) {
            arrayList2 = null;
        }
        if (arrayList == null && arrayList2 == null) {
            return;
        }
        this.sendKqf(sensor, arrayList, arrayList2);
    }

    private void sendKqf(Sensor sensor, List<Obj> list, List<Obj> list2) {
        Object object = Refl.newInstance("kqf");
        this.fillBase(object, sensor);
        int n = list == null ? 0 : list.size();
        SFGUID[] sFGUIDArray = new SFGUID[n];
        SFGUID[] sFGUIDArray2 = new SFGUID[n];
        int[] nArray = new int[n];
        SFVector3[] sFVector3Array = new SFVector3[n];
        for (int i = 0; i < n; ++i) {
            Obj obj = list.get(i);
            sFGUIDArray[i] = obj.engine;
            sFGUIDArray2[i] = SensorService.ownerOf(obj);
            nArray[i] = obj.type;
            sFVector3Array[i] = obj.pos();
        }
        Refl.set(object, "kGB", sFGUIDArray);
        Refl.set(object, "kGC", sFGUIDArray2);
        Refl.set(object, "egv", nArray);
        Refl.set(object, "kGD", sFVector3Array);
        Refl.set(object, "kGE", SensorService.owners(list2));
        this.notify(sensor, object, n, list2 == null ? 0 : list2.size(), "kqf");
    }

    private void evalAoi(Sensor sensor) {
        Object object;
        List<Obj> list = this.query(this.c[0], this.c[1], this.c[2], Math.max(sensor.outer, sensor.inner), sensor.attached, this.scratch);
        ArrayList<Obj> arrayList = null;
        List<Obj> list2 = null;
        ArrayList<Obj> arrayList2 = null;
        List<Obj> list3 = null;
        float f = sensor.inner * sensor.inner;
        for (Obj obj : list) {
            if (!this.passes(sensor, obj)) continue;
            float f2 = obj.x - this.c[0];
            float f3 = obj.y - this.c[1];
            float f4 = obj.z - this.c[2];
            float f5 = f2 * f2 + f3 * f3 + f4 * f4;
            if (!sensor.inside.containsKey(obj.engine.getGUID())) {
                sensor.inside.put(obj.engine.getGUID(), obj);
                if (arrayList == null) {
                    arrayList = new ArrayList<Obj>();
                }
                arrayList.add(obj);
            }
            if (!(f5 <= f) || sensor.insideInner.containsKey(obj.engine.getGUID())) continue;
            sensor.insideInner.put(obj.engine.getGUID(), obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<Obj>();
            }
            arrayList2.add(obj);
        }
        list2 = this.sweep(sensor.inside, sensor.outer + HYSTERESIS);
        list3 = this.sweep(sensor.insideInner, sensor.inner + HYSTERESIS);
        if (arrayList != null || list2 != null) {
            object = Refl.newInstance("fif");
            this.fillBase(object, sensor);
            int n = arrayList == null ? 0 : arrayList.size();
            SFGUID[] sFGUIDArray = new SFGUID[n];
            int[] nArray = new int[n];
            for (int i = 0; i < n; ++i) {
                sFGUIDArray[i] = SensorService.ownerOf((Obj)arrayList.get(i));
                nArray[i] = ((Obj)arrayList.get((int)i)).type;
            }
            Refl.set(object, "egu", sFGUIDArray);
            Refl.set(object, "egv", nArray);
            Refl.set(object, "egx", SensorService.owners(list2));
            this.notify(sensor, object, n, list2 == null ? 0 : list2.size(), "fif");
            if (this.aoiLogged < 300) {
                ++this.aoiLogged;
                this.log("sensors: AOI " + sensor.guid + " (req " + sensor.ada + ") at [" + this.c[0] + "," + this.c[1] + "," + this.c[2] + "] fif entered=" + n + " left=" + (list2 == null ? 0 : list2.size()) + (n > 0 ? " first owner " + SensorService.ownerOf((Obj)arrayList.get(0)) + " type " + ((Obj)arrayList.get((int)0)).type : ""));
            }
        }
        if (arrayList2 != null || list3 != null) {
            object = Refl.newInstance("joe");
            this.fillBase(object, sensor);
            Refl.set(object, "jMN", SensorService.owners(arrayList2));
            Refl.set(object, "jMO", SensorService.owners(list3));
            this.notify(sensor, object, arrayList2 == null ? 0 : arrayList2.size(), list3 == null ? 0 : list3.size(), "joe");
        }
    }

    private List<Obj> sweep(Map<Long, Obj> map2, float f) {
        ArrayList<Obj> arrayList = null;
        float f2 = f * f;
        Iterator<Obj> iterator = map2.values().iterator();
        while (iterator.hasNext()) {
            Obj obj = iterator.next();
            float f3 = obj.x - this.c[0];
            float f4 = obj.y - this.c[1];
            float f5 = obj.z - this.c[2];
            if (!obj.removed && f3 * f3 + f4 * f4 + f5 * f5 <= f2) continue;
            iterator.remove();
            if (arrayList == null) {
                arrayList = new ArrayList<Obj>();
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private void reportAllLeft(Sensor sensor) {
        ArrayList<Obj> arrayList = new ArrayList<Obj>(sensor.inside.values());
        sensor.inside.clear();
        ArrayList<Obj> arrayList2 = new ArrayList<Obj>(sensor.insideInner.values());
        sensor.insideInner.clear();
        if (sensor.kind == 1) {
            if (sensor.reportLeave) {
                this.sendKqf(sensor, null, arrayList);
            }
        } else {
            Object object = Refl.newInstance("fif");
            this.fillBase(object, sensor);
            Refl.set(object, "egu", new SFGUID[0]);
            Refl.set(object, "egv", new int[0]);
            Refl.set(object, "egx", SensorService.owners(arrayList));
            this.notify(sensor, object, 0, arrayList.size(), "fif");
            if (!arrayList2.isEmpty()) {
                Object object2 = Refl.newInstance("joe");
                this.fillBase(object2, sensor);
                Refl.set(object2, "jMN", new SFGUID[0]);
                Refl.set(object2, "jMO", SensorService.owners(arrayList2));
                this.notify(sensor, object2, 0, arrayList2.size(), "joe");
            }
        }
    }

    private void lostContents(Sensor sensor) {
        ArrayList<Obj> arrayList = new ArrayList<Obj>(sensor.inside.values());
        Object object = Refl.newInstance("cxy");
        this.fillBase(object, sensor);
        int n = arrayList.size();
        SFGUID[] sFGUIDArray = new SFGUID[n];
        int[] nArray = new int[n];
        SFVector3[] sFVector3Array = new SFVector3[n];
        for (int i = 0; i < n; ++i) {
            sFGUIDArray[i] = SensorService.ownerOf((Obj)arrayList.get(i));
            nArray[i] = ((Obj)arrayList.get((int)i)).type;
            sFVector3Array[i] = ((Obj)arrayList.get(i)).pos();
        }
        Refl.set(object, "egu", sFGUIDArray);
        Refl.set(object, "egv", nArray);
        Refl.set(object, "egw", sFVector3Array);
        Refl.set(object, "egx", SensorService.owners(arrayList));
        this.notify(sensor, object, 0, n, "cxy");
    }

    private void fillBase(Object object, Sensor sensor) {
        Refl.set(object, "ada", sensor.ada);
        Refl.set(object, "pt", sensor.createRequest);
        Refl.set(object, "ckF", sensor.guid);
        Refl.set(object, "cW", 0);
    }

    private void notify(Sensor sensor, Object object, int n, int n2, String string) {
        ++sensor.notifications;
        sensor.enteredTotal += n;
        sensor.leftTotal += n2;
        ++this.notifications;
        if (CombatTap.ON) {
            CombatTap.sensor(string, sensor.ada, sensor.guid, n, n2, Refl.getOr(object, "kGE", null));
        }
        if (this.loggedDeltas < LOG_DELTAS) {
            ++this.loggedDeltas;
            this.log("sensors: " + string + " to " + sensor.ada + " from sensor " + sensor.guid + ": entered=" + n + " left=" + n2 + (n > 0 && string.equals("kqf") ? " first=" + Refl.dump(object).replaceAll("^.*?\\{", "{") : ""));
        }
        this.outbox.add(object);
    }

    private static SFGUID ownerOf(Obj obj) {
        return obj.owner != null ? obj.owner : obj.engine;
    }

    private static SFGUID[] owners(List<Obj> list) {
        if (list == null) {
            return new SFGUID[0];
        }
        SFGUID[] sFGUIDArray = new SFGUID[list.size()];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            sFGUIDArray[i] = SensorService.ownerOf(list.get(i));
        }
        return sFGUIDArray;
    }

    private static synchronized void tree() {
        if (treeTried) {
            return;
        }
        treeTried = true;
        try {
            tree = Class.forName("hsj").getMethod("bvJ", new Class[0]).invoke(null, new Object[0]);
            if (tree != null) {
                isDescendant = tree.getClass().getMethod("isDescendant", Integer.TYPE, Integer.TYPE);
                typeName = tree.getClass().getMethod("getName", Integer.TYPE);
            }
        }
        catch (Throwable throwable) {
            tree = null;
        }
    }

    static boolean isDescendant(int n, int n2) {
        SensorService.tree();
        if (tree == null) {
            return false;
        }
        try {
            return (Boolean)isDescendant.invoke(tree, n, n2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static String typeName(int n) {
        SensorService.tree();
        if (tree == null) {
            return null;
        }
        try {
            return (String)typeName.invoke(tree, n);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public synchronized void observeMessage(Object object) {
        this.observeMessage(object, 0L);
    }

    synchronized void observeMessage(Object object, long l) {
        block19: {
            if (object == null) {
                return;
            }
            try {
                List<Obj> list;
                if ("jwu".equals(object.getClass().getName())) {
                    List<Obj> list2;
                    SFGUID sFGUID = ((SFMessageBase)object).alC();
                    List<Obj> list3 = list2 = sFGUID == null ? null : this.bySpace.get(SensorService.spaceKey(sFGUID));
                    if (list2 != null) {
                        for (Obj obj : list2) {
                            obj.remoteDriven = true;
                            this.pendingFeed.remove(obj);
                            obj.feedPending = false;
                        }
                    }
                    return;
                }
                if (!"exx".equals(object.getClass().getName())) {
                    return;
                }
                Object object2 = Refl.getOr(object, "aQa", null);
                SFGUID sFGUID = ((SFMessageBase)object).alC();
                if (object2 == null || sFGUID == null) {
                    return;
                }
                ++this.posMessages;
                SFGUID sFGUID2 = ((SFMessageBase)object).cC();
                List<Obj> list4 = this.bySpace.get(SensorService.spaceKey(sFGUID));
                if (list4 != null && sFGUID2 != null) {
                    for (Obj obj : list4) {
                        boolean bl = obj.remoteDriven = sFGUID2.getNodeID() >= 400 && sFGUID2.getNodeID() < 500;
                        if (obj.remoteDriven && NativeServices.OWN_NODE >= 300 && NativeServices.OWN_NODE < 400) {
                            obj.aiMovementStream = true;
                        }
                        if (!obj.remoteDriven) continue;
                        this.pendingFeed.remove(obj);
                        obj.feedPending = false;
                    }
                }
                float f = (float)Refl.getInt(object2, "vU") / 65536.0f;
                float f2 = (float)Refl.getInt(object2, "vV") / 65536.0f;
                float f3 = (float)Refl.getInt(object2, "vW") / 65536.0f;
                if ((CastMotion.RAYS && CastMotion.PLAYER_HISTORY || ArrowReplay.ENABLED) && list4 != null && sFGUID2 != null && Guid.isClientNode(sFGUID2.getNodeID()) && sFGUID2.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID() && sFGUID.getNodeID() == NativeServices.OWN_NODE && sFGUID.getObjectSpaceGUID() >= 50000 && sFGUID.getObjectSpaceGUID() < 1100000) {
                    int n = Refl.getInt(object2, "vS");
                    boolean bl = Refl.getBool(object2, "vT");
                    if (l == 0L) {
                        l = System.nanoTime();
                    }
                    if (n >= 0) {
                        for (Obj obj : list4) {
                            if (obj.remoteReplica || obj.aiMovementStream) continue;
                            if (obj.playerRayPoses == null) {
                                obj.playerRayPoses = new CastMotion.PlayerPoses();
                            }
                            obj.playerRayPoses.add(n, l, f, f2, f3, bl);
                        }
                    }
                }
                if (this.objectsMovedInSpace(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), f, f2, f3) == 0) {
                    ++this.posMessagesUnknown;
                }
                if ((list = this.bySpace.get(SensorService.spaceKey(sFGUID))) != null) {
                    for (Obj obj : list) {
                        this.rotate(obj, Refl.getFloat(object2, "vX"), Refl.getFloat(object2, "vY"), Refl.getFloat(object2, "vZ"), Refl.getFloat(object2, "wa"), true);
                    }
                }
            }
            catch (Throwable throwable) {
                if (this.posMessagesUnknown++ >= 3L) break block19;
                this.log("sensors: observeMessage threw " + throwable);
            }
        }
    }

    public synchronized void observeSent(Object object) {
        block13: {
            if (object == null || !"htd".equals(object.getClass().getName())) {
                return;
            }
            try {
                int n = Refl.getInt(object, "gdp");
                SFGUID sFGUID = (SFGUID)Refl.getOr(object, "izc", null);
                if (sFGUID == null) {
                    return;
                }
                Object object2 = Refl.getOr(object, "aCu", null);
                ArrayList<Long> arrayList = new ArrayList<Long>();
                if (object2 instanceof SFGUID[]) {
                    for (SFGUID sFGUID2 : (SFGUID[])object2) {
                        if (sFGUID2 == null) continue;
                        arrayList.add(sFGUID2.getGUID());
                    }
                }
                long l = sFGUID.getGUID();
                switch (n) {
                    case 0: {
                        this.groupMembers.put(l, arrayList);
                        ++this.mcGroupsCreated;
                        break;
                    }
                    case 1: {
                        this.groupMembers.remove(l);
                        ++this.mcGroupsDeleted;
                        break;
                    }
                    case 2: {
                        List<Long> list = this.groupMembers.get(l);
                        if (list == null) {
                            list = new ArrayList<Long>();
                            this.groupMembers.put(l, list);
                        }
                        list.addAll(arrayList);
                        break;
                    }
                    case 3: {
                        List<Long> list = this.groupMembers.get(l);
                        if (list == null) break;
                        list.removeAll(arrayList);
                        break;
                    }
                }
            }
            catch (Throwable throwable) {
                if (this.mcUpdatesUnknown++ >= 3L) break block13;
                this.log("sensors: observeSent(htd) threw " + throwable);
            }
        }
    }

    public synchronized void observeMCPosUpdate(long l, int n, float f, float f2, float f3) {
        int n2;
        int n3;
        int n4;
        int n5;
        Obj obj;
        ++this.mcUpdates;
        SFGUID sFGUID = new SFGUID(l);
        if (sFGUID.getNodeID() == 65529) {
            List<Long> list = this.groupMembers.get(l);
            if (list == null || list.isEmpty()) {
                ++this.mcUpdatesGroupUnknown;
                return;
            }
            sFGUID = new SFGUID(list.get(0).longValue());
        }
        if ((obj = this.byOwner.get(new SFGUID(n5 = NativeServices.OWN_NODE, n4 = sFGUID.getObjectSpaceGUID(), n3 = sFGUID.getObjectGUID()).getGUID())) == null && n4 >= 15000 && n4 <= 49999) {
            n2 = n4 - 15000;
            n2 = n2 % 100 + 15000;
            obj = this.byOwner.get(new SFGUID(n5, n2 + (n5 >= 300 && n5 <= 399 ? (n5 - 300) * 100 : 0), n3).getGUID());
        }
        if (obj != null) {
            if (obj.aiMovementStream) {
                ++this.streamOutputRefused;
                return;
            }
            if (obj.x != f || obj.y != f2 || obj.z != f3) {
                this.move(obj, f, f2, f3, false);
            }
            ++this.mcUpdatesApplied;
            ++this.moved;
            if (this.mcLogged < LOG_MCPOS) {
                ++this.mcLogged;
                this.log("sensors: mcpos -> " + sFGUID + " moves " + obj);
            }
            return;
        }
        n2 = 0;
        List<Obj> list = this.bySpace.get((long)n5 << 32 | (long)n4 & 0xFFFFFFFFL);
        if (list != null) {
            for (Obj obj2 : list) {
                if (obj2.aiMovementStream) {
                    ++this.streamOutputRefused;
                    continue;
                }
                this.move(obj2, f, f2, f3, false);
                ++n2;
            }
        }
        if (n2 > 0) {
            ++this.mcUpdatesBySpace;
            if (this.mcLogged < LOG_MCPOS) {
                ++this.mcLogged;
                this.log("sensors: mcpos -> " + sFGUID + " moves " + n2 + " object(s) of space (" + n5 + "," + n4 + ") to [" + f + "," + f2 + "," + f3 + "]");
            }
        } else {
            ++this.mcUpdatesUnknown;
            if (this.mcLogged < LOG_MCPOS) {
                ++this.mcLogged;
                this.log("sensors: mcpos -> " + sFGUID + " type " + n + ": no indexed object for (" + n5 + "," + n4 + "," + n3 + ")");
            }
        }
    }

    public synchronized int groupCount() {
        return this.groupMembers.size();
    }

    public synchronized float[] typedPositions() {
        float[] fArray = new float[this.byEngine.size() * 4];
        int n = 0;
        for (Obj obj : this.byEngine.values()) {
            if (obj.removed) continue;
            fArray[n++] = obj.type;
            fArray[n++] = obj.x;
            fArray[n++] = obj.y;
            fArray[n++] = obj.z;
        }
        return n == fArray.length ? fArray : Arrays.copyOf(fArray, n);
    }

    public synchronized String dump(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        for (Obj object : this.byEngine.values()) {
            if (object.removed || object.owner == null || object.owner.getObjectSpaceGUID() < 1000000 || n2++ >= n) continue;
            stringBuilder.append("\n   monster-ish ").append(object);
        }
        stringBuilder.append("\n   monster-ish objects indexed: ").append(n2);
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.kind != 2 || sensor.requestType != 531) continue;
            stringBuilder.append("\n   player AOI ").append(sensor.guid).append(" at [").append(sensor.x).append(",").append(sensor.y).append(",").append(sensor.z).append("] inside=").append(sensor.inside.size()).append(" attached=").append(sensor.attached);
        }
        return stringBuilder.toString();
    }

    public synchronized String report() {
        String string;
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        for (Obj object : this.byEngine.values()) {
            if (!object.remoteReplica) continue;
            ++n5;
        }
        for (Sensor sensor : this.sensors.values()) {
            if (sensor.kind == 1) {
                ++n;
            } else if (sensor.kind == 2) {
                ++n2;
            } else if (sensor.requestType == 527) {
                ++n4;
            } else {
                ++n3;
            }
            if (sensor.detached || sensor.attachedGuid != null && sensor.attached == null) {
                ++n6;
            }
            n7 += sensor.inside.size();
        }
        long l = System.nanoTime();
        if (this.schedReportNs < 0L) {
            string = "tick: " + SENSOR_HZ + " Hz target";
        } else {
            long l2 = this.schedTicks - this.schedReportTicks;
            double d = (double)(l - this.schedReportNs) / 1.0E9;
            string = String.format("tick: %.1f Hz measured (target %d, %d ticks in %.0f s, work %.1f ms/tick, mean lateness %.1f ms, late %d, resyncs %d)", d > 0.0 ? (double)l2 / d : 0.0, SENSOR_HZ, l2, d, this.schedTicks > 0L ? (double)this.schedTickNs / 1000000.0 / (double)this.schedTicks : 0.0, this.schedTicks > 0L ? (double)this.schedLateNs / 1000000.0 / (double)this.schedTicks : 0.0, this.sched == null ? 0L : this.sched.late, this.sched == null ? 0L : this.sched.resyncs);
        }
        this.schedReportTicks = this.schedTicks;
        this.schedReportNs = l;
        return "sensors: objects indexed=" + this.byEngine.size() + " (created=" + this.created + " moved=" + this.moved + " removed=" + this.removed + " typeChanges=" + this.typeChanges + " unknownMoves=" + this.movesUnknown + " unknownRemoves=" + this.removesUnknown + " posMsgs=" + this.posMessages + "/" + this.posMessagesUnknown + " mcPos=" + this.mcUpdates + " applied=" + this.mcUpdatesApplied + " bySpace=" + this.mcUpdatesBySpace + " unknown=" + this.mcUpdatesUnknown + " groups=" + this.groupMembers.size() + "/" + this.mcGroupsCreated + " groupUnknown=" + this.mcUpdatesGroupUnknown + ") | sensors live=" + this.sensors.size() + " (sphere=" + n + " aoi=" + n2 + " positional=" + n3 + " physics=" + n4 + " replicas=" + n5 + " dormant=" + n6 + ", " + n7 + " objects inside) created=" + this.createdSensors + " deleted=" + this.deletedSensors + " modified=" + this.modified + " notFound=" + this.notFound + " | notifications=" + this.notifications + " receipts=" + this.receipts + " other-512-types-to-generic-receipt=" + this.deferredToGeneric + " | reports(dit)=" + this.reports + " | feed: objects=" + this.feedFrames + " frames=" + this.feedSent + " rateSkips=" + this.feedSkippedRate + " remoteIn applied=" + this.remoteMovesApplied + " unknown=" + this.remoteMovesUnknown + " refused(AI-owned)=" + this.remoteMovesRefused + " streamAuthority ignoredFeed=" + this.streamFeedRefused + " ignoredOutput=" + this.streamOutputRefused + "\n   " + string;
    }

    synchronized Sensor sensor(SFGUID sFGUID) {
        return sFGUID == null ? null : this.sensors.get(sFGUID.getGUID());
    }

    synchronized int sensorCount() {
        return this.sensors.size();
    }

    synchronized List<Sensor> sensorsSnapshot() {
        return new ArrayList<Sensor>(this.sensors.values());
    }

    static {
        LOG_MCPOS = Integer.getInteger("dfhost.services.logMcPos", 12);
    }

    static final class Sensor {
        final SFGUID guid;
        final int kind;
        final int requestType;
        final SFGUID ada;
        final SFGUID createRequest;
        float x;
        float y;
        float z;
        Obj attached;
        SFGUID attachedGuid;
        boolean detached;
        float radius;
        float inner;
        float outer;
        int maskInner;
        int maskOuter;
        int[] typeFilter;
        int maxObjects;
        boolean reportEnter;
        boolean reportLeave;
        double interval;
        double next;
        final Map<Long, Obj> inside = new LinkedHashMap<Long, Obj>();
        final Map<Long, Obj> insideInner = new LinkedHashMap<Long, Obj>();
        int notifications;
        int enteredTotal;
        int leftTotal;
        boolean initialReported;
        float posDelta;
        float timeDelta;
        int window;
        int counter;
        int reportFlags;
        int kmT;
        float kmU;
        float rx;
        float ry;
        float rz;
        float rqx;
        float rqy;
        float rqz;
        float rqw = 1.0f;
        double lastReport = -1.0;
        int reports;

        Sensor(SFGUID sFGUID, int n, int n2, SFGUID sFGUID2, SFGUID sFGUID3) {
            this.guid = sFGUID;
            this.kind = n;
            this.requestType = n2;
            this.ada = sFGUID2;
            this.createRequest = sFGUID3;
        }

        boolean centre(float[] fArray) {
            if (this.attached != null) {
                if (this.attached.removed) {
                    return false;
                }
                this.x = this.attached.x;
                this.y = this.attached.y;
                this.z = this.attached.z;
            } else if (this.attachedGuid != null) {
                return false;
            }
            fArray[0] = this.x;
            fArray[1] = this.y;
            fArray[2] = this.z;
            return true;
        }

        public String toString() {
            if (this.kind == 3) {
                return "report{" + this.guid + " ada=" + this.ada + " attached=" + this.attachedGuid + (this.attached == null ? " DORMANT" : "") + " posDelta=" + this.posDelta + " timeDelta=" + this.timeDelta + " window=" + this.window + " outstanding=" + this.counter + " flags=" + this.reportFlags + " reports=" + this.reports + "}";
            }
            return (this.kind == 1 ? "sphere" : "aoi") + "{" + this.guid + " req=" + this.requestType + " ada=" + this.ada + (this.attachedGuid != null ? " attached=" + this.attachedGuid : " at=[" + this.x + "," + this.y + "," + this.z + "]") + (this.kind == 1 ? " r=" + this.radius : " inner=" + this.inner + " outer=" + this.outer) + " every=" + this.interval + "s" + (this.typeFilter != null && this.typeFilter.length > 0 ? " types=" + Arrays.toString(this.typeFilter) : "") + "}";
        }
    }

    static final class Obj {
        final SFGUID engine;
        SFGUID owner;
        SFGUID requester;
        boolean remoteReplica;
        boolean remoteDriven;
        boolean aiMovementStream;
        long remoteSeenNs;
        String model;
        int type;
        float x;
        float y;
        float z;
        long positionNs;
        long motionStartNs;
        long motionEndNs;
        float motionX;
        float motionY;
        float motionZ;
        CastMotion.PoseHistory rayPoses;
        CastMotion.PlayerPoses playerRayPoses;
        float qx;
        float qy;
        float qz;
        float qw = 1.0f;
        long cell;
        boolean removed;
        boolean feedPending;
        long feedNs;
        float fx;
        float fy;
        float fz;
        float fqx;
        float fqy;
        float fqz;
        float fqw = 1.0f;
        long[] spaceKeys = new long[0];
        Object walkShape;
        long walkShapeNs;
        ObstacleSteering.State steering;
        GroundMobStability.State groundOrder;
        GroundMobStability.Patrol patrol;

        Obj(SFGUID sFGUID) {
            this.engine = sFGUID;
        }

        SFVector3 pos() {
            return new SFVector3(this.x, this.y, this.z);
        }

        public String toString() {
            return "obj{engine=" + this.engine + " owner=" + this.owner + " type=" + this.type + " pos=[" + this.x + "," + this.y + "," + this.z + "]}";
        }
    }

    static final class FixedRate {
        final long periodNs;
        long next;
        long resyncs;
        long late;

        FixedRate(int n) {
            this.periodNs = 1000000000L / (long)Math.max(1, n);
            this.next = System.nanoTime() + this.periodNs;
        }

        long awaitNext() throws InterruptedException {
            long l = System.nanoTime();
            long l2 = this.next - l;
            if (l2 > 0L) {
                Thread.sleep(l2 / 1000000L, (int)(l2 % 1000000L));
                l = System.nanoTime();
            } else if (-l2 > 2L * this.periodNs) {
                ++this.resyncs;
                this.next = l;
            }
            long l3 = Math.max(0L, l - this.next);
            if (l3 > this.periodNs / 2L) {
                ++this.late;
            }
            this.next += this.periodNs;
            return l3;
        }
    }
}

