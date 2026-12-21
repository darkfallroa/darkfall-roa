// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.services.FallProbe;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfFallRescue {
    static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.fallRescue", "true"));
    static final long SAMPLE_MS = (long)DfFallRescue.dbl("sampleMs", 500.0);
    static final long SAFE_EVERY_MS = (long)DfFallRescue.dbl("safeEveryMs", 1000.0);
    static final int SAFE_KEEP = (int)DfFallRescue.dbl("safeKeep", 6.0);
    static final float GROUNDED = (float)DfFallRescue.dbl("grounded", 1.5);
    static final float MARGIN = (float)DfFallRescue.dbl("margin", 3.0);
    static final float DEPTH = (float)DfFallRescue.dbl("depth", 400.0);
    static final double CONFIRM = DfFallRescue.dbl("confirmSeconds", 1.5);
    static final float DESCENT = (float)DfFallRescue.dbl("descent", 4.0);
    static final double STUCK = DfFallRescue.dbl("stuckSeconds", 0.0);
    static final float WORLD_FLOOR = (float)DfFallRescue.dbl("worldFloor", -2700.0);
    static final double GRACE = DfFallRescue.dbl("graceSeconds", 8.0);
    static final float JUMP = (float)DfFallRescue.dbl("jump", 60.0);
    static final float MAX_SAFE_DIST = (float)DfFallRescue.dbl("maxSafeDistance", 300.0);
    static final float RAISE = (float)DfFallRescue.dbl("raise", 0.5);
    static final double COOLDOWN = DfFallRescue.dbl("cooldownSeconds", 10.0);
    static final int MAX_RESCUES = (int)DfFallRescue.dbl("maxRescues", 3.0);
    static final double WINDOW = DfFallRescue.dbl("windowSeconds", 300.0);
    static final double LOOP = DfFallRescue.dbl("loopSeconds", 60.0);
    static final boolean MOUNTED = "true".equalsIgnoreCase(System.getProperty("dfhost.fallRescue.mounted", "false"));
    static final int GLOBAL_PER_MIN = (int)DfFallRescue.dbl("globalPerMinute", 30.0);
    static final boolean UNSTUCK = !"false".equalsIgnoreCase(System.getProperty("dfhost.fallRescue.unstuck", "true"));
    static final double UNSTUCK_COOLDOWN = DfFallRescue.dbl("unstuck.cooldownSeconds", 120.0);
    static final double UNSTUCK_COMBAT = DfFallRescue.dbl("unstuck.combatSeconds", 20.0);
    static final boolean VERBOSE = "true".equalsIgnoreCase(System.getProperty("dfhost.fallRescue.verbose", "false"));
    static final boolean GM_BYPASS = DfFallRescue.gmBypass();
    static final int GM_LEVEL = (int)DfFallRescue.dbl("gmLevel", 15.0);
    static long staffSkipped;
    public static final int CODE_UNSTUCK = -1380122640;
    static long nextSample;
    static long nextScan;
    static final List players;
    static boolean announced;
    static int dropped;
    static final List pendingUnstuck;
    static final List deferred;
    static int loginFixes;
    static int tickErrors;
    static final Map loginFixLogged;
    static final Object LOCK;
    static List inbox;
    static final List outbox;
    static Thread worker;
    static final Map tracks;
    static final List globalRescues;
    static int samples;
    static int undetermined;
    static int teleportsSeen;
    static int sampleErrors;
    static int reportedSamples;
    static long sampleNs;
    static long maxBatchNs;
    static long batches;
    static long nextReport;
    static int rescued;
    static int refused;
    static int unstucks;

    static boolean gmBypass() {
        String string = System.getProperty("dfhost.gmMovementBypass");
        if (string != null && string.trim().length() > 0) {
            return "true".equalsIgnoreCase(string.trim());
        }
        return "1".equals(System.getProperty("dfhost.df64private"));
    }

    static double dbl(String string, double d) {
        try {
            return Double.parseDouble(System.getProperty("dfhost.fallRescue." + string, String.valueOf(d)));
        }
        catch (NumberFormatException numberFormatException) {
            return d;
        }
    }

    private DfFallRescue() {
    }

    public static boolean isRequestCode(int n) {
        return n == -1380122640 || UNSTUCK && n == arc.aQI;
    }

    public static String forward(Object object) {
        Object var3_3;
        if (!(object instanceof cmt)) {
            return "fallrescue: not a chat line: " + object;
        }
        cmt cmt2 = (cmt)object;
        Map map2 = DfRecall.chatClients();
        Object v0 = var3_3 = map2 == null || cmt2.cC() == null ? null : map2.get(bvd.i((SFGUID)bvd.cXO, (int)cmt2.cC().getNodeID()));
        if (!(var3_3 instanceof ffj) || ((ffj)var3_3).mu == null) {
            return "fallrescue: no chat client record for " + cmt2.cC();
        }
        String string = DfOwnership.denyChat(cmt2, var3_3, "fallrescue");
        if (string != null) {
            return string;
        }
        kof kof2 = jej.gcl.br(bvd.cWb);
        exv exv2 = ((esw)kof2).getMessageDelegator();
        cgs cgs2 = (cgs)exv2.a(4617, cmt2.cC(), ((ffj)var3_3).mu);
        cgs2.SkillType = -1380122640;
        exv2.w((SFMessageBase)cgs2);
        return "fallrescue: chat '" + cmt2.dNk.trim() + "' from " + cmt2.cC() + " -> 4617 unstuck to " + ((ffj)var3_3).mu;
    }

    public static String handle(Object object) {
        Object object2;
        if (object instanceof cmt) {
            return DfFallRescue.forward(object);
        }
        if (!(object instanceof cgs)) {
            return "fallrescue: unexpected " + object;
        }
        String string = DfOwnership.deny(object, "fallrescue");
        if (string != null) {
            return string;
        }
        cgs cgs2 = (cgs)object;
        kof kof2 = object2 = jej.gcl == null ? null : jej.gcl.br(cgs2.alC());
        if (object2 instanceof jis) {
            object2 = ((jis)((Object)object2)).bQR();
        }
        if (!(object2 instanceof beo)) {
            return "fallrescue: unstuck target " + cgs2.alC() + " is not a player";
        }
        beo beo2 = (beo)((Object)object2);
        String string2 = cgs2.SkillType == arc.aQI ? "/stuck" : "!unstuck";
        jis jis2 = beo2.Kw();
        if (jis2 == null) {
            return "fallrescue: unstuck from a player without PSO";
        }
        if (!UNSTUCK) {
            DfFallRescue.say(jis2, "Unstuck is switched off on this server.", "refused off");
            return "fallrescue: unstuck off";
        }
        Snap snap = DfFallRescue.snap(beo2);
        if (snap == null) {
            DfFallRescue.say(jis2, "Cannot unstick you: your character is not in the world.", "refused no-body");
            return "fallrescue: unstuck refused (no body)";
        }
        if (!snap.alive) {
            ++refused;
            DfFallRescue.say(jis2, "Cannot unstick you: you are dead or down.", "refused dead");
            return "fallrescue: unstuck refused " + snap.m + " dead";
        }
        snap.unstuck = true;
        snap.via = string2;
        pendingUnstuck.add(snap);
        return "fallrescue: unstuck request of " + snap.m + " via " + string2 + " queued";
    }

    public static void tick() {
        block3: {
            if (!ENABLED) {
                return;
            }
            try {
                DfFallRescue.tick0();
            }
            catch (Throwable throwable) {
                if (++tickErrors > 10) break block3;
                DfFallRescue.log("[FallRescue] round failed: " + throwable + (tickErrors == 10 ? " (no more of these)" : ""));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void tick0() {
        Object object;
        int n;
        long l = System.currentTimeMillis();
        if (!announced) {
            announced = true;
            DfFallRescue.log("[FallRescue] on: sample " + SAMPLE_MS + " ms, margin " + MARGIN + " m, depth " + DEPTH + " m, confirm " + CONFIRM + " s with descent >= " + DESCENT + " m, stuck " + (STUCK > 0.0 ? STUCK + " s" : "off") + ", world floor " + WORLD_FLOOR + ", grace " + GRACE + " s, jump " + JUMP + " m, cooldown " + COOLDOWN + " s, bindstone after " + MAX_RESCUES + " in " + WINDOW + " s, unstuck " + (UNSTUCK ? "on (cooldown " + UNSTUCK_COOLDOWN + " s)" : "off"));
            DfFallRescue.startWorker();
        }
        Object[] objectArray = null;
        Object object2 = LOCK;
        synchronized (object2) {
            if (!outbox.isEmpty()) {
                objectArray = outbox.toArray();
                outbox.clear();
            }
        }
        if (objectArray != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                deferred.add(objectArray[i]);
            }
        }
        if (!deferred.isEmpty()) {
            Object[] objectArray2 = deferred.toArray();
            deferred.clear();
            for (n = 0; n < objectArray2.length; ++n) {
                boolean bl;
                object = (Action)objectArray2[n];
                boolean bl2 = bl = ((Action)object).queued == 0L;
                if (bl) {
                    ((Action)object).queued = l;
                }
                try {
                    if (DfFallRescue.carryOut((Action)object, bl)) continue;
                    if (l - ((Action)object).queued < 60000L) {
                        deferred.add(object);
                        continue;
                    }
                    DfFallRescue.log("[FallRescue] " + ((Action)object).m + " still not in the world after 60 s - move dropped (" + ((Action)object).reason + ")");
                    continue;
                }
                catch (Throwable throwable) {
                    DfFallRescue.log("[FallRescue] move of " + ((Action)object).m + " failed: " + throwable + " - skipped");
                }
            }
        }
        if (l < nextSample && pendingUnstuck.isEmpty()) {
            return;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>(pendingUnstuck);
        if (l >= nextSample) {
            nextSample = l + SAMPLE_MS;
            DfFallRescue.scanPlayers(l);
            for (n = 0; n < players.size(); ++n) {
                object = DfFallRescue.snap((beo)((Object)players.get(n)));
                if (object == null) continue;
                arrayList.add(object);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Object object3 = LOCK;
        synchronized (object3) {
            if (inbox != null) {
                ++dropped;
                return;
            }
            inbox = arrayList;
            LOCK.notifyAll();
        }
        pendingUnstuck.clear();
    }

    static void scanPlayers(long l) {
        players.clear();
        if (jej.gcl == null) {
            return;
        }
        try {
            Field field = SFObjectSpaceManager.class.getDeclaredField("aFw");
            field.setAccessible(true);
            Object[] objectArray = ((List)field.get(jej.gcl)).toArray();
            for (int i = 0; i < objectArray.length; ++i) {
                kof kof2;
                block6: {
                    SFGUID sFGUID;
                    if (!(objectArray[i] instanceof guv) || (sFGUID = ((guv)objectArray[i]).getGUID()) == null || !((kof2 = ((guv)objectArray[i]).br(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 50))) instanceof jis)) continue;
                    try {
                        DfFallRescue.loginCheck((guv)objectArray[i], sFGUID, (jis)kof2, l);
                    }
                    catch (Throwable throwable) {
                        if (++tickErrors > 10) break block6;
                        DfFallRescue.log("[FallRescue] login check of " + sFGUID.getObjectSpaceGUID() + " failed: " + throwable);
                    }
                }
                beo beo2 = ((jis)kof2).bQR();
                if (beo2 == null) continue;
                players.add(beo2);
            }
        }
        catch (Throwable throwable) {
            DfFallRescue.log("[FallRescue] player scan failed: " + throwable);
        }
    }

    static Snap snap(beo beo2) {
        try {
            jis jis2 = beo2.Kw();
            if (jis2 == null || beo2.bu() == null || beo2.iH() == null || beo2.iH().LI() == null) {
                return null;
            }
            SFVector3 sFVector3 = beo2.bu().getPosition();
            if (sFVector3 == null || Float.isNaN(sFVector3.x + sFVector3.y + sFVector3.z)) {
                return null;
            }
            keb keb2 = beo2.iH().LI();
            Snap snap = new Snap();
            snap.m = jis2.getGUID().getObjectSpaceGUID();
            snap.player = beo2;
            snap.x = sFVector3.x;
            snap.y = sFVector3.y;
            snap.z = sFVector3.z;
            snap.alive = keb2.isAlive();
            snap.water = keb2.aYH() == 7 || keb2.bYc() || keb2.bXH() == 4;
            snap.mounted = keb2.bXY();
            snap.flying = keb2.bXH();
            if (GM_BYPASS) {
                try {
                    SFPlayerAccessLevelType sFPlayerAccessLevelType = jis2.bRw();
                    snap.staff = sFPlayerAccessLevelType != null && sFPlayerAccessLevelType.ordinal() >= GM_LEVEL;
                }
                catch (Throwable throwable) {
                    snap.staff = false;
                }
            }
            snap.health = DfFallRescue.health(beo2);
            return snap;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static boolean carryOut(Action action, boolean bl) {
        Object object;
        SFVector3 sFVector3;
        beo beo2 = action.player;
        jis jis2 = beo2.Kw();
        if (jis2 == null) {
            return true;
        }
        if (action.dest == null && !action.bindstone) {
            if (action.sayText != null || action.sayMachine != null) {
                DfFallRescue.say(jis2, action.sayText, action.sayMachine);
            }
            if (action.unstuck) {
                ++refused;
            }
            return true;
        }
        if (beo2.getMessageDelegator() == null || beo2.iH() == null) {
            if (bl) {
                DfFallRescue.log("[FallRescue] " + action.m + " is not in the world yet (loading) - move held, retried for 60 s");
            }
            return false;
        }
        keb keb2 = beo2.iH().LI();
        if (keb2 == null || !keb2.isAlive()) {
            DfFallRescue.log("[FallRescue] " + action.m + " is no longer alive - not moved (" + action.reason + ")");
            return true;
        }
        SFVector3 sFVector32 = action.dest;
        if (action.bindstone && (sFVector3 = DfFallRescue.bindstone(jis2, object = new String[1])) != null) {
            sFVector32 = sFVector3;
            action.kind = object[0];
        }
        if (sFVector32 == null) {
            ++refused;
            DfFallRescue.log("[FallRescue] " + action.m + " NO TARGET at " + DfFallRescue.fmt(action.fx, action.fy, action.fz) + " (" + action.reason + ") - not moved");
            if (action.unstuck) {
                DfFallRescue.say(jis2, "Could not find a safe place to move you to.", "refused no-target");
            }
            return true;
        }
        object = beo2.yg();
        if (object == null) {
            return false;
        }
        sFVector3 = (bts)beo2.getMessageDelegator().a(11052, beo2.getGUID(), object.getGUID());
        if (sFVector3 == null) {
            return false;
        }
        sFVector3.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
        sFVector3.Position = sFVector32;
        if (action.unstuck) {
            ++unstucks;
            DfFallRescue.say(jis2, "You were moved to a safe place nearby.", "unstuck " + action.kind);
        } else {
            ++rescued;
            DfFallRescue.say(jis2, "You fell through the world and were moved back to safety.", "rescued " + action.kind);
        }
        DfFallRescue.log("[FallRescue] " + (action.unstuck ? "UNSTUCK " : "RESCUE ") + action.m + " from " + DfFallRescue.fmt(action.fx, action.fy, action.fz) + " to " + DfFallRescue.fmt(sFVector32.x, sFVector32.y, sFVector32.z) + " target=" + action.kind + " reason=" + action.reason + " rescued=" + rescued + " unstuck=" + unstucks);
        object.receiveMessage((SFMessageBase)sFVector3);
        return true;
    }

    static boolean badSpawn(SFVector3 sFVector3) {
        return sFVector3 == null || Float.isNaN(sFVector3.x + sFVector3.y + sFVector3.z) || sFVector3.y < WORLD_FLOOR || sFVector3.y > 5000.0f;
    }

    static void loginCheck(guv guv2, SFGUID sFGUID, jis jis2, long l) {
        beo beo2;
        Object object;
        kpe kpe2 = jis2.bRd();
        if (kpe2 == null || !kpe2.aGO() || !DfFallRescue.badSpawn(kpe2.aGM())) {
            return;
        }
        SFVector3 sFVector3 = kpe2.aGM();
        SFVector3 sFVector32 = kpe2.aGL();
        String string = "bindstone spot";
        if (DfFallRescue.badSpawn(sFVector32) || sFVector32.x == 0.0f && sFVector32.y == 0.0f && sFVector32.z == 0.0f) {
            object = new String[1];
            try {
                sFVector32 = DfRecall.destination(jis2, 2, (String[])object);
                string = "capital spawn " + object[0];
            }
            catch (Throwable throwable) {
                sFVector32 = null;
            }
        }
        if (DfFallRescue.badSpawn(sFVector32) || sFVector32.x == 0.0f && sFVector32.y == 0.0f && sFVector32.z == 0.0f) {
            object = (Long)loginFixLogged.get(new Integer(sFGUID.getObjectSpaceGUID()));
            if (object == null || l - object.longValue() > 60000L) {
                loginFixLogged.put(new Integer(sFGUID.getObjectSpaceGUID()), new Long(l));
                DfFallRescue.log("[FallRescue] LOGIN-FIX " + sFGUID.getObjectSpaceGUID() + " saved at " + DfFallRescue.fmt(sFVector3.x, sFVector3.y, sFVector3.z) + " below the world, but no valid bindstone spot (" + sFVector32 + ") - not fixed");
            }
            return;
        }
        object = new SFVector3(sFVector32);
        kpe2.aS(object);
        String string2 = "spawn record";
        kof kof2 = guv2.br(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 51));
        if (kof2 instanceof arw) {
            ((arw)kof2).L(new SFVector3(object));
            string2 = string2 + ", session";
        }
        if ((beo2 = jis2.bQR()) != null && beo2.bu() instanceof biw) {
            ((biw)beo2.bu()).setPosition(new SFVector3(object));
            string2 = string2 + ", player object";
        }
        if (kof2 instanceof hnd && beo2 != null && beo2.getMessageDelegator() == null) {
            try {
                Field field = hnd.class.getDeclaredField("iqk");
                field.setAccessible(true);
                if (field.getBoolean(kof2)) {
                    Method method = hnd.class.getDeclaredMethod("c", SFVector3.class, Boolean.TYPE);
                    method.setAccessible(true);
                    method.invoke(kof2, new SFVector3(object), Boolean.TRUE);
                    string2 = string2 + ", world entry 11035 sent again";
                }
            }
            catch (Throwable throwable) {
                string2 = string2 + ", resend failed: " + throwable;
            }
        }
        DfFallRescue.log("[FallRescue] LOGIN-FIX " + sFGUID.getObjectSpaceGUID() + " saved at " + DfFallRescue.fmt(sFVector3.x, sFVector3.y, sFVector3.z) + " (below the world) -> " + string + " " + DfFallRescue.fmt(object.x, object.y, object.z) + " (" + string2 + ") loginFixes=" + ++loginFixes);
    }

    static SFVector3 bindstone(jis jis2, String[] stringArray) {
        SFVector3 sFVector3;
        kpe kpe2 = jis2 == null ? null : jis2.bRd();
        SFVector3 sFVector32 = sFVector3 = kpe2 == null ? null : kpe2.aGL();
        if (sFVector3 == null || sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f) {
            try {
                SFVector3 sFVector33;
                String[] stringArray2 = new String[1];
                SFVector3 sFVector34 = sFVector33 = jis2 == null ? null : DfRecall.destination(jis2, 2, stringArray2);
                if (sFVector33 != null) {
                    stringArray[0] = "capital";
                    return new SFVector3(sFVector33);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return null;
        }
        stringArray[0] = "bindstone";
        return new SFVector3(sFVector3);
    }

    static synchronized void startWorker() {
        if (worker != null) {
            return;
        }
        worker = new Thread(new Runnable(){

            @Override
            public void run() {
                DfFallRescue.workerLoop();
            }
        }, "dfhost-fall-rescue");
        worker.setDaemon(true);
        worker.setPriority(4);
        worker.start();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void workerLoop() {
        while (true) {
            Object object;
            List list;
            Object object2 = LOCK;
            synchronized (object2) {
                while (inbox == null) {
                    try {
                        LOCK.wait(1000L);
                    }
                    catch (InterruptedException interruptedException) {
                        return;
                    }
                }
                list = inbox;
            }
            long l = System.nanoTime();
            long l2 = System.currentTimeMillis();
            ArrayList<Action> arrayList = new ArrayList<Action>();
            for (int i = 0; i < list.size(); ++i) {
                Snap snap = (Snap)list.get(i);
                try {
                    Object object3 = object = snap.unstuck ? DfFallRescue.unstuck(snap, l2) : DfFallRescue.sample(snap, l2);
                    if (object == null) continue;
                    arrayList.add((Action)object);
                    continue;
                }
                catch (Throwable throwable) {
                    if (++sampleErrors > 5) continue;
                    DfFallRescue.log("[FallRescue] sample error for " + snap.m + ": " + throwable + (sampleErrors == 5 ? " (no more of these)" : ""));
                }
            }
            long l3 = System.nanoTime() - l;
            sampleNs += l3;
            if (l3 > maxBatchNs) {
                maxBatchNs = l3;
            }
            ++batches;
            object = tracks.values().iterator();
            while (object.hasNext()) {
                Track track = (Track)object.next();
                if (l2 - track.seen <= 600000L) continue;
                object.remove();
            }
            if (l2 >= nextReport) {
                if (samples != reportedSamples) {
                    DfFallRescue.log("[FallRescue] status " + DfFallRescue.report());
                }
                reportedSamples = samples;
                nextReport = l2 + 600000L;
            }
            object = LOCK;
            synchronized (object) {
                outbox.addAll(arrayList);
                inbox = null;
            }
        }
    }

    static Track track(Snap snap, long l) {
        Integer n = new Integer(snap.m);
        Track track = (Track)tracks.get(n);
        if (track == null) {
            track = new Track();
            track.m = snap.m;
            track.graceUntil = l + (long)(GRACE * 1000.0);
            tracks.put(n, track);
        }
        track.seen = l;
        return track;
    }

    static Action sample(Snap snap, long l) {
        boolean bl;
        boolean bl2;
        float f;
        float f2;
        Track track = DfFallRescue.track(snap, l);
        ++samples;
        if (!Float.isNaN(snap.health) && !Float.isNaN(track.health) && snap.health < track.health - 0.01f) {
            track.lastHurt = l;
        }
        track.health = snap.health;
        float f3 = snap.x;
        float f4 = snap.y;
        float f5 = snap.z;
        if (track.have) {
            float f6 = f3 - track.x;
            f2 = f4 - track.y;
            float f7 = f5 - track.z;
            f = (float)Math.sqrt(f6 * f6 + f7 * f7);
            if (f > JUMP || Math.abs(f2) > 3.0f * JUMP) {
                ++teleportsSeen;
                if (VERBOSE) {
                    DfFallRescue.log("[FallRescue] " + snap.m + " jumped " + DfFallRescue.fmt(track.x, track.y, track.z) + " -> " + DfFallRescue.fmt(f3, f4, f5) + ": history cleared, grace " + GRACE + " s");
                }
                track.safes.clear();
                track.underSince = 0L;
                track.graceUntil = l + (long)(GRACE * 1000.0);
            }
        }
        track.x = f3;
        track.y = f4;
        track.z = f5;
        track.have = true;
        if (!snap.alive) {
            track.underSince = 0L;
            track.graceUntil = Math.max(track.graceUntil, l + (long)(GRACE * 1000.0));
            return null;
        }
        if (snap.water || snap.mounted && !MOUNTED) {
            track.underSince = 0L;
            return null;
        }
        if (snap.staff) {
            track.underSince = 0L;
            track.graceUntil = Math.max(track.graceUntil, l + (long)(GRACE * 1000.0));
            ++staffSkipped;
            return null;
        }
        int[] nArray = new int[2];
        f2 = FallProbe.support(f3, f4, f5, 1.0f, DEPTH, nArray);
        boolean bl3 = bl2 = nArray[1] != 0;
        if (!Float.isNaN(f2) && f4 - f2 <= GROUNDED) {
            track.underSince = 0L;
            if (l - track.lastSafe >= SAFE_EVERY_MS) {
                DfFallRescue.addSafe(track, f3, f2, f5, l);
            }
            return null;
        }
        if (l < track.graceUntil) {
            return null;
        }
        if (!Float.isNaN(f2)) {
            track.underSince = 0L;
            return null;
        }
        if (bl2) {
            ++undetermined;
            return null;
        }
        f = FallProbe.terrainTop(f3, f5);
        String string = null;
        if (f4 < WORLD_FLOOR) {
            string = "below the world floor " + WORLD_FLOOR;
        } else if (!Float.isNaN(f) && f4 < f - MARGIN) {
            string = String.format(Locale.ROOT, "%.1f m under the terrain (%.1f), nothing below", Float.valueOf(f - f4), Float.valueOf(f));
        }
        if (string == null) {
            track.underSince = 0L;
            return null;
        }
        if (track.underSince == 0L) {
            track.underSince = l;
            track.underY = f4;
            DfFallRescue.log("[FallRescue] " + snap.m + " under the world at " + DfFallRescue.fmt(f3, f4, f5) + ": " + string + " (watching; flying mode " + snap.flying + ")");
            return null;
        }
        double d = (double)(l - track.underSince) / 1000.0;
        float f8 = track.underY - f4;
        boolean bl4 = d >= CONFIRM && f8 >= DESCENT;
        boolean bl5 = d >= CONFIRM && f4 < WORLD_FLOOR;
        boolean bl6 = bl = STUCK > 0.0 && d >= STUCK;
        if (!(bl4 || bl5 || bl)) {
            return null;
        }
        if (l - track.lastRescue < (long)(COOLDOWN * 1000.0)) {
            return null;
        }
        DfFallRescue.prune(globalRescues, l - 60000L);
        if (globalRescues.size() >= GLOBAL_PER_MIN) {
            if (VERBOSE) {
                DfFallRescue.log("[FallRescue] global limit " + GLOBAL_PER_MIN + "/min reached - " + snap.m + " waits");
            }
            return null;
        }
        String string2 = (bl4 ? "falling" : (bl5 ? "world-floor" : "stuck-under")) + String.format(Locale.ROOT, " %.1f s, dropped %.1f m; ", d, Float.valueOf(f8)) + string;
        return DfFallRescue.decide(track, snap, string2, l, false);
    }

    static Action decide(Track track, Snap snap, String string, long l, boolean bl) {
        SFVector3 sFVector3;
        Action action = new Action();
        action.player = snap.player;
        action.m = snap.m;
        action.unstuck = bl;
        action.fx = snap.x;
        action.fy = snap.y;
        action.fz = snap.z;
        DfFallRescue.prune(track.rescues, l - (long)(WINDOW * 1000.0));
        boolean bl2 = !bl && track.rescues.size() >= MAX_RESCUES;
        String[] stringArray = new String[1];
        SFVector3 sFVector32 = sFVector3 = bl2 ? null : DfFallRescue.target(track, l, bl, stringArray);
        if (sFVector3 == null && (bl2 || stringArray[0] == null)) {
            action.bindstone = true;
            stringArray[0] = "bindstone";
        }
        action.dest = sFVector3;
        action.kind = stringArray[0];
        action.reason = string + (bl2 ? " (loop: " + track.rescues.size() + " rescues in " + (int)WINDOW + " s)" : "");
        if (!bl) {
            track.lastRescue = l;
            if (sFVector3 != null) {
                track.lrx = sFVector3.x;
                track.lry = sFVector3.y;
                track.lrz = sFVector3.z;
            }
            track.rescues.add(new Long(l));
            globalRescues.add(new Long(l));
        } else {
            track.lastUnstuck = l;
        }
        track.underSince = 0L;
        track.graceUntil = l + (long)(GRACE * 1000.0);
        track.safes.clear();
        if (sFVector3 != null) {
            DfFallRescue.addSafe(track, sFVector3.x, sFVector3.y - RAISE, sFVector3.z, l);
        }
        track.have = false;
        return action;
    }

    static void addSafe(Track track, float f, float f2, float f3, long l) {
        Safe safe = track.safes.isEmpty() ? null : (Safe)track.safes.get(track.safes.size() - 1);
        track.lastSafe = l;
        if (safe != null && Math.abs(safe.x - f) + Math.abs(safe.z - f3) < 1.0f && Math.abs(safe.y - f2) < 1.0f) {
            safe.t = l;
            return;
        }
        Safe safe2 = new Safe();
        safe2.x = f;
        safe2.y = f2;
        safe2.z = f3;
        safe2.t = l;
        track.safes.add(safe2);
        while (track.safes.size() > SAFE_KEEP) {
            track.safes.remove(0);
        }
    }

    static SFVector3 target(Track track, long l, boolean bl, String[] stringArray) {
        float f;
        int[] nArray = new int[2];
        for (int i = track.safes.size() - 1; i >= 0; --i) {
            Safe safe = (Safe)track.safes.get(i);
            float f2 = safe.x - track.x;
            f = safe.z - track.z;
            float f3 = (float)Math.sqrt(f2 * f2 + f * f);
            if (f3 > MAX_SAFE_DIST || bl && f3 + Math.abs(safe.y - track.y) < 2.0f || l - track.lastRescue < (long)(LOOP * 1000.0) && Math.abs(safe.x - track.lrx) + Math.abs(safe.z - track.lrz) < 3.0f && Math.abs(safe.y + RAISE - track.lry) < 3.0f) continue;
            float f4 = FallProbe.support(safe.x, safe.y + 1.0f, safe.z, 1.0f, 4.0f, nArray);
            if (Float.isNaN(f4)) {
                if (nArray[1] == 0) continue;
                f4 = safe.y;
            }
            stringArray[0] = "safe-" + (int)((l - safe.t) / 1000L) + "s";
            return new SFVector3(safe.x, f4 + RAISE, safe.z);
        }
        float f5 = FallProbe.terrainTop(track.x, track.z);
        float f6 = bl ? track.y : (!track.safes.isEmpty() ? ((Safe)track.safes.get((int)(track.safes.size() - 1))).y : (Float.isNaN(f5) ? track.y : f5));
        float[] fArray = FallProbe.nearestNav(track.x, f6, track.z, 50.0f);
        if (fArray != null && bl && Math.abs(fArray[0] - track.x) + Math.abs(fArray[2] - track.z) + Math.abs(fArray[1] - track.y) < 2.0f) {
            fArray = null;
        }
        if (fArray != null) {
            stringArray[0] = "navmesh";
            return new SFVector3(fArray[0], fArray[1] + RAISE, fArray[2]);
        }
        if (bl) {
            if (!Float.isNaN(f5) && track.y < f5 - 1.0f) {
                stringArray[0] = "terrain-top";
                return new SFVector3(track.x, f5 + RAISE, track.z);
            }
            float[] fArray2 = DfFallRescue.ring(track.x, track.y, track.z, nArray);
            if (fArray2 != null) {
                stringArray[0] = "nearby";
                return new SFVector3(fArray2[0], fArray2[1] + RAISE, fArray2[2]);
            }
            return null;
        }
        if (!Float.isNaN(f5)) {
            f = FallProbe.support(track.x, f5 + 2.0f, track.z, 0.0f, 6.0f, nArray);
            stringArray[0] = "terrain-top";
            return new SFVector3(track.x, (Float.isNaN(f) ? f5 : f) + RAISE, track.z);
        }
        return null;
    }

    static float[] ring(float f, float f2, float f3, int[] nArray) {
        for (int i = 3; i <= 12; i += 3) {
            for (int j = 0; j < 8; ++j) {
                float f4;
                double d = (double)j * Math.PI / 4.0;
                float f5 = f + (float)((double)i * Math.cos(d));
                float f6 = FallProbe.support(f5, f2 + 3.0f, f4 = f3 + (float)((double)i * Math.sin(d)), 0.0f, 6.0f, nArray);
                if (Float.isNaN(f6)) continue;
                return new float[]{f5, f6, f4};
            }
        }
        return null;
    }

    static Action unstuck(Snap snap, long l) {
        Track track = DfFallRescue.track(snap, l);
        if (!Float.isNaN(snap.health) && !Float.isNaN(track.health) && snap.health < track.health - 0.01f) {
            track.lastHurt = l;
        }
        track.health = snap.health;
        track.x = snap.x;
        track.y = snap.y;
        track.z = snap.z;
        long l2 = track.lastUnstuck + (long)(UNSTUCK_COOLDOWN * 1000.0) - l;
        if (track.lastUnstuck > 0L && l2 > 0L) {
            return DfFallRescue.refusal(snap, "cooldown " + (l2 + 999L) / 1000L, "it is ready again in " + (l2 + 999L) / 1000L + " s");
        }
        if (track.lastHurt > 0L && l - track.lastHurt < (long)(UNSTUCK_COMBAT * 1000.0)) {
            return DfFallRescue.refusal(snap, "combat", "you were hurt in the last " + (int)UNSTUCK_COMBAT + " s");
        }
        return DfFallRescue.decide(track, snap, "requested (" + snap.via + ")", l, true);
    }

    static Action refusal(Snap snap, String string, String string2) {
        DfFallRescue.log("[FallRescue] unstuck refused for " + snap.m + ": " + string);
        Action action = new Action();
        action.player = snap.player;
        action.m = snap.m;
        action.unstuck = true;
        action.sayText = "Cannot unstick you: " + string2 + ".";
        action.sayMachine = "refused " + string;
        return action;
    }

    static float health(beo beo2) {
        try {
            return beo2.aup().q(352);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    static void prune(List list, long l) {
        while (!list.isEmpty() && (Long)list.get(0) < l) {
            list.remove(0);
        }
    }

    static String fmt(float f, float f2, float f3) {
        return String.format(Locale.ROOT, "(%.1f, %.1f, %.1f)", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    static void log(String string) {
        try {
            HostBridge.hostLog(string);
        }
        catch (Throwable throwable) {
            dkh.c((int)3, (String)"DfFallRescue", (String)string);
        }
    }

    static void say(jis jis2, String string, String string2) {
        try {
            if (string != null) {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(string)});
            }
            if (string2 != null) {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[fallrescue] " + string2)});
            }
        }
        catch (Throwable throwable) {
            dkh.c((int)5, (String)"DfFallRescue", (String)("say: " + throwable));
        }
    }

    public static String report() {
        return "fallrescue: players=" + players.size() + " samples=" + samples + " rescued=" + rescued + " loginFixes=" + loginFixes + " held=" + deferred.size() + " unstuck=" + unstucks + " refused=" + refused + " undetermined=" + undetermined + " jumps=" + teleportsSeen + " dropped-rounds=" + dropped + (GM_BYPASS ? " staffBypass=true/" + staffSkipped : "") + String.format(Locale.ROOT, " worker: %.1f us/sample, slowest round %.1f ms (%d rounds)", samples == 0 ? 0.0 : (double)sampleNs / 1000.0 / (double)samples, (double)maxBatchNs / 1000000.0, batches);
    }

    static {
        nextSample = 0L;
        nextScan = 0L;
        players = new ArrayList();
        announced = false;
        dropped = 0;
        pendingUnstuck = new ArrayList();
        deferred = new ArrayList();
        loginFixes = 0;
        tickErrors = 0;
        loginFixLogged = new HashMap();
        LOCK = new Object();
        inbox = null;
        outbox = new ArrayList();
        tracks = new HashMap();
        globalRescues = new ArrayList();
        samples = 0;
        undetermined = 0;
        teleportsSeen = 0;
        sampleErrors = 0;
        reportedSamples = 0;
        sampleNs = 0L;
        maxBatchNs = 0L;
        batches = 0L;
        nextReport = 0L;
        rescued = 0;
        refused = 0;
        unstucks = 0;
    }

    static final class Track {
        int m;
        float x;
        float y;
        float z;
        boolean have;
        long graceUntil;
        long lastSafe;
        final List safes = new ArrayList();
        long underSince;
        float underY;
        long lastRescue;
        float lrx;
        float lry;
        float lrz;
        final List rescues = new ArrayList();
        float health = Float.NaN;
        long lastHurt;
        long lastUnstuck;
        long seen;

        Track() {
        }
    }

    static final class Safe {
        float x;
        float y;
        float z;
        long t;

        Safe() {
        }
    }

    static final class Action {
        beo player;
        int m;
        boolean unstuck;
        boolean bindstone;
        float fx;
        float fy;
        float fz;
        SFVector3 dest;
        String kind;
        String reason;
        String sayText;
        String sayMachine;
        long queued;

        Action() {
        }
    }

    static final class Snap {
        int m;
        beo player;
        float x;
        float y;
        float z;
        float health;
        boolean alive;
        boolean water;
        boolean mounted;
        boolean unstuck;
        boolean staff;
        int flying;
        String via;

        Snap() {
        }
    }
}

