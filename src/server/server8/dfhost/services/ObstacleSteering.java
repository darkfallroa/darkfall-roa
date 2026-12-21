package dfhost.services;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;


public final class ObstacleSteering {
    private static final boolean ENABLED = Boolean.getBoolean("dfhost.ai.obstacleSteering");
    private static final int SIDE = 21, HALF = SIDE / 2, SIZE = SIDE * SIDE, START = SIZE / 2;
    private static final int[] DX = {1, 0, -1, 0, 1, -1, -1, 1}, DZ = {0, 1, 0, -1, 1, 1, -1, -1};
    private static final float LOOK = 5f, STRIDE = 0.8f;
    private static final long CHECK_NS = 240000000L, RETRY_NS = 650000000L;

    interface Surface {

        float floor(float x, float y, float z, float tx, float tz);

        int clear(float x, float y, float z, float tx, float tz);
    }

    static final class State {
        long nextCheck, sinceProgress;
        float goalX, goalZ, best;
        float[] route;
        int index;
        private boolean blockedGoal;
        private float blockedX,blockedZ;

        void blockGoal(float x,float z) { blockedGoal=true;blockedX=x;blockedZ=z; }
        void clearBlockedGoal() { blockedGoal=false; }
        boolean waitingOnBlockedGoal(float x,float z) {
            return GroundMobStability.enabled() && blockedGoal && Math.hypot(x-blockedX,z-blockedZ)<=2f;
        }

        SFVector2 follow(float x, float z, float tx, float tz, long now) {
            if (route == null || Math.hypot(tx - goalX, tz - goalZ) > 3.5) {
                route = null;
                return null;
            }
            while (index < route.length) {
                float d = (float)Math.hypot(route[index] - x, route[index + 1] - z);
                if (d <= .30f) {
                    index += 2;
                    best = Float.POSITIVE_INFINITY;
                    continue;
                }
                if (d < best - .15f) { best = d; sinceProgress = now; }
                if (now - sinceProgress < 2000000000L)
                    return new SFVector2(route[index], route[index + 1]);
                break;
            }
            route = null;
            return null;
        }

        void begin(float[] path, float x, float z, long now) {
            route = path; index = 0; goalX = x; goalZ = z;
            best = Float.POSITIVE_INFINITY; sinceProgress = now;
        }
    }


    public static SFVector2 aim(SFGUID engine, SFGUID owner, SFVector2 goal) {
        if (!ENABLED || goal == null || !finite(goal.x) || !finite(goal.y)) return goal;
        NativeServices s = NativeServices.instance();
        return s == null ? goal : s.sensors.steerAround(engine, owner, goal);
    }

    private static float segment(Surface surface, float x, float y, float z, float tx, float tz) {
        return segment(surface,x,y,z,tx,tz,true);
    }

    private static float segment(Surface surface, float x, float y, float z, float tx, float tz, boolean sweep) {
        float dx = tx - x, dz = tz - z;
        int n = Math.max(1, (int)Math.ceil(Math.hypot(dx, dz) / STRIDE));
        float px = x, pz = z;
        for (int i = 1; i <= n; i++) {
            float nx = x + dx * i / n, nz = z + dz * i / n;
            float ny = surface.floor(px, y, pz, nx, nz);
            if (!finite(ny) || ny - y > Ground.STEP_UP || y - ny > .5f
                    || sweep && surface.clear(px, Math.min(y, ny), pz, nx, nz) != 1) return Float.NaN;
            px = nx; pz = nz; y = ny;
        }
        return y;
    }

    static boolean blockedAhead(Surface surface, float x, float y, float z, float tx, float tz) {
        return blockedAhead(surface,x,y,z,tx,tz,LOOK);
    }

    static boolean blockedAhead(Surface surface, float x, float y, float z, float tx, float tz,float look) {
        float range = (float)Math.hypot(tx - x, tz - z);
        if (range <= .45f) return false;
        float fraction = Math.min(1f, look / range);


        int contact = surface.clear(x, y, z, x + (tx - x) * fraction, z + (tz - z) * fraction);
        return contact >= 0 && !finite(segment(surface, x, y, z,
            x + (tx - x) * fraction, z + (tz - z) * fraction,contact == 0));
    }

    static boolean routeSegmentClear(Surface surface, float x, float y, float z, float tx, float tz) {
        return finite(segment(surface, x, y, z, tx, tz));
    }

    private static final class Node {
        final int index;
        final float cost, rank;
        Node(int index, float cost, float rank) { this.index = index; this.cost = cost; this.rank = rank; }
    }


    static float[] detour(Surface surface, float x, float y, float z, float tx, float tz, float spacing) {
        float range = (float)Math.hypot(tx - x, tz - z);
        if (!(range > .45f)) return null;
        float fraction = Math.min(1f, (HALF - 1) * spacing / range);
        float gx = x + (tx - x) * fraction, gz = z + (tz - z) * fraction;
        float[] costs = new float[SIZE], heights = new float[SIZE];
        int[] parents = new int[SIZE];
        Arrays.fill(costs, Float.POSITIVE_INFINITY);
        Arrays.fill(parents, -1);
        PriorityQueue<Node> open = new PriorityQueue<Node>(32, new Comparator<Node>() {
            public int compare(Node a, Node b) { return Float.compare(a.rank, b.rank); }
        });
        costs[START] = 0; heights[START] = y;
        open.add(new Node(START, 0f, range));
        for (int expanded = 0; expanded < 105 && !open.isEmpty();) {
            Node node = open.remove();
            int at = node.index;
            if (node.cost != costs[at]) continue;
            expanded++;
            int ix = at % SIDE, iz = at / SIDE;
            float px = x + (ix - HALF) * spacing, pz = z + (iz - HALF) * spacing;
            float remaining = (float)Math.hypot(gx - px, gz - pz);
            if (at != START && remaining <= LOOK && finite(segment(surface, px, heights[at], pz, gx, gz)))
                return route(surface, x, y, z, spacing, at, gx, gz, parents, heights);
            for (int i = 0; i < DX.length; i++) {
                int nx = ix + DX[i], nz = iz + DZ[i];
                if (nx < 0 || nz < 0 || nx >= SIDE || nz >= SIDE) continue;
                int next = nz * SIDE + nx;
                float cost = node.cost + spacing * (i < 4 ? 1f : 1.414214f);
                if (cost >= costs[next]) continue;
                float qx = x + (nx - HALF) * spacing, qz = z + (nz - HALF) * spacing;
                float ny = segment(surface, px, heights[at], pz, qx, qz);
                if (!finite(ny)) continue;
                costs[next] = cost; heights[next] = ny; parents[next] = at;
                open.add(new Node(next, cost, cost + 1.15f * (float)Math.hypot(gx - qx, gz - qz)));
            }
        }
        return null;
    }

    private static float[] route(Surface surface, float x, float y, float z, float spacing, int at,
                                 float gx, float gz, int[] parents, float[] heights) {
        int count = 1;
        for (int i = at; i != START; i = parents[i]) count++;
        int[] chain = new int[count];
        for (int i = count - 2, p = at; i >= 0; i--, p = parents[p]) chain[i] = p;
        chain[count - 1] = -1;
        float[] result = new float[2 * count];
        int size = 0;
        float px = x, py = y, pz = z;
        for (int i = 0; i < count;) {
            int selected = i;
            for (int j = Math.min(i + 4, count - 1); j >= i; j--) {
                int p = chain[j];
                float tx = p < 0 ? gx : x + (p % SIDE - HALF) * spacing;
                float tz = p < 0 ? gz : z + (p / SIDE - HALF) * spacing;
                if (j != i && !finite(segment(surface, px, py, pz, tx, tz))) continue;
                selected = j; px = tx; pz = tz;
                if (p >= 0) py = heights[p];
                break;
            }
            result[size++] = px; result[size++] = pz;
            i = selected + 1;
        }
        return Arrays.copyOf(result, size);
    }

    static long checkDelay(boolean success) { return success ? CHECK_NS : RETRY_NS; }
    static boolean finite(float x) { return !Float.isNaN(x) && !Float.isInfinite(x); }
}
