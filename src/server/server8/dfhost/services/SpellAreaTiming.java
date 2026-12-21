package dfhost.services;

import java.util.IdentityHashMap;
import java.util.Map;
import spenefett.util.SFVector3;


final class SpellAreaTiming {
    private static final long MAX_AGE_NS = 200_000_000L;
    private static final int LIMIT = 256;
    private static final Map<SFVector3, Impact> impacts = new IdentityHashMap<SFVector3, Impact>();

    private static final class Impact {
        final long at, view;
        Impact(long at, long view) { this.at = at; this.view = view; }
    }

    static synchronized void note(SFVector3 point, long at, long view) {
        if (impacts.size() >= LIMIT) impacts.values().removeIf(impact -> at - impact.at > MAX_AGE_NS);
        if (impacts.size() < LIMIT) impacts.put(point, new Impact(at, view));
    }

    static synchronized long consume(SFVector3 point, long now) {
        Impact impact = impacts.remove(point);
        return impact != null && now >= impact.at && now - impact.at <= MAX_AGE_NS ? impact.view : 0;
    }

    private SpellAreaTiming() { }
}
