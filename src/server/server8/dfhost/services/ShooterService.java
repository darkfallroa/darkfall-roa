package dfhost.services;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import spenefett.util.SFGUID;
import spenefett.util.SFVector3;












































final class ShooterService {
    static final float GRAVITY = Float.parseFloat(System.getProperty("dfhost.shooter.gravity", "9.81"));
    static final float BODY_RADIUS = Float.parseFloat(System.getProperty("dfhost.shooter.bodyRadius", "0.75"));
    static final float BODY_LOW = Float.parseFloat(System.getProperty("dfhost.shooter.bodyLow", "-0.3"));
    static final float BODY_HIGH = Float.parseFloat(System.getProperty("dfhost.shooter.bodyHigh", "2.3"));
    static final boolean TERRAIN = !"false".equalsIgnoreCase(System.getProperty("dfhost.shooter.terrain", "true"));
    static final boolean MOVING_BODIES = RequestService.MELEE_FAITHFUL && Boolean.getBoolean("dfhost.shooter.movingBodies");

    static final boolean STATIC = Ground.STATIC && !"false".equalsIgnoreCase(System.getProperty("dfhost.shooter.static", "true"));
    static final float MAX_LIFE = Float.parseFloat(System.getProperty("dfhost.shooter.maxLifeSec", "60"));
    static final int LOG_SHOTS = Integer.getInteger("dfhost.shooter.log", 60);
    private int replayLogs;
    private int spellReplayLogs;

    static final int SHOOTER_SPACE = 0xFFFFFF2;
    static final float WORLD_LIMIT = 2000f;
    static final float FRONT_COS = (float) Math.cos(1.3707963);
    static final float PULL_BACK = 0.01f;

    static final float HOLD_MAX = Float.parseFloat(System.getProperty("dfhost.shooter.holdMaxSec", "1.5"));

    static final float TERRAIN_STEP = Float.parseFloat(System.getProperty("dfhost.shooter.terrainStep", "1.0"));

    static final float UNDERGROUND = Float.parseFloat(System.getProperty("dfhost.shooter.undergroundDepth", "4.0"));

    static final float START_SLACK = 0.25f;

    private final NativeServices s;
    private final Map<Long, Shot> shots = new LinkedHashMap<Long, Shot>();
    private int seq = 0;
    private double lastTick = 0;
    private long lastTickNanos = System.nanoTime();
    private int logged = 0;
    long hitsOcean;
    long launched, launchedPhysics, launchedStraight, hitsObject, hitsGround, hitsStatic, expired, cancelled, cancelUnknown, errors, receipts, ticks;
    long holds, heldShots, holdGiveUps, underground;







    static final float FAITHFUL_REACH = Float.parseFloat(System.getProperty("dfhost.shooter.faithfulReach", "128"));
    static final int VEHICLE_BITS = (1 << 8) | (1 << 9) | (1 << 10) | (1 << 15);
    private static final int ACTOR_BITS = (1 << 6) | (1 << 7) | (1 << 13) | (15 << 17);
    long hitsShape, hitsStructure, hitsCylinder;
    private final Map<Integer, Float> extents = new java.util.HashMap<Integer, Float>();

    static final class Shot {
        SFGUID timer, ada, request;
        boolean physics, awP;
        boolean useCollision;
        float sx, sy, sz;
        float dx, dy, dz;
        float vx, vy, vz;
        float speed;
        float maxDist, lineLength, mass, maxVel;
        float lx, ly, lz;

        int terrainMode;
        boolean above;
        float allowance;
        float prevDepth = Float.NaN;
        double lastT = Double.NaN;
        float held;
        double t0;
        long arrowDelay;
        int arrowRtt, spellType, replayPoseSteps, replayPoseGaps;
        boolean replayWindowHit;
        boolean replayDiagnostic;
        SFGUID[] exclude;
        int mask;
        public String toString() { return (physics ? "physics" : "straight") + " shot " + timer + " of " + ada; }
    }

    ShooterService(NativeServices s) {
        this.s = s;
        if (MOVING_BODIES) NativeServices.log("shooter: moving-body collision enabled");
        if (ArrowReplay.ENABLED) NativeServices.log("shooter: Test player projectile view replay enabled");
        if (CastMotion.RAYS || CastMotion.MOB_ORIGIN)
            NativeServices.log("cast motion: ray release pose=" + CastMotion.RAYS + ", streamed monster launch=" + CastMotion.MOB_ORIGIN);
    }


    boolean handle(Object req, NativeServices.Stat st) {
        int type = Refl.getInt(req, "jsf");
        switch (type) {
            case 2308: case 2309: return launch(req, st, type == 2309);
            case 2310: return cancel(req, st);
            default: return s.requests.handle(req, st);
        }
    }

    private boolean launch(Object req, NativeServices.Stat st, boolean physics) {
        SFGUID ada = (SFGUID) Refl.getOr(req, "ada", null);
        SFGUID request = (SFGUID) Refl.getOr(req, "GUID", null);
        SFGUID dt = (SFGUID) Refl.getOr(req, "dt", null);
        boolean awP = Refl.getBool(req, "awP"), jse = Refl.getBool(req, "jse"), allocate = Refl.getBool(req, "V");
        Object pos = Refl.getOr(req, "Position", null);
        Object startDir = Refl.getOr(req, "StartDirection", null);
        Object rot = Refl.getOr(req, "Rotation", null);
        float speed = physics ? Refl.getFloat(req, "eV") : Refl.getFloat(req, "jwz");
        int result = NativeServices.SF_OK;
        if (!(pos instanceof SFVector3)) result = NativeServices.SF_ERROR;
        if (speed <= 0f && result == NativeServices.SF_OK) result = NativeServices.SF_ERROR;
        Shot shot = null;
        Object om = null;
        synchronized (this) {
            if (result == NativeServices.SF_OK) {
                shot = new Shot();
                shot.physics = physics;
                shot.ada = ada; shot.request = request; shot.awP = awP;
                shot.timer = (!allocate && dt != null && !dt.equals(SFGUID.RESERVED_GUID)) ? dt : newGuid();
                SFVector3 p = (SFVector3) pos;
                shot.sx = p.x; shot.sy = p.y; shot.sz = p.z;
                shot.lx = p.x; shot.ly = p.y; shot.lz = p.z;
                SFVector3 sd = startDir instanceof SFVector3 ? (SFVector3) startDir : new SFVector3(0f, 0f, 1f);
                if (sd.x * sd.x + sd.y * sd.y + sd.z * sd.z < 1e-6f) sd = new SFVector3(0f, 1f, 0f);
                float[] d = RequestService.rotate(sd, rot);
                shot.dx = d[0]; shot.dy = d[1]; shot.dz = d[2];
                shot.speed = speed;
                shot.maxDist = Refl.getFloat(req, "eR");
                shot.lineLength = Refl.getFloat(req, "eS");
                shot.useCollision = Refl.getBool(req, "eX");
                if (shot.useCollision && ArrowReplay.ENABLED) {
                    ArrowReplay.View view = ArrowReplay.takeView(ada, System.nanoTime());
                    shot.arrowRtt = view != null ? view.rtt : 0;
                    shot.spellType = view != null ? view.spellType : 0;
                    shot.arrowDelay = ArrowReplay.flightViewDelay(view);
                    shot.replayDiagnostic = shot.arrowDelay > 0 && (shot.spellType == 0 ? replayLogs++ < 24 : spellReplayLogs++ < 64);
                }
                shot.mask = Refl.getInt(req, "fe");
                if (physics) {
                    shot.mass = Refl.getFloat(req, "eU");
                    shot.maxVel = Refl.getFloat(req, "MaxVelocity");
                    Object eW = Refl.getOr(req, "eW", null);
                    float wx = 0, wy = 0, wz = 0;
                    if (eW instanceof SFVector3) { wx = ((SFVector3) eW).x; wy = ((SFVector3) eW).y; wz = ((SFVector3) eW).z; }
                    shot.vx = d[0] * speed + wx; shot.vy = d[1] * speed + wy; shot.vz = d[2] * speed + wz;
                }
                Object fb = Refl.getOr(req, "fb", null);
                shot.exclude = Refl.getBool(req, "fa") && fb instanceof SFGUID[] ? (SFGUID[]) fb : new SFGUID[0];
                shot.t0 = lastTick + (System.nanoTime() - lastTickNanos) / 1e9;
                if (TERRAIN) terrainStart(shot, Ground.terrainHeight(p.x, p.z), p.y);
                shots.put(shot.timer.getGUID(), shot);
                launched++;
                if (physics) launchedPhysics++; else launchedStraight++;
            } else {
                errors++;
            }
            if (awP || (jse && result != NativeServices.SF_OK)) {
                om = Refl.newInstance("om");
                Refl.set(om, "ada", ada);
                Refl.set(om, "pt", request);
                Refl.set(om, "ckF", shot != null ? shot.timer : dt);
                Refl.set(om, "cW", Integer.valueOf(result));
                receipts++;
            }
        }
        if (shot != null && logged < LOG_SHOTS) {
            logged++;
            NativeServices.log("shooter: launched " + shot + " from [" + shot.sx + "," + shot.sy + "," + shot.sz + "] dir [" + f(shot.dx) + "," + f(shot.dy) + "," + f(shot.dz)
                    + "] speed=" + speed + (physics ? " mass=" + shot.mass + " maxVel=" + shot.maxVel : "") + " maxDist=" + shot.maxDist + " line=" + shot.lineLength
                    + " collision=" + shot.useCollision + " mask=" + shot.mask + " exclude=" + shot.exclude.length + (awP ? " -> 6144 om ckF=" + shot.timer : " (no receipt)"));
        } else if (shot == null) {
            NativeServices.log("shooter: rejected " + (physics ? "2309 dc" : "2308 jdj") + " from " + ada + " (position " + pos + ", speed " + speed + ") -> om cW=" + result);
        }
        st.answered++;
        if (om != null) s.sendResponse(om);
        if (shot != null && STATIC) {
            dfhost.terrain.StaticWorld w = Ground.world();
            if (w != null) w.prefetch(shot.sx, shot.sy, shot.sz, 64f);
        }
        return true;
    }

    private boolean cancel(Object req, NativeServices.Stat st) {
        SFGUID dt = (SFGUID) Refl.getOr(req, "dt", null);
        boolean found;
        synchronized (this) {
            found = dt != null && shots.remove(dt.getGUID()) != null;
            if (found) cancelled++; else cancelUnknown++;
        }
        st.answered++;
        if (Refl.getBool(req, "awP")) {
            Object om = Refl.newInstance("om");
            Refl.set(om, "ada", Refl.getOr(req, "ada", null));
            Refl.set(om, "pt", Refl.getOr(req, "GUID", null));
            Refl.set(om, "ckF", dt);
            Refl.set(om, "cW", Integer.valueOf(found ? NativeServices.SF_OK : NativeServices.SF_NOT_FOUND));
            synchronized (this) { receipts++; }
            s.sendResponse(om);
        }
        return true;
    }

    private SFGUID newGuid() {
        seq = (seq + 1) & 0xFFFFF;
        if (seq == 0) seq = 1;
        return new SFGUID(NativeServices.OWN_NODE, SHOOTER_SPACE, seq);
    }



    void tick(double t) {
        tick(t, System.nanoTime());
    }

    void tick(double t, long nanos) {
        List<Object> out = null;
        List<String> logs = null;
        synchronized (this) {
            lastTick = t;
            lastTickNanos = nanos;
            ticks++;
            if (shots.isEmpty()) return;
            for (Iterator<Shot> it = shots.values().iterator(); it.hasNext();) {
                Shot shot = it.next();
                double tau = t - shot.t0;
                if (tau <= 0) continue;
                Object r = null;
                try {
                    r = step(shot, tau, t);
                } catch (Throwable e) {
                    errors++;
                    if (logs == null) logs = new ArrayList<String>();
                    logs.add("shooter: step threw on " + shot + ": " + e);
                    r = finish(shot, false, true, shot.lx, shot.ly, shot.lz, null, 0, 1, 0, Float.MAX_VALUE);
                }
                if (r != null) {
                    it.remove();
                    if (shot.replayDiagnostic) {
                        if (logs == null) logs = new ArrayList<String>();
                        logs.add((shot.spellType == 0 ? "arrow flight view: " : "spell flight view: type=" + shot.spellType + " ")
                                + shot.timer + " rtt=" + shot.arrowRtt + "ms delay="
                                + shot.arrowDelay / 1_000_000L + "ms replayed=" + shot.replayPoseSteps
                                + " noPose=" + shot.replayPoseGaps + " timingWindow=" + shot.replayWindowHit
                                + " hit=" + Refl.getOr(r, "eQ", null));
                    }
                    if (out == null) out = new ArrayList<Object>();
                    out.add(r);
                }
            }
            if (lastLog != null) { if (logs == null) logs = new ArrayList<String>(); logs.addAll(lastLog); lastLog = null; }
        }
        if (logs != null) for (String l : logs) NativeServices.log(l);
        if (out != null) for (Object r : out) s.sendResponse(r);
    }

    private List<String> lastLog;
    private void log(String msg) {
        if (logged >= LOG_SHOTS) return;
        logged++;
        if (lastLog == null) lastLog = new ArrayList<String>();
        lastLog.add(msg);
    }


    private Object step(Shot shot, double tau, double now) {
        double dtStep = Double.isNaN(shot.lastT) ? tau : now - shot.lastT;
        shot.lastT = now;

        float nx, ny, nz;
        boolean expiredNow = false;
        if (shot.physics) {
            float t = (float) tau;
            float g = GRAVITY * shot.mass;
            float drop;
            if (g > 0f && shot.maxVel > 0f) {
                float t1 = shot.maxVel / (2f * g);
                drop = t <= t1 ? g * t * t : g * t1 * t1 + shot.maxVel * (t - t1);
            } else drop = g * t * t;
            nx = shot.sx + shot.vx * t;
            ny = shot.sy + shot.vy * t - drop;
            nz = shot.sz + shot.vz * t;
            float hx = nx - shot.sx, hz = nz - shot.sz, hy = ny - shot.sy;
            float d3 = (float) Math.sqrt(hx * hx + hy * hy + hz * hz);
            if (d3 > WORLD_LIMIT || Math.sqrt(hx * hx + hz * hz) > shot.maxDist) expiredNow = true;
        } else {
            float len = shot.speed * (float) tau;
            if (len > shot.maxDist) { len = shot.maxDist; expiredNow = true; }
            nx = shot.sx + shot.dx * len; ny = shot.sy + shot.dy * len; nz = shot.sz + shot.dz * len;
        }
        if (tau > MAX_LIFE) expiredNow = true;
        nx = clamp(nx); ny = clamp(ny); nz = clamp(nz);


        float ex = nx - shot.lx, ey = ny - shot.ly, ez = nz - shot.lz;
        float segLen = (float) Math.sqrt(ex * ex + ey * ey + ez * ez);
        float dx, dy, dz;
        if (segLen > 1e-6f) { dx = ex / segLen; dy = ey / segLen; dz = ez / segLen; }
        else { dx = shot.dx; dy = shot.dy; dz = shot.dz; }
        float probe = segLen + Math.max(0f, shot.lineLength);
        long motionWindow = MOVING_BODIES && dtStep > 0 && dtStep <= .15 ? (long) (dtStep * 1e9) : 0;


        float bestT = Float.MAX_VALUE;
        SensorService.Obj best = null;
        float[] bestN = null;
        int bestKind = 0;
        DiscService disc = shot.useCollision && probe > 0f && RequestService.MELEE_FAITHFUL ? s.requests.disc() : null;
        if (disc != null) {
            float half = probe * 0.5f, mx = shot.lx + dx * half, my = shot.ly + dy * half, mz = shot.lz + dz * half;
            float[] windowHit = null;
            SensorService.Obj windowTarget = null;
            for (SensorService.Obj ob : s.sensors.objectsWithin(mx, my, mz, half + FAITHFUL_REACH)) {
                if (ob.remoteReplica) continue;
                if (excluded(shot, ob)) continue;
                Float ext = extents.get(ob.type);
                if (ext != null) {
                    float ox = ob.x - mx, oy = ob.y - my, oz = ob.z - mz;
                    float slack = shot.arrowDelay > 0 && disc.playerBody(ob) ? ArrowReplay.MAX_REWIND_METRES : (motionWindow > 0 ? 3f : 1f);
                    float lim = half + ext.floatValue() + slack;
                    if (ox * ox + oy * oy + oz * oz > lim * lim) continue;
                }
                float[] hit = faithfulHit(disc, shot, ob, shot.lx, shot.ly, shot.lz, dx, dy, dz, probe, segLen, motionWindow);
                if (hit == null) continue;
                if (hit[4] == 4f) {
                    if (windowHit == null || hit[0] < windowHit[0]) { windowHit = hit; windowTarget = ob; }
                } else if (hit[0] < bestT) { bestT = hit[0]; best = ob; bestN = new float[] {hit[1], hit[2], hit[3]}; bestKind = (int) hit[4]; }
            }
            if (best == null && windowHit != null) {
                bestT = windowHit[0]; best = windowTarget;
                bestN = new float[]{windowHit[1], windowHit[2], windowHit[3]}; bestKind = 4;
            }
        } else if (shot.useCollision && probe > 0f) {
            float mx = shot.lx + dx * probe * 0.5f, my = shot.ly + dy * probe * 0.5f, mz = shot.lz + dz * probe * 0.5f;
            float r = probe * 0.5f + BODY_RADIUS + Math.max(Math.abs(BODY_LOW), Math.abs(BODY_HIGH)) + 0.5f + (SIZES ? 12f : 0f);
            for (SensorService.Obj ob : s.sensors.objectsWithin(mx, my, mz, r)) {
                if (ob.remoteReplica) continue;
                if (excluded(shot, ob)) continue;
                float[] hit = capsule(shot.lx, shot.ly, shot.lz, dx, dy, dz, probe, ob);
                if (hit != null && hit[0] < bestT) { bestT = hit[0]; best = ob; bestN = new float[] {hit[1], hit[2], hit[3]}; }
            }
        }



        float[] groundN = null;
        String staticName = null;
        dfhost.terrain.StaticWorld.Hit sh = null;
        if (STATIC && segLen > 1e-4f) {
            boolean[] incomplete = new boolean[1];
            sh = Ground.staticRay(shot.lx, shot.ly, shot.lz, dx, dy, dz, probe, incomplete);
            if (incomplete[0]) {
                if (shot.held + dtStep <= HOLD_MAX) {
                    if (shot.held == 0f) heldShots++;
                    shot.held += (float) dtStep;
                    shot.t0 += dtStep;
                    holds++;
                    return null;
                }
                holdGiveUps++;
                if (bestKind >= 3) { best = null; bestT = Float.MAX_VALUE; }
                log("shooter: " + shot + " gave up waiting for the static world after " + f(shot.held) + " s (level still loading): this step is tested without it");
            }
        }





        float groundT = Float.MAX_VALUE;
        if (TERRAIN && segLen > 1e-4f && shot.terrainMode != 2) {
            int n = Math.max(1, (int) Math.ceil(segLen / TERRAIN_STEP));
            float prevF = 0f;
            for (int k = 1; k <= n; k++) {
                float fr = (float) k / n;
                float px = shot.lx + ex * fr, py = shot.ly + ey * fr, pz = shot.lz + ez * fr;
                float g = Ground.terrainHeight(px, pz);
                if (Float.isNaN(g)) { prevF = fr; continue; }
                if (shot.terrainMode == 0) { terrainStart(shot, g, py); if (shot.terrainMode == 2) break; }
                float depth = g - py, limit = shot.above ? 0f : shot.allowance;
                if (depth > limit) {
                    float d0 = shot.prevDepth, frac = 1f;
                    if (!Float.isNaN(d0) && d0 <= limit && depth - d0 > 1e-6f) frac = (limit - d0) / (depth - d0);
                    groundT = (prevF + (fr - prevF) * frac) * segLen;
                    shot.prevDepth = depth;
                    break;
                }
                if (depth <= 0f) shot.above = true;
                shot.prevDepth = depth;
                prevF = fr;
            }
        }
        if (sh != null && sh.t < groundT) { groundT = sh.t; groundN = new float[] {sh.nx, sh.ny, sh.nz}; staticName = sh.object; }

        boolean oceanHit = false;
        if (shot.useCollision && segLen > 1e-4f) {
            float[] o = oceanHit(shot, ex, ey, ez, segLen);
            if (o != null && o[0] < groundT) { groundT = o[0]; groundN = new float[] {o[1], o[2], o[3]}; staticName = null; oceanHit = true; }
        }
        if (best != null || groundT < Float.MAX_VALUE) {
            boolean object = best != null && (bestKind == 4 ? bestT < groundT : bestT <= groundT);
            float tHit = Math.max(0f, (object ? bestT : groundT) - PULL_BACK);
            float hx = shot.lx + dx * tHit, hy = shot.ly + dy * tHit, hz = shot.lz + dz * tHit;
            float from = (float) Math.sqrt((hx - shot.sx) * (hx - shot.sx) + (hy - shot.sy) * (hy - shot.sy) + (hz - shot.sz) * (hz - shot.sz));
            Object r;
            if (object) {
                shot.replayWindowHit = bestKind == 4;
                int loc = hitLocation(best, dx, dy, dz);
                r = finish(shot, true, false, hx, hy, hz, best, bestN[0], bestN[1], bestN[2], from);
                Refl.set(r, "aKP", Integer.valueOf(loc));
                hitsObject++;
                if (disc != null) { if (bestKind == 1 || bestKind >= 3) hitsShape++; else if (bestKind == 2) hitsStructure++; else hitsCylinder++; }
                log("shooter: " + shot + " HIT " + best + " at [" + f(hx) + "," + f(hy) + "," + f(hz) + "] after " + f((float) tau) + " s, " + f(from) + " m, hit location "
                        + (loc == 0 ? "front" : loc == 1 ? "back" : "n/a") + " -> " + (shot.physics ? "6146 ecr" : "6145 anr")
                        + (disc != null ? " (faithful: " + (bestKind == 4 ? "arrow timing window" : bestKind == 3 ? "arrow view replay" : bestKind == 1 ? "body scheme" : bestKind == 2 ? "structure" : "cylinder, no shape") + ")" : ""));
            } else {
                r = groundN == null ? finish(shot, true, false, hx, hy, hz, null, 0f, 1f, 0f, from) : finish(shot, true, false, hx, hy, hz, null, groundN[0], groundN[1], groundN[2], from);
                if (oceanHit) hitsOcean++; else if (staticName != null) hitsStatic++; else hitsGround++;
                log("shooter: " + shot + " hit " + (oceanHit ? "the SEA surface (modern ocean)" : staticName != null ? "STATIC geometry " + staticName : "the GROUND") + " at [" + f(hx) + "," + f(hy) + "," + f(hz) + "] after " + f((float) tau) + " s, " + f(from) + " m -> " + (shot.physics ? "6146 ecr" : "6145 anr") + " (eQ = RESERVED_GUID)");
            }


            Refl.set(r, "SourcePosition", impactSource(hx, hy, hz, dx, dy, dz));
            return r;
        }
        if (expiredNow) {
            expired++;
            log("shooter: " + shot + " reached its maximum distance at [" + f(nx) + "," + f(ny) + "," + f(nz) + "] after " + f((float) tau) + " s -> " + (shot.physics ? "6146 ecr" : "6145 anr") + " MaxDistanceTravelled");
            return finish(shot, false, true, nx, ny, nz, null, 0f, 1f, 0f, Float.MAX_VALUE);
        }
        shot.lx = nx; shot.ly = ny; shot.lz = nz;
        return null;
    }




    private static float[] oceanHit(Shot shot, float ex, float ey, float ez, float segLen) {
        return liquidHit(shot,ex,ey,ez,segLen,Ground::liquidHeight);
    }
    interface LiquidSurface { float height(float x,float z); }
    static float[] liquidHit(Shot shot,float ex,float ey,float ez,float segLen,LiquidSurface surface) {
        int n = Math.min(64, Math.max(1, (int) Math.ceil(segLen / 0.5f)));
        float prevD = Float.NaN, prevF = 0f;
        boolean above = false;
        for (int k = 0; k <= n; k++) {
            float fr = (float) k / n;
            float px = shot.lx + ex * fr, py = shot.ly + ey * fr, pz = shot.lz + ez * fr;
            float w = surface.height(px, pz);
            if (!Float.isFinite(w)) { prevD = Float.NaN; above = false; prevF = fr; continue; }
            boolean waves=dfhost.OceanWaves.modern()&&dfhost.OceanWaves.isSeaSurface(w);
            float d = py - (w + (waves?dfhost.OceanWaves.height(px, pz):0));
            if (d < 0f) {
                if (above && !Float.isNaN(prevD)) {
                    float f = prevD / (prevD - d);
                    float t = (prevF + (fr - prevF) * Math.max(0f, Math.min(1f, f))) * segLen;
                    float[] sl = waves?dfhost.OceanWaves.slope(px, pz):new float[]{0,0};
                    float nl = (float) Math.sqrt(sl[0] * sl[0] + 1f + sl[1] * sl[1]);
                    return new float[] {t, -sl[0] / nl, 1f / nl, -sl[1] / nl};
                }
            } else above = true;
            prevD = d; prevF = fr;
        }
        return null;
    }


    private static boolean tilted(SensorService.Obj ob) {
        float[] up = DiscService.rotate(ob.qx, ob.qy, ob.qz, ob.qw, 0f, 1f, 0f);
        return up[1] < 0.99966f;
    }




    private float[] faithfulHit(DiscService disc, Shot shot, SensorService.Obj ob, float ox, float oy, float oz, float dx, float dy, float dz, float L, float step, long window) {
        DiscService.Body b = disc.missileBody(ob);
        if (b == null) {
            if (!extents.containsKey(ob.type)) { float[] sz = bodySize(ob.type); extents.put(ob.type, Float.valueOf(sz[0] + Math.max(Math.abs(sz[1]), Math.abs(sz[2])))); }
            float[] c = capsule(ox, oy, oz, dx, dy, dz, L, ob);
            return c == null ? null : new float[] {c[0], c[1], c[2], c[3], 0f};
        }
        Float known = extents.get(ob.type); float ext = Math.max(3f, reach(b));
        if (known == null || known.floatValue() < ext) extents.put(ob.type, Float.valueOf(ext));
        if ((b.physics & shot.mask) != 0) return null;
        float x, y, z, qx, qy, qz, qw, mx = 0f, my = 0f, mz = 0f;
        boolean replay = false;
        boolean playerView = shot.arrowDelay > 0 && disc.playerBody(ob);
        long delay = playerView ? shot.arrowDelay : shot.arrowDelay > 0 && ArrowReplay.mob(ob) ? ArrowReplay.mobViewDelay(shot.arrowRtt) : 0;
        long start = lastTickNanos - window, from = 0, to = 0;
        synchronized (s.sensors) {
            x = ob.x; y = ob.y; z = ob.z; qx = ob.qx; qy = ob.qy; qz = ob.qz; qw = ob.qw;
            if (delay > 0 && window > 0 && step > 0f && b.box == null && (b.physics & ACTOR_BITS) != 0) {
                long viewedEnd = lastTickNanos - delay;
                float[] begin = playerView ? ArrowReplay.pose(ob, viewedEnd - window) : ArrowReplay.mobPose(ob, viewedEnd - window);
                float[] end = playerView ? ArrowReplay.pose(ob, viewedEnd) : ArrowReplay.mobPose(ob, viewedEnd);
                if (begin != null && end != null) {
                    float dxPose = begin[0] - end[0], dyPose = begin[1] - end[1], dzPose = begin[2] - end[2];
                    if (dxPose * dxPose + dyPose * dyPose + dzPose * dzPose <= 4f) {
                        replay = true;
                        x = end[0]; y = end[1]; z = end[2];
                        mx = dxPose; my = dyPose; mz = dzPose;
                        from = start; to = lastTickNanos;
                    }
                }
                if (shot.replayDiagnostic) {
                    if (replay) shot.replayPoseSteps++; else shot.replayPoseGaps++;
                }
            }
            if (!replay && window > 0 && step > 0f && b.box == null && (b.physics & ACTOR_BITS) != 0
                    && ob.motionStartNs < ob.motionEndNs && ob.motionEndNs > start && ob.motionEndNs <= lastTickNanos) {
                from = ob.motionStartNs; to = ob.motionEndNs;
                mx = ob.motionX; my = ob.motionY; mz = ob.motionZ;
            }
        }
        float[] p = DiscService.rotate(-qx, -qy, -qz, qw, ox - x, oy - y, oz - z);
        float[] v = DiscService.rotate(-qx, -qy, -qz, qw, dx, dy, dz);
        float[] h;
        int kind = replay ? 3 : b.box != null ? 2 : 1;
        if (from < to) {
            float[] motion = DiscService.rotate(-qx, -qy, -qz, qw, mx, my, mz);
            h = movingSphereHit(b, p, v, step, L, motion, (float) (from - start) / window, (float) (to - start) / window);
        } else h = b.box != null ? meshHit(b, p, v, L) : sphereHit(b, p, v, L);
        if (h == null && replay && playerView && shot.arrowRtt >= 180 && shot.arrowDelay >= 100_000_000L
                && phaseMovement(shot.spellType, window, mx * mx + my * my + mz * mz)) {
            long slack = Math.min(60_000_000L, shot.arrowRtt * 200_000L);
            long end = lastTickNanos - shot.arrowDelay;

            synchronized (s.sensors) {
                for (long shift : new long[]{-slack / 2, slack / 2, -slack, slack}) {
                    float[] earlier = ArrowReplay.pose(ob, end + shift - window);
                    float[] later = ArrowReplay.pose(ob, end + shift);
                    if (earlier == null || later == null) continue;
                    float sx = earlier[0] - later[0], sy = earlier[1] - later[1], sz = earlier[2] - later[2];
                    if (sx * sx + sy * sy + sz * sz > 4f) continue;
                    float[] origin = DiscService.rotate(-qx, -qy, -qz, qw, ox - later[0], oy - later[1], oz - later[2]);
                    float[] motion = DiscService.rotate(-qx, -qy, -qz, qw, sx, sy, sz);
                    h = movingSphereHit(b, origin, v, step, step, motion, 0f, 1f);
                    if (h != null) { kind = 4; break; }
                }
            }
        }
        if (h == null) return null;
        if (replay) {
            float hx = ox + dx * h[0] - shot.sx, hy = oy + dy * h[0] - shot.sy, hz = oz + dz * h[0] - shot.sz;
            float horizontal = hx * hx + hz * hz;
            if (horizontal > shot.maxDist * shot.maxDist || horizontal + hy * hy > WORLD_LIMIT * WORLD_LIMIT) return null;
        }
        float[] n = DiscService.rotate(qx, qy, qz, qw, h[1], h[2], h[3]);
        return new float[] {h[0], n[0], n[1], n[2], kind};
    }

    static boolean phaseMovement(int spellType, long windowNs, float distanceSquared) {

        float span = spellType == 0 ? 1f : Math.min(1f, windowNs / 40_000_000f);
        return distanceSquared >= .0025f * span * span;
    }


    static float[] movingSphereHit(DiscService.Body b, float[] p, float[] v, float step, float probe,
                                   float[] motion, float from, float to) {
        float[] edges = {0f, Math.max(0f, from), to, 1f};
        for (int i = 0; i < 3; i++) {
            float a = edges[i], c = edges[i+1];
            if (c <= a) continue;
            float offset = Math.min(1f, (to-a)/(to-from));
            float endOffset = Math.max(0f, Math.min(1f, (to-c)/(to-from)));
            float start = a * step, length = (c-a) * step;
            float[] origin = {p[0]+v[0]*start-motion[0]*offset, p[1]+v[1]*start-motion[1]*offset,
                    p[2]+v[2]*start-motion[2]*offset};
            float delta = offset - endOffset;
            float[] dir = {v[0]*length+motion[0]*delta, v[1]*length+motion[1]*delta, v[2]*length+motion[2]*delta};
            float rel = (float) Math.sqrt(dir[0]*dir[0]+dir[1]*dir[1]+dir[2]*dir[2]);
            if (rel > 0f) for (int j = 0; j < 3; j++) dir[j] /= rel;
            float[] hit = sphereHit(b, origin, rel > 0f ? dir : v, rel);
            if (hit != null) { hit[0] = start + (rel > 0f ? hit[0] * length / rel : 0f); return hit; }
        }

        if (probe <= step) return null;
        float[] hit = sphereHit(b, new float[]{p[0]+v[0]*step, p[1]+v[1]*step, p[2]+v[2]*step}, v, probe-step);
        if (hit != null) hit[0] += step;
        return hit;
    }


    static float reach(DiscService.Body b) {
        float r = 0f;
        if (b.box != null) { for (int i = 0; i < 8; i++) { float x = b.box[(i & 1) == 0 ? 0 : 3], y = b.box[(i & 2) == 0 ? 1 : 4], z = b.box[(i & 4) == 0 ? 2 : 5]; r = Math.max(r, (float) Math.sqrt(x * x + y * y + z * z)); } return r; }
        for (int i = 0; i < b.spheres.length; i += 4) r = Math.max(r, (float) Math.sqrt(b.spheres[i] * b.spheres[i] + b.spheres[i+1] * b.spheres[i+1] + b.spheres[i+2] * b.spheres[i+2]) + b.spheres[i+3]);
        return r;
    }


    static float[] sphereHit(DiscService.Body b, float[] p, float[] v, float L) {
        float best = Float.NaN; int bi = -1; boolean inside = false;
        for (int i = 0; i < b.spheres.length; i += 4) {
            float x = p[0] - b.spheres[i], y = p[1] - b.spheres[i+1], z = p[2] - b.spheres[i+2], r = b.spheres[i+3];
            float c = x * x + y * y + z * z - r * r, dot = x * v[0] + y * v[1] + z * v[2], disc = dot * dot - c;
            if (disc < 0) continue;
            float t = c <= 0 ? 0 : -dot - (float) Math.sqrt(disc);
            if (t >= 0 && t <= L && (Float.isNaN(best) || t < best)) { best = t; bi = i; inside = c <= 0; }
        }
        if (bi < 0) return null;
        if (inside) return new float[] {0f, -v[0], -v[1], -v[2]};
        float r = b.spheres[bi+3];
        return new float[] {best, (p[0] + v[0] * best - b.spheres[bi]) / r, (p[1] + v[1] * best - b.spheres[bi+1]) / r, (p[2] + v[2] * best - b.spheres[bi+2]) / r};
    }



    static float[] meshHit(DiscService.Body b, float[] p, float[] v, float L) {
        float t0 = 0, t1 = L; float[] bb = b.box; int axis = -1; boolean startInside = true;
        for (int k = 0; k < 3; k++) {
            float lo = bb[k] - .05f, hi = bb[3 + k] + .05f;
            if (p[k] < lo || p[k] > hi) startInside = false;
            if (Math.abs(v[k]) < 1e-9f) { if (p[k] < lo || p[k] > hi) return null; continue; }
            float a = (lo - p[k]) / v[k], c = (hi - p[k]) / v[k]; if (a > c) { float x = a; a = c; c = x; }
            if (a > t0) { t0 = a; axis = k; }
            t1 = Math.min(t1, c); if (t0 > t1) return null;
        }
        if (b.tris == null) {
            if (startInside || axis < 0) return null;
            float[] n = {0f, 0f, 0f}; n[axis] = v[axis] > 0 ? -1f : 1f;
            return new float[] {t0, n[0], n[1], n[2]};
        }
        float best = Float.NaN, nx = 0, ny = 0, nz = 0; float[] t = b.tris;
        for (int i = 0; i < t.length; i += 9) {
            float e1x = t[i+3]-t[i], e1y = t[i+4]-t[i+1], e1z = t[i+5]-t[i+2], e2x = t[i+6]-t[i], e2y = t[i+7]-t[i+1], e2z = t[i+8]-t[i+2];
            float px = v[1]*e2z - v[2]*e2y, py = v[2]*e2x - v[0]*e2z, pz = v[0]*e2y - v[1]*e2x, det = e1x*px + e1y*py + e1z*pz;
            if (Math.abs(det) < 1e-8f) continue; float inv = 1 / det;
            float sx = p[0]-t[i], sy = p[1]-t[i+1], sz = p[2]-t[i+2], u = (sx*px + sy*py + sz*pz) * inv; if (u < 0 || u > 1) continue;
            float kx = sy*e1z - sz*e1y, ky = sz*e1x - sx*e1z, kz = sx*e1y - sy*e1x, w = (v[0]*kx + v[1]*ky + v[2]*kz) * inv; if (w < 0 || u + w > 1) continue;
            float d = (e2x*kx + e2y*ky + e2z*kz) * inv; if (d < 0 || d > L) continue;
            if (Float.isNaN(best) || d < best) { best = d; nx = e1y*e2z - e1z*e2y; ny = e1z*e2x - e1x*e2z; nz = e1x*e2y - e1y*e2x; }
        }
        if (Float.isNaN(best)) return null;
        float nl = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
        if (nl < 1e-12f) return new float[] {best, -v[0], -v[1], -v[2]};
        nx /= nl; ny /= nl; nz /= nl;
        if (nx * v[0] + ny * v[1] + nz * v[2] > 0) { nx = -nx; ny = -ny; nz = -nz; }
        return new float[] {best, nx, ny, nz};
    }


    private void terrainStart(Shot shot, float g, float y) {
        if (Float.isNaN(g)) { shot.terrainMode = 0; return; }
        float depth = g - y;
        shot.prevDepth = depth;
        if (depth > UNDERGROUND) { shot.terrainMode = 2; underground++; return; }
        shot.terrainMode = 1;
        shot.above = depth <= 0f;
        shot.allowance = Math.max(0f, depth) + START_SLACK;
    }


    static SFVector3 impactSource(float x, float y, float z, float dx, float dy, float dz) {
        double length = Math.sqrt((double)dx*dx + (double)dy*dy + (double)dz*dz);
        if (!(length > 1e-8) || Double.isInfinite(length)) return new SFVector3(x, y, z);
        float scale = (float)(.05 / length);
        return new SFVector3(x - dx*scale, y - dy*scale, z - dz*scale);
    }

    private Object finish(Shot shot, boolean hit, boolean maxDistance, float x, float y, float z, SensorService.Obj ob, float nx, float ny, float nz, float travelled) {
        Object r = Refl.newInstance(shot.physics ? "ecr" : "anr");
        Refl.set(r, "ada", shot.ada);
        Refl.set(r, "pt", shot.request);
        Refl.set(r, "ckF", shot.timer);
        Refl.set(r, "cW", Integer.valueOf(NativeServices.SF_OK));
        Refl.set(r, "aKQ", Boolean.valueOf(hit));
        Refl.set(r, "aKR", Boolean.valueOf(maxDistance));
        Refl.set(r, "aKP", Integer.valueOf(-1));
        Refl.set(r, "aKS", Float.valueOf(travelled));
        SFVector3 impact = new SFVector3(x, y, z);
        Refl.set(r, "Position", impact);
        if (hit && shot.spellType != 0 && shot.arrowRtt >= 100 && shot.arrowDelay > 0)
            SpellAreaTiming.note(impact, System.nanoTime(), lastTickNanos - shot.arrowDelay);
        Refl.set(r, "SourcePosition", new SFVector3(x, y, z));
        if (ob != null) {
            Refl.set(r, "bT", ob.engine);
            Refl.set(r, "eQ", ob.owner != null ? ob.owner : ob.engine);
            Refl.set(r, "ResourceType", Integer.valueOf(ob.type));
        } else {

            Refl.set(r, "bT", SFGUID.RESERVED_GUID);
            Refl.set(r, "eQ", SFGUID.RESERVED_GUID);



            Refl.set(r, "ResourceType", Integer.valueOf(RequestService.GROUND_RESOURCE_TYPE));
        }
        if (shot.physics) {
            Refl.set(r, "Vt", velocityAt(shot, x, y, z));
            Refl.set(r, "feN", new SFVector3(nx, ny, nz));
        }
        return r;
    }

    private SFVector3 velocityAt(Shot shot, float x, float y, float z) {

        float hx = x - shot.sx, hz = z - shot.sz;
        float vh = (float) Math.sqrt(shot.vx * shot.vx + shot.vz * shot.vz);
        float t = vh > 1e-4f ? (float) Math.sqrt(hx * hx + hz * hz) / vh : 0f;
        float vy = shot.vy - 2f * GRAVITY * shot.mass * t;
        if (shot.maxVel > 0f && vy < -shot.maxVel) vy = -shot.maxVel;
        return new SFVector3(shot.vx, vy, shot.vz);
    }


    private static boolean excluded(Shot shot, SensorService.Obj ob) {
        for (SFGUID g : shot.exclude) {
            if (g == null) continue;
            if (sameObject(g, ob.engine) || sameObject(g, ob.owner)) return true;
        }
        if (shot.ada != null && (sameObject(shot.ada, ob.engine) || sameObject(shot.ada, ob.owner))) return true;
        return false;
    }








    static final boolean SIZES = !"false".equalsIgnoreCase(System.getProperty("dfhost.shooter.bodySizes", "true"));
    static final float HUMAN_H = 2.55f, HUMAN_HALF = 1.28f;
    private static Map<Integer, float[]> sizes;
    private static final float[] DEFAULT_SIZE = {BODY_RADIUS, BODY_LOW, BODY_HIGH};

    static float[] bodySize(int type) {
        if (!SIZES || type <= 0) return DEFAULT_SIZE;
        Map<Integer, float[]> m = sizes;
        if (m == null) m = loadSizes();
        float[] s = m.get(type);
        return s == null ? DEFAULT_SIZE : s;
    }

    private static synchronized Map<Integer, float[]> loadSizes() {
        if (sizes != null) return sizes;
        Map<Integer, float[]> out = new java.util.HashMap<Integer, float[]>();
        try {
            java.io.File root = new java.io.File(NativeServices.DATA_ROOT);
            String tree = read(new java.io.File(root, "xml-files/gamelogicinfo/resourcetree.xml"));
            java.util.regex.Matcher n = java.util.regex.Pattern.compile(
                    "<SFName>\\s*<SFString Value=\"([^\"]+)\"\\s*/>\\s*</SFName>\\s*<SFValue>\\s*<SFInteger Value=\"(\\d+)\"").matcher(tree);
            java.util.regex.Pattern meshP = java.util.regex.Pattern.compile("<SFMeshFileName>\\s*<SFString Value=\"([^\"]*)\"");
            java.util.regex.Pattern boxP = java.util.regex.Pattern.compile("<BoundingBox>\\s*<Min>\\s*<SFVector3 X=\"([-\\d.eE]+)\" Y=\"([-\\d.eE]+)\" Z=\"([-\\d.eE]+)\"\\s*/>"
                    + "\\s*</Min>\\s*<Max>\\s*<SFVector3 X=\"([-\\d.eE]+)\" Y=\"([-\\d.eE]+)\" Z=\"([-\\d.eE]+)\"");
            Map<String, float[]> boxes = new java.util.HashMap<String, float[]>();
            int bigger = 0;
            while (n.find()) {
                int end = Math.min(tree.length(), n.end() + 1500);
                java.util.regex.Matcher mm = meshP.matcher(tree.substring(n.end(), end));
                if (!mm.find()) continue;
                String mesh = mm.group(1).trim().toLowerCase();
                if (mesh.length() == 0) continue;
                float[] box = boxes.get(mesh);
                if (box == null && !boxes.containsKey(mesh)) {
                    java.io.File f = new java.io.File(root, "xml/animations/" + mesh);
                    if (f.isFile()) {
                        java.util.regex.Matcher b2 = boxP.matcher(read(f));
                        if (b2.find()) {
                            box = new float[6];
                            for (int i = 0; i < 6; i++) box[i] = Float.parseFloat(b2.group(i + 1));
                        }
                    }
                    boxes.put(mesh, box);
                }
                if (box == null) continue;
                float h = box[4] - Math.max(0f, box[1]), half = Math.min(box[3] - box[0], box[5] - box[2]) / 2f;
                float sh = h / HUMAN_H, sr = half / HUMAN_HALF;
                if (sh <= 1.1f && sr <= 1.1f) continue;
                sh = Math.max(1f, sh);
                sr = Math.max(1f, sr);
                out.put(Integer.valueOf(n.group(2)), new float[]{BODY_RADIUS * sr, BODY_LOW * sh, BODY_HIGH * sh});
                bigger++;
            }
            NativeServices.log("shooter: body sizes of " + bigger + " creature types larger than a person (from their mesh boxes)");
        } catch (Throwable e) {
            NativeServices.log("shooter: body sizes not read (" + e + ") - the default capsule for all");
        }
        sizes = out;
        return out;
    }

    private static String read(java.io.File f) throws java.io.IOException {
        byte[] b = new byte[(int) f.length()];
        java.io.FileInputStream in = new java.io.FileInputStream(f);
        try {
            int o = 0;
            while (o < b.length) {
                int r = in.read(b, o, b.length - o);
                if (r < 0) break;
                o += r;
            }
        } finally {
            in.close();
        }
        return new String(b, "UTF-8");
    }

    private static boolean sameObject(SFGUID a, SFGUID b) {
        return a != null && b != null && a.getObjectSpaceGUID() == b.getObjectSpaceGUID() && a.getObjectGUID() == b.getObjectGUID();
    }






    static float[] capsule(float ox, float oy, float oz, float dx, float dy, float dz, float L, SensorService.Obj ob) {
        if (dfhost.OceanWaves.modern() && tilted(ob)) {


            float[] p = DiscService.rotate(-ob.qx, -ob.qy, -ob.qz, ob.qw, ox - ob.x, oy - ob.y, oz - ob.z);
            float[] v = DiscService.rotate(-ob.qx, -ob.qy, -ob.qz, ob.qw, dx, dy, dz);
            float[] r = capsuleUpright(p[0] + ob.x, p[1] + ob.y, p[2] + ob.z, v[0], v[1], v[2], L, ob);
            if (r == null) return null;
            float[] nw = DiscService.rotate(ob.qx, ob.qy, ob.qz, ob.qw, r[1], r[2], r[3]);
            return new float[] {r[0], nw[0], nw[1], nw[2]};
        }
        return capsuleUpright(ox, oy, oz, dx, dy, dz, L, ob);
    }

    static float[] capsuleUpright(float ox, float oy, float oz, float dx, float dy, float dz, float L, SensorService.Obj ob) {
        float[] sz = bodySize(ob.type);
        float ylo = ob.y + sz[1], yhi = ob.y + sz[2], R = sz[0];
        float ex = ox - ob.x, ez = oz - ob.z;
        float a = dx * dx + dz * dz, b = 2f * (ex * dx + ez * dz), c = ex * ex + ez * ez - R * R;
        float t0, t1;
        if (a < 1e-8f) {
            if (c > 0f) return null;
            t0 = 0f; t1 = L;
        } else {
            float disc = b * b - 4f * a * c;
            if (disc < 0f) return null;
            float sq = (float) Math.sqrt(disc);
            t0 = (-b - sq) / (2f * a); t1 = (-b + sq) / (2f * a);
            if (t1 < 0f || t0 > L) return null;
            if (t0 < 0f) t0 = 0f;
            if (t1 > L) t1 = L;
        }
        float y0 = oy + dy * t0;
        if (y0 >= ylo && y0 <= yhi) {

            float px = ox + dx * t0 - ob.x, pz = oz + dz * t0 - ob.z, n = (float) Math.sqrt(px * px + pz * pz);
            if (n < 1e-4f) return new float[] {t0, -dx, 0f, -dz};
            return new float[] {t0, px / n, 0f, pz / n};
        }
        if (Math.abs(dy) < 1e-6f) return null;

        float capY = y0 > yhi ? yhi : ylo;
        float tc = (capY - oy) / dy;
        if (tc < t0 || tc > t1 || tc < 0f || tc > L) return null;
        return new float[] {tc, 0f, y0 > yhi ? 1f : -1f, 0f};
    }


    private static int hitLocation(SensorService.Obj ob, float dx, float dy, float dz) {
        if (ob.type == 0) return -1;


        if (RequestService.MELEE_FAITHFUL) return LosService.isBody(ob.type) ? DiscService.missileLocation(ob.qx, ob.qy, ob.qz, ob.qw, dx, dy, dz) : -1;
        float[] f = RequestService.rotate(new SFVector3(0f, 0f, 1f), quat(ob));
        float hn = (float) Math.sqrt(dx * dx + dz * dz), fn = (float) Math.sqrt(f[0] * f[0] + f[2] * f[2]);
        if (hn < 1e-4f || fn < 1e-4f) return -1;
        float dot = (dx * f[0] + dz * f[2]) / (hn * fn);
        return dot <= FRONT_COS ? 0 : 1;
    }

    private static Object quat(SensorService.Obj ob) {
        Object q = Refl.newInstance("jei");
        Refl.set(q, "x", Float.valueOf(ob.qx)); Refl.set(q, "y", Float.valueOf(ob.qy)); Refl.set(q, "z", Float.valueOf(ob.qz)); Refl.set(q, "jxk", Float.valueOf(ob.qw));
        return q;
    }

    private static float clamp(float v) { return v < -32768f ? -32768f : v > 32768f ? 32768f : v; }
    private static String f(float v) { return String.format("%.2f", v); }

    synchronized int active() { return shots.size(); }
    synchronized Shot shot(SFGUID timer) { return timer == null ? null : shots.get(timer.getGUID()); }

    synchronized String report() {
        return "shooter: active=" + shots.size() + " launched=" + launched + " (physics=" + launchedPhysics + " straight=" + launchedStraight + ") receipts(6144)=" + receipts
                + " hits: objects=" + hitsObject + " ground=" + hitsGround + " static=" + hitsStatic + " ocean=" + hitsOcean + " maxDistance=" + expired + " cancelled=" + cancelled + " (unknown/after-result=" + cancelUnknown + ") errors=" + errors
                + " gravity=" + GRAVITY + " body r=" + BODY_RADIUS + " [" + BODY_LOW + "," + BODY_HIGH + "] terrain=" + TERRAIN
                + " | held for loading levels: shots=" + heldShots + " ticks=" + holds + " gave up=" + holdGiveUps + " underground=" + underground
                + (RequestService.MELEE_FAITHFUL ? " | faithful shapes: body=" + hitsShape + " structure=" + hitsStructure + " cylinder=" + hitsCylinder : "");
    }
}
