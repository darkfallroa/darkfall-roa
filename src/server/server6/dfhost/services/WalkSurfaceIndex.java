package dfhost.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


final class WalkSurfaceIndex {
    private static final float CELL = 64f;
    private static final float SNAP_DOWN = .5f;
    private final Map<Long, List<NavMesh>> cells = new HashMap<Long, List<NavMesh>>();
    private final Map<NavMesh, Integer> refs = new HashMap<NavMesh, Integer>();
    private final List<NavMesh> large = new ArrayList<NavMesh>();

    synchronized void retain(NavMesh mesh) {
        if (mesh.name.startsWith("pirate_deck_")) return;
        Integer n = refs.get(mesh);
        refs.put(mesh, n == null ? 1 : n + 1);
        if (n == null) index(mesh, true);
    }

    synchronized void release(NavMesh mesh) {
        Integer n = refs.get(mesh);
        if (n == null) return;
        if (n > 1) refs.put(mesh, n - 1);
        else {
            refs.remove(mesh);
            index(mesh, false);
        }
    }

    private static int cell(float v) { return (int)Math.floor(v / CELL); }
    private static long key(int x, int z) { return ((long)x << 32) | (z & 0xffffffffL); }

    private void index(NavMesh mesh, boolean add) {
        float[] b = mesh.bounds;
        int x0 = cell(b[0]), x1 = cell(b[3]), z0 = cell(b[2]), z1 = cell(b[5]);
        if (((long)x1 - x0 + 1) * ((long)z1 - z0 + 1) > 256) {
            if (add) large.add(mesh); else large.remove(mesh);
            return;
        }
        for (int x = x0; x <= x1; x++) for (int z = z0; z <= z1; z++) {
            long k = key(x, z);
            List<NavMesh> list = cells.get(k);
            if (add) {
                if (list == null) cells.put(k, list = new ArrayList<NavMesh>());
                list.add(mesh);
            } else if (list != null) {
                list.remove(mesh);
                if (list.isEmpty()) cells.remove(k);
            }
        }
    }

    synchronized float floor(float fromX, float y, float fromZ, float toX, float toZ) {
        float best = floor(cells.get(key(cell(toX), cell(toZ))), fromX, y, fromZ, toX, toZ, Float.NaN);
        return large.isEmpty() ? best : floor(large, fromX, y, fromZ, toX, toZ, best);
    }

    private static float floor(List<NavMesh> list, float fromX, float y, float fromZ, float toX, float toZ, float best) {
        if (list == null) return best;
        float top = y + Ground.STEP_UP, length = Ground.STEP_UP + SNAP_DOWN;
        for (NavMesh mesh : list) {
            float[] b = mesh.bounds;
            if (toX < b[0] || toX > b[3] || toZ < b[2] || toZ > b[5] || top < b[1] || y - SNAP_DOWN > b[4]) continue;
            NavMesh.Hit dest = mesh.rayDown(toX, top, toZ, length);
            if (dest == null || (!Float.isNaN(best) && Math.abs(dest.y - y) >= Math.abs(best - y))) continue;
            NavMesh.Hit src = mesh.rayDown(fromX, top, fromZ, length);
            if (src == null || mesh.comp[src.tri] != mesh.comp[dest.tri]) continue;
            NavMesh.Hit mid = mesh.rayDown((fromX + toX) * .5f, top, (fromZ + toZ) * .5f, length);
            if (mid != null && mesh.comp[mid.tri] == mesh.comp[dest.tri]) best = dest.y;
        }
        return best;
    }
}
