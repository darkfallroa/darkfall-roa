package dfhost.services;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import dfhost.cluster.ArrowViewTiming;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;


public final class ArrowReplay {
    public static final boolean ENABLED = Boolean.getBoolean("dfhost.combat.arrowReplay")
            && "roa".equals(System.getProperty("dfhost.df64instance"));
    public static final int MAX_RTT_MS = 720;
    private static final long RELEASE_NS = 120_000_000L;
    private static final long POSE_HOLD_NS = 40_000_000L;
    static final float MAX_REWIND_METRES = 8f;
    private static final int LIMIT = 512;
    private static final Map<Object, View> ingress = new WeakHashMap<Object, View>();
    private static final Map<Integer, Release> releases = new HashMap<Integer, Release>();
    private static final Map<Long, Release> missiles = new HashMap<Long, Release>();

    private static final class Release {
        final int session;
        final View view;
        final long time;
        Release(int session, View view, long time) {
            this.session = session; this.view = view; this.time = time;
        }
    }

    static final class View {
        final int rtt, offsetMs, spellType;
        View(int rtt, int offsetMs) { this(rtt, offsetMs, 0); }
        View(int rtt, int offsetMs, int spellType) {
            this.rtt = rtt; this.offsetMs = offsetMs; this.spellType = spellType;
        }
    }

    private ArrowReplay() { }

    public static synchronized void noteIngress(Object event, int rtt, int offsetMs) {
        if (ENABLED && rtt > 0 && rtt <= MAX_RTT_MS) {
            int capped = Math.min(Math.min(rtt + 80, ArrowViewTiming.MAX_DELAY_MS), Math.max(0, offsetMs));
            ingress.put(event, new View(rtt, capped));
        }
    }

    static synchronized void delivered(Object event, long now) {
        if (!ENABLED || !(event instanceof SFMessageBase) || !"es".equals(event.getClass().getName())) return;
        View view = ingress.remove(event);
        if (!Refl.getBool(event, "hS")) return;
        SFGUID caster = ((SFMessageBase)event).alC();
        if (!player(caster)) return;
        int character = caster.getObjectSpaceGUID(), session = Refl.getInt(event, "hQ");
        releases.remove(character);
        if (view == null || session <= 0) return;
        if (releases.size() >= LIMIT) releases.values().removeIf(r -> !recent(r, now));
        if (releases.size() < LIMIT)
            releases.put(character, new Release(session, view, now));
    }

    public static void tag(SFGUID missile, SFGUID caster, int session, int missileType) {
        tag(missile, caster, session, missileType, System.nanoTime());
    }

    static synchronized void tag(SFGUID missile, SFGUID caster, int session, int missileType, long now) {
        if (arrow(missileType)) bind(missile, caster, session, 0, now);
    }

    public static void tagSpell(SFGUID missile, SFGUID caster, int session, int missileType) {
        tagSpell(missile, caster, session, missileType, System.nanoTime());
    }

    static synchronized void tagSpell(SFGUID missile, SFGUID caster, int session, int missileType, long now) {

        if (missileType > 0 && missileType != 4 && missileType != 6 && !arrow(missileType))
            bind(missile, caster, session, missileType, now);
    }

    private static void bind(SFGUID missile, SFGUID caster, int session, int spellType, long now) {
        if (!ENABLED || missile == null || !player(caster)) return;
        int character = caster.getObjectSpaceGUID();
        Release release = releases.get(character);
        if (release == null || release.session != session || !recent(release, now)) return;
        releases.remove(character);
        if (missiles.size() >= LIMIT) missiles.values().removeIf(r -> !recent(r, now));
        if (missiles.size() < LIMIT) {
            View view = spellType == 0 ? release.view : new View(release.view.rtt, release.view.offsetMs, spellType);
            missiles.put(missile.getGUID(), new Release(session, view, release.time));
        }
    }

    static synchronized View takeView(SFGUID missile, long now) {
        if (!ENABLED || missile == null) return null;
        Release release = missiles.remove(missile.getGUID());
        return release != null && recent(release, now) ? release.view : null;
    }

    static long flightViewDelay(View view) {
        if (view == null || view.rtt < 40) return 0L;
        int delayMs = view.offsetMs;
        if (view.spellType != 0 && view.rtt >= 100) {


            delayMs = Math.max(delayMs, view.rtt);
        }

        return Math.min(ArrowViewTiming.MAX_DELAY_MS * 1_000_000L, POSE_HOLD_NS + delayMs * 1_000_000L);
    }

    private static boolean player(SFGUID caster) {
        return caster != null && caster.getObjectSpaceGUID() >= 50000 && caster.getObjectSpaceGUID() < 1100000;
    }

    private static boolean arrow(int missileType) { return missileType == 1 || missileType == 90 || missileType == 92; }
    private static boolean recent(Release r, long now) { return now >= r.time && now - r.time <= RELEASE_NS; }

    static float[] pose(SensorService.Obj body, long time) {
        return pose(body, body.playerRayPoses == null ? null : body.playerRayPoses.history, time, MAX_REWIND_METRES);
    }

    static long mobViewDelay(int rtt) {

        return rtt < 40 ? 0L : Math.min(140, 40 + rtt / 2) * 1_000_000L;
    }

    static boolean mob(SensorService.Obj body) {
        if (!body.aiMovementStream || body.remoteReplica || body.owner == null) return false;
        int space = body.owner.getObjectSpaceGUID();
        return space >= 1100000 && space < 1200000;
    }

    static float[] mobPose(SensorService.Obj body, long time) {
        return pose(body, body.rayPoses, time, 2f);
    }

    private static float[] pose(SensorService.Obj body, CastMotion.PoseHistory h, long time, float limit) {
        if (h == null || h.count == 0) return null;
        int last = h.latest();
        if (time >= h.times[last]) {
            if (time - h.times[last] > POSE_HOLD_NS) return null;
            return bounded(body, h.x[last], h.y[last], h.z[last], limit);
        }
        for (int i = 1; i < h.count; i++) {
            int older = (last + h.size - i) % h.size;
            if (time < h.times[older]) continue;
            int newer = (older + 1) % h.size;
            float t = (float)(time - h.times[older]) / (h.times[newer] - h.times[older]);
            return bounded(body, h.x[older] + t * (h.x[newer] - h.x[older]),
                    h.y[older] + t * (h.y[newer] - h.y[older]), h.z[older] + t * (h.z[newer] - h.z[older]), limit);
        }
        return null;
    }

    private static float[] bounded(SensorService.Obj body, float x, float y, float z, float limit) {
        float dx = x - body.x, dy = y - body.y, dz = z - body.z;
        return dx * dx + dy * dy + dz * dz <= limit * limit ? new float[]{x, y, z} : null;
    }
}
