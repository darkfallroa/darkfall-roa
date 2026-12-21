package dfhost.services;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import dfhost.cluster.RayViewTiming;
import dfhost.cluster.RayContact;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class CastMotion {
    static final boolean RAYS = Boolean.getBoolean("dfhost.combat.rayReleasePose");
    static final boolean ADAPTIVE_RAYS = Boolean.getBoolean("dfhost.combat.adaptiveRayView");
    static final boolean PLAYER_HISTORY = Boolean.getBoolean("dfhost.combat.playerRayHistory");
    static final boolean PLAYER_PLAYBACK = Boolean.getBoolean("dfhost.combat.playerRayPlayback");
    private static final long PHYSICS_STEP_NS = 40_000_000L;
    private static final float MAX_PLAYER_PROJECTION = .35f;
    private static final int MOB_RAY_MAX_MS = 440;
    private static final boolean MOB_SMOOTH = Boolean.getBoolean("dfhost.movementClock.mobPlayback")
            && "roa".equals(System.getProperty("dfhost.df64instance"));
    private static final float MOB_RAY_MAX_METRES = 6f;
    private static final float MOB_CONTACT_DEPTH_METRES = .75f;
    static final boolean MOB_ORIGIN = Boolean.getBoolean("dfhost.ai.spellReleaseOrigin");
    static final long MAX_AGE_NS = 120000000L;
    static final long VIEW_DELAY_NS = Math.max(0, Math.min(120,
            Integer.getInteger("dfhost.combat.rayViewDelayMs", 80))) * 1000000L;
    private static final Map<Integer, Release> releases = new HashMap<Integer, Release>();
    private static final Map<Object, Release> rays = new WeakHashMap<Object, Release>();
    private static final Map<Object, MeleeView> swings = new WeakHashMap<Object, MeleeView>();
    private static final Map<Object, Integer> ingress = new WeakHashMap<Object, Integer>();
    private static final Map<Object, RayContact> contacts = new WeakHashMap<Object, RayContact>();
    private static int originLogs;
    private static int rayLogs;

    static final class Release {
        final int session;
        final long time;
        final long viewDelay;
        final int rtt, measuredRtt;
        final boolean targeted;
        RayContact contact;
        Release(int session, long time, int rtt, RayContact contact) {
            this(session, time, rtt, contact, false);
        }

        Release(int session, long time, int rtt, RayContact contact, boolean targeted) {
            this.session = session; this.time = time; this.measuredRtt = rtt;
            this.rtt = Math.min(rtt, RayViewTiming.MAX_VIEW_MS);
            this.viewDelay = viewDelay(this.rtt);
            this.contact = contact;
            this.targeted = targeted;
        }

        long rewindTime() { return time - viewDelay; }

        long playerViewTime() {




            return time + PHYSICS_STEP_NS - rtt * 1_000_000L;
        }
    }

    private CastMotion() { }

    static final class MeleeView {
        final int caster;
        final long release, view;
        MeleeView(int caster, long release, int rtt) {
            this.caster = caster; this.release = release;
            view = release - Math.min(440, rtt + 40) * 1_000_000L;
        }
    }

    public static void tagMelee(Object request, SFGUID caster, int session) {
        if (ArrowReplay.ENABLED && caster != null) tagMelee(request, caster.getObjectSpaceGUID(), session, System.nanoTime());
    }

    static synchronized void tagMelee(Object request, int caster, int session, long now) {
        Release release = releases.get(caster);
        if (release != null && release.session == session && release.measuredRtt >= 100
                && now >= release.time && now - release.time <= MAX_AGE_NS) {
            if (swings.size() < 512) swings.put(request, new MeleeView(caster, release.time, release.measuredRtt));
        }
    }

    static synchronized MeleeView takeMelee(Object request, long now) {
        if (!ArrowReplay.ENABLED) return null;
        MeleeView swing = swings.remove(request);
        return swing != null && now >= swing.release && now - swing.release <= MAX_AGE_NS ? swing : null;
    }

    static SFVector3 meleePose(SensorService sensors, DiscService disc, SensorService.Obj body, MeleeView swing) {
        if (swing == null || body.remoteReplica || body.owner == null || body.owner.getObjectSpaceGUID() == swing.caster) return null;
        synchronized (sensors) {
            float[] pose = disc.playerBody(body) ? ArrowReplay.pose(body, swing.view)
                    : ArrowReplay.mob(body) ? ArrowReplay.mobPose(body, swing.view) : null;
            if (pose == null) return null;
            float dx = body.x - pose[0], dy = body.y - pose[1], dz = body.z - pose[2];
            return dx * dx + dy * dy + dz * dz <= 3.5f * 3.5f ? new SFVector3(pose[0], pose[1], pose[2]) : null;
        }
    }

    public static synchronized void noteIngress(Object event, int rtt) {
        if (RAYS && ADAPTIVE_RAYS && rtt > 0 && rtt <= ArrowReplay.MAX_RTT_MS) ingress.put(event, rtt);
    }

    public static synchronized void noteContact(Object event, RayContact contact) {
        if (RAYS && RayContact.ENABLED) contacts.put(event, contact);
    }

    static long viewDelay(int rtt) {
        long budget = VIEW_DELAY_NS + (ADAPTIVE_RAYS ? (long)Math.max(0, rtt) * 1000000L : 0L);
        return Math.min(RayViewTiming.MAX_VIEW_MS * 1000000L, budget);
    }

    static void delivered(Object event) {
        if (RAYS || ArrowReplay.ENABLED) delivered(event, System.nanoTime());
    }

    static void delivered(Object event, long now) {
        if (ArrowReplay.ENABLED) ArrowReplay.delivered(event, now);
        if (!RAYS || !(event instanceof SFMessageBase) || !"es".equals(event.getClass().getName())) return;
        synchronized (CastMotion.class) {
            Integer rtt = ADAPTIVE_RAYS ? ingress.remove(event) : null;
            RayContact contact = contacts.remove(event);
            if (!Refl.getBool(event, "hS")) return;
            int session = Refl.getInt(event, "hQ");
            if (contact != null && (contact.session != session || contact.skill != Refl.getInt(event, "SkillType"))) contact = null;
            SFGUID caster = ((SFMessageBase)event).alC();
            if (caster != null) record(caster.getObjectSpaceGUID(), session, now,
                    rtt == null ? 0 : rtt.intValue(), contact);
        }
    }

    private static void record(int caster, int session, long now, int rtt, RayContact contact) {
        if (caster < 50000 || caster >= 1100000 || session <= 0) return;
        if (releases.size() >= 512 && !releases.containsKey(caster)) {
            releases.values().removeIf(release -> now - release.time > MAX_AGE_NS);
            if (releases.size() >= 512) return;
        }
        Release previous = releases.get(caster);
        if (previous == null || previous.session != session || now - previous.time > MAX_AGE_NS)
            releases.put(caster, new Release(session, now, rtt, contact));
    }

    public static void tagRay(Object request, SFGUID caster, int session) {
        if (RAYS && caster != null) tag(request, caster.getObjectSpaceGUID(), session, System.nanoTime());
    }

    public static void tagTargeted(Object request, SFGUID caster, int session) {
        if (RAYS && ArrowReplay.ENABLED && caster != null)
            tag(request, caster.getObjectSpaceGUID(), session, System.nanoTime(), true);
    }

    static synchronized void tag(Object request, int caster, int session, long now) {
        tag(request, caster, session, now, false);
    }

    static synchronized void tag(Object request, int caster, int session, long now, boolean targeted) {
        Release release = releases.get(caster);
        if (release != null && release.session == session && now - release.time <= MAX_AGE_NS) {
            rays.put(request, targeted ? new Release(session, release.time, release.measuredRtt, null, true) : release);
        }
    }

    static synchronized Release takeRay(Object request, long now) {
        Release release = rays.remove(request);
        if (release == null || now - release.time < 0 || now - release.time > MAX_AGE_NS) return null;
        if (!release.targeted && rayLogs++ < 12) NativeServices.log("ray release: tracing view pose ("
                + (now-release.time+release.viewDelay)/1000000L + " ms before query, view delay="
                + release.viewDelay/1000000L + " ms)");
        if (release.contact == null) return release;
        Release once = new Release(release.session, release.time, release.measuredRtt, release.contact);
        release.contact = null;
        return once;
    }

    static final class PoseHistory {
        final int size;
        final long[] times;
        final float[] x, y, z;
        int next, count;

        PoseHistory() { this(12); }

        PoseHistory(int size) {
            this.size = size;
            times = new long[size];
            x = new float[size]; y = new float[size]; z = new float[size];
        }

        void add(long time, float px, float py, float pz) {
            if (count != 0 && time <= times[latest()]) return;
            times[next] = time; x[next] = px; y[next] = py; z[next] = pz;
            next = (next+1)%size;
            count = Math.min(count+1, size);
        }

        int latest() { return (next+size-1)%size; }

        SFVector3 shift(SensorService.Obj body, SFVector3 origin, long time, long hold) {
            if (count == 0) return origin;
            int end = latest();
            if (hold > 0 && time >= times[end] && time - times[end] <= hold)
                return shifted(body, origin, x[end], y[end], z[end]);
            for (int i=1; i<count; i++) {
                int after = (next+size-i)%size, before = (after+size-1)%size;
                if (time > times[after]) return origin;
                if (time < times[before]) continue;
                float t = (float)(time-times[before])/(times[after]-times[before]);
                return shifted(body, origin, x[before]+(x[after]-x[before])*t,
                        y[before]+(y[after]-y[before])*t, z[before]+(z[after]-z[before])*t);
            }
            return origin;
        }

        static SFVector3 shifted(SensorService.Obj body, SFVector3 origin, float x, float y, float z) {
            float dx = body.x-x, dy = body.y-y, dz = body.z-z;
            float delta2 = dx*dx+dy*dy+dz*dz;
            return delta2 > 0f && delta2 <= 4f
                    ? new SFVector3(origin.x+dx, origin.y+dy, origin.z+dz) : origin;
        }
    }

    static final class PlayerPoses {
        final PoseHistory history = new PoseHistory(32);
        int step = -1, previousStep = -1;
        boolean stopped;

        void add(int next, long ns, float x, float y, float z, boolean stopped) {
            if (next < 0) return;
            if (history.count != 0) {
                int i = history.latest();
                long gap = ns - history.times[i];
                if (gap <= 0 || (next <= step && gap < 500_000_000L)) return;
                float dx=x-history.x[i], dy=y-history.y[i], dz=z-history.z[i];
                if (gap > 150_000_000L || dx*dx+dy*dy+dz*dz > 4f) history.count = 0;
            }
            previousStep = history.count > 0 ? step : -1;
            step = next;
            this.stopped = stopped;
            history.add(ns, x, y, z);
        }

        SFVector3 playback(SensorService.Obj body, SFVector3 origin, long time, long castAt) {
            if (history.count == 0) return origin;
            int end = history.latest();
            long latest = history.times[end];
            if (time <= latest) return history.shift(body, origin, time, PHYSICS_STEP_NS);
            if (castAt - latest > 2 * PHYSICS_STEP_NS) return origin;
            float x = history.x[end], y = history.y[end], z = history.z[end];
            if (!stopped && history.count >= 2 && previousStep >= 0 && step > previousStep) {
                int prev = (end+history.size-1)%history.size;
                long sampleSpan = (long)(step-previousStep)*PHYSICS_STEP_NS;
                float t = (float)Math.min(time-latest, PHYSICS_STEP_NS)/sampleSpan;
                float dx=t*(x-history.x[prev]), dy=t*(y-history.y[prev]), dz=t*(z-history.z[prev]);
                float distance=(float)Math.sqrt(dx*dx+dy*dy+dz*dz);
                float cap=distance>MAX_PLAYER_PROJECTION ? MAX_PLAYER_PROJECTION/distance : 1f;
                x+=dx*cap; y+=dy*cap; z+=dz*cap;
            }
            return PoseHistory.shifted(body, origin, x, y, z);
        }
    }

    static void notePose(SensorService.Obj body, float x, float y, float z, long ns, boolean continuous) {
        if (!continuous) { body.rayPoses = null; return; }
        if (body.rayPoses == null) {

            body.rayPoses = new PoseHistory(ArrowReplay.mob(body) && RayContact.ENABLED ? 64
                    : ArrowReplay.mob(body) && ArrowReplay.ENABLED ? 32 : 12);
            body.rayPoses.add(body.positionNs, body.x, body.y, body.z);
        }
        body.rayPoses.add(ns, x, y, z);
    }


    static SFVector3 actorRayOrigin(SensorService sensors, SensorService.Obj body, SFVector3 ray, long release) {
        synchronized (sensors) {
            if (release != 0 && body.playerRayPoses != null)
                return body.playerRayPoses.history.shift(body, ray, release, 40_000_000L);
            if (release != 0 && body.rayPoses != null) return body.rayPoses.shift(body, ray, release, 0);
            if (release == 0 || body.motionStartNs > release || release >= body.motionEndNs) return ray;
            float remaining = (float)(body.motionEndNs-release)/(body.motionEndNs-body.motionStartNs);
            return new SFVector3(ray.x - body.motionX*remaining, ray.y - body.motionY*remaining, ray.z - body.motionZ*remaining);
        }
    }

    static SFVector3 playerRayOrigin(SensorService sensors, SensorService.Obj body, SFVector3 ray, Release release) {
        if (PLAYER_PLAYBACK && body.playerRayPoses != null) {
            synchronized (sensors) {
                PlayerPoses poses = body.playerRayPoses;
                if (poses != null) return poses.playback(body, ray, release.playerViewTime(), release.time);
            }
        }
        return actorRayOrigin(sensors, body, ray, release.rewindTime());
    }

    static SFVector3 targetedSpellOrigin(SensorService sensors, SensorService.Obj body, DiscService.Body shape,
                                        SFVector3 ray, Release release, boolean player) {
        if (release.measuredRtt < 100 || shape.box != null) return ray;
        long time = release.time - Math.min(ArrowReplay.MAX_RTT_MS, release.measuredRtt + 40) * 1_000_000L;
        synchronized (sensors) {
            if (player) {
                float[] pose = ArrowReplay.pose(body, time);
                if (pose != null) return new SFVector3(ray.x + body.x - pose[0], ray.y + body.y - pose[1], ray.z + body.z - pose[2]);
            } else if (ArrowReplay.mob(body) || (shape.physics & (1 << 7)) != 0) {
                SFVector3 shifted = historicalMobOrigin(body, ray, time);
                if (shifted != null) return shifted;
            }
            return ray;
        }
    }


    static SFVector3 streamedMobRayOrigin(SensorService sensors, SensorService.Obj body, SFVector3 origin, Release release) {
        if (!RayContact.ENABLED || release.measuredRtt <= RayViewTiming.MAX_VIEW_MS || !ArrowReplay.mob(body)) return null;

        int leadMs = MOB_SMOOTH ? (int)(PHYSICS_STEP_NS / 1_000_000L) : 20;
        long delay = Math.min(MOB_RAY_MAX_MS, release.measuredRtt + leadMs) * 1_000_000L;
        synchronized (sensors) {
            return historicalMobOrigin(body, origin, release.time - delay);
        }
    }

    private static SFVector3 historicalMobOrigin(SensorService.Obj body, SFVector3 origin, long time) {
        PoseHistory h = body.rayPoses;
        if (h == null || h.count == 0) return null;
        int after = h.latest();
        if (time >= h.times[after]) {
            if (time - h.times[after] > PHYSICS_STEP_NS) return null;
            return mobShift(body, origin, h.x[after], h.y[after], h.z[after]);
        }
        for (int i = 1; i < h.count; i++) {
            int before = (after + h.size - 1) % h.size;
            if (time >= h.times[before]) {
                long gap = h.times[after] - h.times[before];
                if (gap > 150_000_000L) return null;
                float t = (float)(time - h.times[before]) / gap;
                return mobShift(body, origin, h.x[before] + (h.x[after] - h.x[before]) * t,
                        h.y[before] + (h.y[after] - h.y[before]) * t, h.z[before] + (h.z[after] - h.z[before]) * t);
            }
            after = before;
        }
        return null;
    }

    private static SFVector3 mobShift(SensorService.Obj body, SFVector3 origin, float x, float y, float z) {
        float dx = body.x - x, dy = body.y - y, dz = body.z - z;
        return dx * dx + dy * dy + dz * dz <= MOB_RAY_MAX_METRES * MOB_RAY_MAX_METRES
                ? new SFVector3(origin.x + dx, origin.y + dy, origin.z + dz) : null;
    }


    static SFVector3 mobContactOrigin(SensorService sensors, SensorService.Obj body, DiscService.Body shape,
                                     SFVector3 origin, float[] direction, float limit, Release release) {
        if (release.contact == null || shape.box != null || !ArrowReplay.mob(body)
                || body.owner.getObjectSpaceGUID() != release.contact.target) return null;
        float observed = release.contact.mm / 1000f;
        if (observed > limit) return null;
        int windowMs = Math.min(MOB_RAY_MAX_MS, Math.max(80, release.measuredRtt + 40));
        SFVector3 best = null;
        float bestError = MOB_CONTACT_DEPTH_METRES;
        synchronized (sensors) {
            if (body.rayPoses == null) return null;
            for (int delay = 0; delay <= windowMs; delay += 10) {
                SFVector3 shifted = historicalMobOrigin(body, origin, release.time - delay * 1_000_000L);
                if (shifted == null) continue;
                float t = DiscService.bodyRay(shape, body, shifted, direction, limit);
                float error = Math.abs(t - observed);
                if (error <= bestError) {
                    best = shifted;
                    bestError = error;
                    if (error <= .01f) break;
                }
            }
        }
        return best;
    }

    public static SFVector3 mobOrigin(SFGUID mesh, SFVector3 original, float eyeHeight) {
        NativeServices s = NativeServices.instance();
        if (!MOB_ORIGIN || s == null) return original;
        SFVector3 latest = mobOrigin(s.sensors, mesh, original, eyeHeight, System.nanoTime());
        if (latest != original && originLogs++ < 24)
            NativeServices.log("cast origin: streamed mob " + mesh + " " + original + " -> " + latest);
        return latest;
    }

    static SFVector3 mobOrigin(SensorService sensors, SFGUID mesh, SFVector3 original, float eyeHeight, long now) {
        if (original == null || !(eyeHeight > 0f && eyeHeight < 20f)) return original;
        synchronized (sensors) {
            SensorService.Obj body = sensors.objectByEngineOrOwner(mesh);
            if (body == null || body.remoteReplica || !body.aiMovementStream || body.motionStartNs >= body.motionEndNs
                    || now - body.motionEndNs < 0 || now - body.motionEndNs > MAX_AGE_NS) return original;
            float y = body.y + eyeHeight;
            float dx = body.x - original.x, dy = y - original.y, dz = body.z - original.z;
            float delta2 = dx*dx + dy*dy + dz*dz;

            return delta2 > .0001f && delta2 <= 4f ? new SFVector3(body.x, y, body.z) : original;
        }
    }
}
