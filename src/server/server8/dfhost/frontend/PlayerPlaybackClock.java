package dfhost.frontend;

import java.util.HashMap;
import java.util.Map;


final class PlayerPlaybackClock {
    private static final double STEP_NS = 40_000_000.0;
    private static final int MAX_TRACKED = 1024;
    private static final int MAX_RTT_MS = 720;
    private static final int LATE_LIMIT = 2, EARLY_LIMIT = 2;
    private static final int WARM_START = Integer.MIN_VALUE;

    private static final class Stream {
        int source, target, lastSource = WARM_START, lastMapped = -1;
    }

    private final Map<Long, Stream> players = new HashMap<Long, Stream>();
    private double clock;
    private long clockNs;
    private boolean anchored;

    void track(long mesh) {
        if (players.size() < MAX_TRACKED && !players.containsKey(mesh)) players.put(mesh, new Stream());
    }

    boolean tracks(long mesh) { return players.containsKey(mesh); }

    void remove(long mesh) { players.remove(mesh); }

    static boolean remotePlayerMesh(int clientNode, int ownCharacter, long mesh, int objectType) {
        return objectType == 13 && Guid.node(mesh) == clientNode && Guid.os(mesh) != ownCharacter
                && Guid.homeNode(Guid.os(mesh)) != -1;
    }

    static boolean remoteMobMesh(int clientNode, long mesh, int objectType) {
        int space = Guid.os(mesh);
        return Guid.node(mesh) == clientNode && space >= 1100000 && space < 1200000
                && (objectType == 13 || (objectType < 0 && Guid.obj(mesh) == 10003));
    }

    private int arrival(int observedStep, long observedAt, long now, long rtt) {



        double measured = observedStep + Math.max(0L, now - observedAt) / STEP_NS
                + Math.max(0L, Math.min(MAX_RTT_MS, rtt)) / 40.0;
        if (!anchored) {
            clock = measured;
            clockNs = now;
            anchored = true;
        } else if (now > clockNs) {
            double elapsed = (now - clockNs) / STEP_NS;
            double next = clock + elapsed;
            double slew = elapsed / 4.0;
            clock = next + Math.max(-slew, Math.min(slew, measured - next));
            clockNs = now;
        }
        return (int)Math.min(Integer.MAX_VALUE - EARLY_LIMIT, Math.max(0.0, clock));
    }

    int snapshot(long mesh, int observedStep, long observedAt, long now, long rtt) {
        Stream stream = players.get(mesh);
        int arrival = arrival(observedStep, observedAt, now, rtt);
        int step = Math.max(stream.lastMapped, Math.max(0, arrival - 1));
        stream.lastSource = WARM_START;

        stream.lastMapped = step;
        return step;
    }

    int live(long mesh, int source, int observedStep, long observedAt, long now, long rtt) {
        Stream stream = players.get(mesh);
        if (source < 0 || (stream.lastSource != WARM_START && source < stream.lastSource)) return -1;
        if (source == stream.lastSource) return stream.lastMapped;
        int arrival = arrival(observedStep, observedAt, now, rtt);
        long mapped = (long) stream.target + source - stream.source;
        if (stream.lastSource == WARM_START || mapped < arrival - LATE_LIMIT || mapped > arrival + EARLY_LIMIT) {
            stream.source = source;
            stream.target = arrival + (rtt >= 100 ? 1 : 0);
            mapped = stream.target;
        }


        stream.lastMapped = (int)Math.min(arrival + EARLY_LIMIT, Math.max((long)stream.lastMapped + 1, mapped));
        stream.lastSource = source;
        return stream.lastMapped;
    }
}
