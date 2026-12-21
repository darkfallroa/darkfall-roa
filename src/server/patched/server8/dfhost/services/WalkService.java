package dfhost.services;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;












final class WalkService {
    private final NativeServices services;
    private static final class Controller {
        SFGUID guid, engine;



        SFVector3 direction = new SFVector3(0f, 0f, -1f);
        float speed;
        boolean active;
        long lastPushNs;
        float ramp;
        float tUp = 0.3f, tDown = 0.3f;
        final float[] fall = new float[1];
        long moves, refused;
        final java.util.Map<String, Integer> why = new java.util.TreeMap<String, Integer>();
    }
    private final Map<Long, Controller> controllers = new HashMap<Long, Controller>();
    private final Map<Long, Controller> attached = new HashMap<Long, Controller>();
    private double lastTick = -1;
    long steps, pushes;
    private final Map<String, Long> refusals = new java.util.TreeMap<String, Long>();
    static final long MOVING_WINDOW_NS = Long.getLong("dfhost.walk.movingWindowMs", 120L).longValue() * 1000000L;
    private static final float STRAFE_SPEED_SCALE = 0.85f;
    WalkService(NativeServices services) { this.services = services; }

    synchronized boolean brakeForward(SFGUID owner) {
        for(Controller c:attached.values()) {
            if(c.engine==null || c.engine.getNodeID()!=owner.getNodeID()
                || c.engine.getObjectSpaceGUID()!=owner.getObjectSpaceGUID()
                || c.direction.z>=0f || c.direction.x!=0f || !c.active)continue;
            if(c.ramp==0f && c.lastPushNs==0L)return false;


            c.ramp=0f;
            c.lastPushNs=0L;
            return true;
        }
        return false;
    }

    boolean handle(Object request, NativeServices.Stat stat) {
        Object response;
        synchronized (this) { response = apply(request, stat); }
        if (response != null) services.sendResponse(response);
        return true;
    }

    private Object apply(Object req, NativeServices.Stat stat) {
        SFGUID target = (SFGUID)Refl.getOr(req, "bT", null);
        int result = NativeServices.SF_OK;
        if (Refl.getInt(req, "jsf") == 3333) {
            int flags = Refl.getInt(req, "kQO");
            Controller c = target == null ? null : controllers.get(target.getGUID());
            if ((flags & 1) != 0 && target != null) {
                c = new Controller(); c.guid = target; c.active = Refl.getBool(req, "V");
                controllers.put(target.getGUID(), c);
            }
            if (c == null) result = NativeServices.SF_NOT_FOUND;
            else if ((flags & 2) != 0) {
                controllers.remove(target.getGUID());
                if (c.engine != null) attached.remove(c.engine.getGUID());
            } else {
                if ((flags & 4) != 0) c.active = Refl.getBool(req, "Active");
                if ((flags & 8) != 0) {
                    SFVector3 d = (SFVector3)Refl.getOr(req, "kQP", null);
                    if (d != null) c.direction = new SFVector3(d);
                    c.lastPushNs = System.nanoTime();
                    pushes++;
                }
                if ((flags & 2048) != 0) { float v = Refl.getFloat(req, "elR"); if (v > 0) c.tUp = v; }
                if ((flags & 4096) != 0) { float v = Refl.getFloat(req, "elS"); if (v > 0) c.tDown = v; }
            }
        } else {
            int flags = Refl.getInt(req, "iQR");
            Controller c = target == null ? null : attached.get(target.getGUID());
            if ((flags & 8) != 0) {
                SFGUID id = (SFGUID)Refl.getOr(req, "iQX", null);
                c = id == null ? null : controllers.get(id.getGUID());
                if (c == null || services.sensors.objectByEngine(target) == null) result = NativeServices.SF_NOT_FOUND;
                else {
                    if (c.engine != null) attached.remove(c.engine.getGUID());
                    c.engine = target; attached.put(target.getGUID(), c);
                }
            }
            if ((flags & 2) != 0) {
                if (c == null) result = NativeServices.SF_NOT_FOUND;
                else c.speed = Math.max(0.1f, Math.min(25f, Refl.getFloat(req, "iQS")));
            }
        }
        if (!Refl.getBool(req, "awP") && !(Refl.getBool(req, "jse") && result != 0)) { stat.ignored++; return null; }
        Object response = Refl.newInstance("cdg");
        Refl.set(response, "ada", Refl.getOr(req, "ada", null));
        Refl.set(response, "pt", Refl.getOr(req, "GUID", null));
        Refl.set(response, "ckF", target); Refl.set(response, "cW", result);
        stat.answered++; if (result != 0) stat.failed++;
        return response;
    }

    synchronized void tick(double now) {
        long t0 = System.nanoTime();
        try { tick0(now); } finally { if (!attached.isEmpty()) services.sensors.walkBodies.tickTime(System.nanoTime() - t0); }
    }

    private void tick0(double now) {
        double dt = lastTick < 0 ? 0 : Math.max(0, Math.min(0.1, now - lastTick));
        lastTick = now;
        boolean gridBuilt = false;
        long nowNs = System.nanoTime(), nowMs = System.currentTimeMillis();
        for (Iterator<Controller> it = attached.values().iterator(); it.hasNext();) {
            Controller c = it.next();
            SensorService.Obj object = services.sensors.objectByEngine(c.engine);
            if (object == null) { it.remove(); c.engine = null; continue; }
            if (!c.active || dt <= 0) continue;
            MobMovement profile = MobMovement.forType(object.type);


            boolean moving = (nowNs - c.lastPushNs) < MOVING_WINDOW_NS
                    && (c.direction.x != 0f || c.direction.z != 0f);
            float rampTime = moving ? c.tUp : c.tDown;
            if (profile != null) rampTime = profile.rampTime(rampTime,moving);
            c.ramp += (float) ((moving ? dt : -dt) / rampTime);
            if (c.ramp > 1f) c.ramp = 1f; else if (c.ramp < 0f) c.ramp = 0f;
            if (c.ramp <= 0f && c.fall[0] == 0f) continue;
            if (!gridBuilt) {
                services.sensors.walkTickBegin(nowMs, true);
                gridBuilt = true;
            }
            float speed = profile == null ? c.speed : profile.travelSpeed(c.speed);
            float distance=stepDistance(c.direction,speed,c.ramp,(float)dt);
            boolean advanced=services.sensors.walk(c.engine,c.direction,distance,c.fall,(float)dt);
            if(GroundMobStability.patrolEnabled())
                services.sensors.patrolStep(object,distance,moving && c.fall[0]==0f,advanced,nowNs);
            if (advanced) {
                steps++; c.moves++;
            } else {
                c.refused++;
                String w = services.sensors.lastRefusal;
                Integer k = c.why.get(w);
                c.why.put(w, k == null ? 1 : k + 1);
                Long n = refusals.get(w);
                refusals.put(w, n == null ? 1L : n + 1);
            }
        }
        if (!gridBuilt) services.sensors.walkTickBegin(nowMs, false);
    }

    static float stepDistance(SFVector3 direction, float speed, float ramp, float dt) {

        float scale = direction.x != 0f && direction.z == 0f ? STRAFE_SPEED_SCALE : 1f;
        return speed * ramp * dt * scale;
    }


    synchronized String describe(int objectSpace) {
        for (Controller c : controllers.values()) {
            if (c.guid == null || c.guid.getObjectSpaceGUID() != objectSpace) continue;
            return String.format(java.util.Locale.ROOT, "walk[active=%s speed=%.1f ramp=%.2f dir=%.2f,%.2f attached=%s moves=%d refused=%d why=%s]", c.active, c.speed, c.ramp,
                    c.direction.x, c.direction.z, c.engine != null, c.moves, c.refused, c.why.toString().replace(" ", ""));
        }
        return "walk[none]";
    }

    synchronized String report() { return "walk: controllers=" + controllers.size() + " attached=" + attached.size() + " steps=" + steps + " pushes=" + pushes + " refusals=" + refusals
            + "\n   " + services.sensors.walkBodies.report(); }
}
