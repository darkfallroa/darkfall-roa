package dfhost.services;

import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class RayImpactVisuals {
    private static final int CAPACITY = 512;
    private static final long LIFETIME_NS = 250_000_000L;
    private static final Map<HitKey, Impact> pending = new LinkedHashMap<HitKey, Impact>();
    private static int logged;

    private RayImpactVisuals() { }

    private static final class HitKey {
        final SFVector3 point;
        HitKey(SFVector3 point) { this.point = point; }
        @Override public int hashCode() { return System.identityHashCode(point); }
        @Override public boolean equals(Object other) { return other instanceof HitKey && ((HitKey)other).point == point; }
    }

    private static final class Impact {
        final SFGUID owner, engine;
        final SFVector3 visual;
        final long at;
        Impact(SFGUID owner, SFGUID engine, SFVector3 visual, long at) {
            this.owner = owner; this.engine = engine; this.visual = visual; this.at = at;
        }
    }

    static synchronized void note(SFVector3 point, SFVector3 originalRay, SFVector3 actorRay, SensorService.Obj body) {
        if (actorRay == originalRay) return;
        float dx = actorRay.x - originalRay.x, dy = actorRay.y - originalRay.y, dz = actorRay.z - originalRay.z;
        if (dx == 0f && dy == 0f && dz == 0f) return;

        SFVector3 visual = new SFVector3(point.x + dx, point.y + dy, point.z + dz);
        if (pending.size() >= CAPACITY) pending.remove(pending.keySet().iterator().next());
        pending.put(new HitKey(point), new Impact(body.owner, body.engine, visual, System.nanoTime()));
    }

    public static SFVector3 effectPoint(SFVector3 point, SFGUID target) {
        return effectPoint(point, target, System.nanoTime());
    }

    static synchronized SFVector3 effectPoint(SFVector3 point, SFGUID target, long now) {
        if (pending.isEmpty() || point == null || target == null || SFGUID.RESERVED_GUID.equals(target)) return point;
        Impact hit = pending.get(new HitKey(point));
        if (hit == null || !(target.equals(hit.owner) || target.equals(hit.engine))) return point;
        if (now - hit.at < 0 || now - hit.at > LIFETIME_NS) return point;
        if (logged++ < 12) NativeServices.log("ray impact visual: " + target + " " + point + " -> " + hit.visual);
        return new SFVector3(hit.visual);
    }
}
