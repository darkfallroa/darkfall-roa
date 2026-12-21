import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import spenefett.util.SFVector3;


public final class DfUbelenfau {
    private static boolean sent, ladderReady, fortressReady, failed;
    private static double nextCheck;
    private static au definition;
    private static boolean unclaimedTimerAdjusted;
    private static final Set<String> configuredTargets = new HashSet<String>();
    private static final String NAME = "Ubelenfau Land Tower";
    private static final String LADDER = "r_Ubelenfau Tower Ladders";
    private DfUbelenfau() { }

    private static Object field(Object object, Class<?> type, String name) throws Exception {
        Field f = type.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(object);
    }

    static void health300(gcu target) {
        String guid = String.valueOf(target.getGUID());
        if (configuredTargets.contains(guid)) return;
        efr value = target.aup().jt(352);
        if (!(value instanceof cbw)) throw new IllegalStateException("Tower health is not limited float");
        cbw health = (cbw) value;
        efr max = health.abj();
        if (max == null) throw new IllegalStateException("Tower maximum health missing");
        if (max instanceof cbw) {
            efr maximumLimit = ((cbw) max).abj();
            if (maximumLimit != null) maximumLimit.cL(300f);
        }
        max.cL(300f);
        health.cL(300f);
        if (health.abn() != 300f || health.OX() != 300f) throw new IllegalStateException("Tower health cap did not apply");
        configuredTargets.add(guid);
        dfhost.HostBridge.hostLog("ubelenfau: target " + guid + " health=300 maxHealth=300 (once per spawned target, not healed each tick)");
    }

    public static void tick() {
        DfSeaStructures.tick();
        if (failed || !Boolean.getBoolean("dfhost.ubelenfau")) return;
        if (jej.gcl == null) return;
        Object object = jej.gcl.br(bvd.cWP);
        if (!(object instanceof eup)) return;
        eup manager = (eup) object;
        double now = manager.getMessageDelegator().yx().TotalTime;
        if (now < 20 || now < nextCheck) return;
        nextCheck = now + 1;
        try {
            if (definition == null) definition = new iwu().oO("ubelenfau_land_tower.xml");
            if (definition == null || !NAME.equals(definition.X()) || definition.T() == null) {
                throw new IllegalStateException("Missing or invalid fortress definition");
            }
            gyu base = definition.T();
            int type = hsj.bvJ().getType(LADDER);
            if (type <= 0) throw new IllegalStateException("Ladder resource missing");
            Map objects = (Map) field(manager, eup.class, "fBO");
            for (Object entry : objects.values()) {
                if (!(entry instanceof frf)) continue;
                frf prop = (frf) entry;
                if (prop.br() != type || prop.bu() == null) continue;
                SFVector3 p = prop.bu().getPosition();
                SFVector3 expected = base.Hl();
                if (Math.abs(p.x-expected.x) > 0.01f || Math.abs(p.y-expected.y) > 0.01f || Math.abs(p.z-expected.z) > 0.01f) continue;
                sent = true;
                if (!ladderReady && prop.bu().isReadyToRun()) {
                    ladderReady = true;
                    dfhost.HostBridge.hostLog("ubelenfau: access ladders READY guid=" + prop.getGUID() + " at " + p);
                }
            }
            if (!sent) {
                lkj request = (lkj) manager.getMessageDelegator().a(25345, manager.getGUID(), bvd.cWP);
                request.S(type);
                request.setPosition(new SFVector3(base.Hl()));
                request.setRotation(new jei(base.Hm()));
                request.ep(false);
                request.j(17017);
                manager.getMessageDelegator().w(request);
                sent = true;
                dfhost.HostBridge.hostLog("ubelenfau: queued access ladders at authored O17 fortress anchor " + base.Hl());
            }
            Object fortressManager = jej.gcl.br(bvd.cWN);
            if (fortressManager instanceof jqg) {
                Map systems = (Map) field(fortressManager, jqg.class, "izX");
                for (Object entry : systems.values()) {
                    if (!(entry instanceof jnz)) continue;
                    jnz system = (jnz) entry;
                    if (!NAME.equals(system.bAw())) continue;
                    frf physicalBase = (frf) field(system, jnz.class, "aip");
                    Object gunManager = field(system, jnz.class, "jMr");
                    Set guns = (Set) field(gunManager, kcu.class, "kjw");
                    int expected = ((Integer) field(gunManager, kcu.class, "geU")).intValue();
                    Object mainManager = field(system, jnz.class, "jMs");
                    if (!unclaimedTimerAdjusted && Boolean.getBoolean("dfhost.ubelenfau.openUnclaimed") && system.aRN() == null && ((ada) mainManager).tC() > 60) {
                        ((ada) mainManager).x(1);
                        unclaimedTimerAdjusted = true;
                        dfhost.HostBridge.hostLog("ubelenfau: unclaimed development tower reopened after restart; owned-fortress cooldowns unchanged");
                    }
                    gcu target = (gcu) field(mainManager, ada.class, "aiq");
                    if (target != null && target.bu() != null && target.bu().isReadyToRun()) health300(target);
                    if (!fortressReady && physicalBase != null && physicalBase.bu().isReadyToRun() && target != null && target.bu().isReadyToRun() && expected > 0 && guns.size() == expected) {
                        fortressReady = true;
                        dfhost.HostBridge.hostLog("ubelenfau: fortress READY guid=" + system.getGUID() + " at " + system.bSS() + "; target=" + target.getGUID() + "; cannons=" + guns.size() + "; ordinary Black Powder skill retained");
                    }
                }
            }
            if (now > 180 && !(ladderReady && fortressReady)) {
                failed = true;
                dfhost.HostBridge.hostLog("ubelenfau: readiness TIMEOUT ladders=" + ladderReady + " fortress=" + fortressReady + "; inspect startup logs");
            }
        } catch (Throwable error) {
            failed = true;
            dfhost.HostBridge.hostLog("ubelenfau: helper stopped: " + error);
            error.printStackTrace();
        }
    }
}
