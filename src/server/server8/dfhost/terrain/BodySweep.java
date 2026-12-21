package dfhost.terrain;

import java.util.List;
import java.util.Map;

















public final class BodySweep {
    private final StaticWorld w;
    private final Map<String, StaticWorld.LevelState> states;
    private final List<StaticWorld.LevelState> odd;

    private final int[] cIx = new int[64], cIz = new int[64];
    private final boolean[] cSet = new boolean[64];
    private final StaticWorld.LevelState[] cState = new StaticWorld.LevelState[64];
    private StaticWorld.Tile[] tiles = new StaticWorld.Tile[16];
    private int nTiles;
    private StaticWorld.Tile[] fixed;
    private int[] stack = new int[128];
    private final float[] poly = new float[24], tmp = new float[24];

    public float toi, nx, nz;
    public String hitObject;
    public boolean incomplete;
    public long queries, tris, hits, misses;

    @SuppressWarnings("unchecked")
    public BodySweep(StaticWorld w) throws Exception {
        this.w = w;
        java.lang.reflect.Field f = StaticWorld.class.getDeclaredField("states"); f.setAccessible(true);
        states = (Map<String, StaticWorld.LevelState>) f.get(w);
        java.lang.reflect.Field g = StaticWorld.class.getDeclaredField("odd"); g.setAccessible(true);
        odd = (List<StaticWorld.LevelState>) g.get(w);
    }

    private BodySweep(StaticWorld.Tile[] t) { w = null; states = null; odd = null; fixed = t; }


    public static BodySweep forTiles(StaticWorld.Tile... t) { return new BodySweep(t); }

    private StaticWorld.LevelState fullTile(int ix, int iz) {
        int k = ((ix * 31) ^ iz) & 63;
        if (cSet[k] && cIx[k] == ix && cIz[k] == iz) return cState[k];
        Tiles.Level l = w.tiles.levelAt(ix * Tiles.TILE + 512f, iz * Tiles.TILE + 512f);
        StaticWorld.LevelState s = l == null ? null : states.get(l.name);
        if (s != null && !s.fullTile) s = null;
        cSet[k] = true; cIx[k] = ix; cIz[k] = iz; cState[k] = s;
        return s;
    }

    private void addTile(StaticWorld.LevelState s, float x0, float y0, float z0, float x1, float y1, float z1) {
        if (s.empty || s.error != null) return;
        float[] m = s.meta;
        if (m != null && (x1 < m[0] || x0 > m[3] || y1 < m[1] || y0 > m[4] || z1 < m[2] || z0 > m[5])) return;
        StaticWorld.Tile t = s.tile;
        if (t == null) { incomplete = true; return; }
        float[] b = t.bounds;
        if (x1 < b[0] || x0 > b[3] || y1 < b[1] || y0 > b[4] || z1 < b[2] || z0 > b[5]) return;
        for (int i = 0; i < nTiles; i++) if (tiles[i] == t) return;
        appendTile(t);
        s.lastUse = System.nanoTime();
    }

    private void appendTile(StaticWorld.Tile t) {
        if (nTiles == tiles.length) tiles = java.util.Arrays.copyOf(tiles, nTiles * 2);
        tiles[nTiles++] = t;
    }

    private void gather(float x0, float y0, float z0, float x1, float y1, float z1) {
        nTiles = 0; incomplete = false;
        if (fixed != null) { for (StaticWorld.Tile t : fixed) appendTile(t); return; }
        int ix0 = (int) Math.floor((x0 - StaticWorld.EDGE) / Tiles.TILE), ix1 = (int) Math.floor((x1 + StaticWorld.EDGE) / Tiles.TILE);
        int iz0 = (int) Math.floor((z0 - StaticWorld.EDGE) / Tiles.TILE), iz1 = (int) Math.floor((z1 + StaticWorld.EDGE) / Tiles.TILE);
        for (int ix = ix0; ix <= ix1; ix++) for (int iz = iz0; iz <= iz1; iz++) {
            StaticWorld.LevelState s = fullTile(ix, iz);
            if (s != null) addTile(s, x0, y0, z0, x1, y1, z1);
        }
        for (int i = 0, n = odd.size(); i < n; i++) {
            StaticWorld.LevelState s = odd.get(i);
            Tiles.Level l = s.level;
            if (x1 < l.minX - StaticWorld.EDGE || x0 > l.maxX + StaticWorld.EDGE || z1 < l.minZ - StaticWorld.EDGE || z0 > l.maxZ + StaticWorld.EDGE
                    || y1 < l.minY - StaticWorld.EDGE || y0 > l.maxY + StaticWorld.EDGE) continue;
            addTile(s, x0, y0, z0, x1, y1, z1);
        }
        if (incomplete) { misses++; w.prefetch((x0 + x1) * .5f, (y0 + y1) * .5f, (z0 + z1) * .5f, Math.max(x1 - x0, z1 - z0) * .5f + 4f); }
    }






    public boolean sweep(float[] cyl, int nCyl, float px, float py, float pz, float dx, float dz, float floorY0, float wallNy) {
        queries++;
        toi = 2f; nx = 0f; nz = 0f; hitObject = null; incomplete = false;
        float bx0 = Float.MAX_VALUE, by0 = Float.MAX_VALUE, bz0 = Float.MAX_VALUE, bx1 = -Float.MAX_VALUE, by1 = -Float.MAX_VALUE, bz1 = -Float.MAX_VALUE;
        for (int c = 0; c < nCyl; c++) {
            int o = 5 * c;
            float cx = px + cyl[o], cz = pz + cyl[o + 1], r = cyl[o + 2], ya = py + Math.max(cyl[o + 3], floorY0), yb = py + cyl[o + 4];
            if (!(yb > ya)) continue;
            bx0 = Math.min(bx0, Math.min(cx, cx + dx) - r); bx1 = Math.max(bx1, Math.max(cx, cx + dx) + r);
            bz0 = Math.min(bz0, Math.min(cz, cz + dz) - r); bz1 = Math.max(bz1, Math.max(cz, cz + dz) + r);
            by0 = Math.min(by0, ya); by1 = Math.max(by1, yb);
        }
        if (bx0 > bx1) return false;
        gather(bx0, by0, bz0, bx1, by1, bz1);
        for (int ti = 0; ti < nTiles; ti++) sweepTile(tiles[ti], cyl, nCyl, px, py, pz, dx, dz, floorY0, wallNy, bx0, by0, bz0, bx1, by1, bz1);
        for (int ti = 0; ti < nTiles; ti++) tiles[ti] = null;
        if (toi <= 1f) { hits++; return true; }
        return false;
    }






    public boolean sweepLocal(StaticWorld.Tile t, float[] cyl, int nCyl, float px, float py, float pz, float dx, float dz, float floorY0, float wallNy) {
        queries++;
        toi = 2f; nx = 0f; nz = 0f; hitObject = null;
        float bx0 = Float.MAX_VALUE, by0 = Float.MAX_VALUE, bz0 = Float.MAX_VALUE, bx1 = -Float.MAX_VALUE, by1 = -Float.MAX_VALUE, bz1 = -Float.MAX_VALUE;
        for (int c = 0; c < nCyl; c++) {
            int o = 5 * c;
            float cx = px + cyl[o], cz = pz + cyl[o + 1], r = cyl[o + 2], ya = py + Math.max(cyl[o + 3], floorY0), yb = py + cyl[o + 4];
            if (!(yb > ya)) continue;
            bx0 = Math.min(bx0, Math.min(cx, cx + dx) - r); bx1 = Math.max(bx1, Math.max(cx, cx + dx) + r);
            bz0 = Math.min(bz0, Math.min(cz, cz + dz) - r); bz1 = Math.max(bz1, Math.max(cz, cz + dz) + r);
            by0 = Math.min(by0, ya); by1 = Math.max(by1, yb);
        }
        if (bx0 > bx1) return false;
        float[] b = t.bounds;
        if (bx1 < b[0] || bx0 > b[3] || by1 < b[1] || by0 > b[4] || bz1 < b[2] || bz0 > b[5]) return false;
        sweepTile(t, cyl, nCyl, px, py, pz, dx, dz, floorY0, wallNy, bx0, by0, bz0, bx1, by1, bz1);
        if (toi <= 1f) { hits++; return true; }
        return false;
    }

    private void sweepTile(StaticWorld.Tile t, float[] cyl, int nCyl, float px, float py, float pz, float dx, float dz, float floorY0, float wallNy,
                           float bx0, float by0, float bz0, float bx1, float by1, float bz1) {
        float[] nb = t.nb, tv = t.tv;
        int[] nc = t.nc;
        int sp = 0;
        stack[sp++] = 0;
        while (sp > 0) {
            int node = stack[--sp], b = 6 * node;
            if (nb[b] > bx1 || nb[b + 3] < bx0 || nb[b + 1] > by1 || nb[b + 4] < by0 || nb[b + 2] > bz1 || nb[b + 5] < bz0) continue;
            int count = nc[2 * node + 1], first = nc[2 * node];
            if (count == 0) {
                if (sp + 2 > stack.length) stack = java.util.Arrays.copyOf(stack, stack.length * 2);
                stack[sp++] = first + 1; stack[sp++] = first;
                continue;
            }
            for (int tri = first; tri < first + count; tri++) {
                int p = 9 * tri;
                float ax = tv[p], ay = tv[p + 1], az = tv[p + 2], bx = tv[p + 3], by = tv[p + 4], bz = tv[p + 5], qx = tv[p + 6], qy = tv[p + 7], qz = tv[p + 8];
                if (Math.min(ax, Math.min(bx, qx)) > bx1 || Math.max(ax, Math.max(bx, qx)) < bx0 || Math.min(ay, Math.min(by, qy)) > by1 || Math.max(ay, Math.max(by, qy)) < by0
                        || Math.min(az, Math.min(bz, qz)) > bz1 || Math.max(az, Math.max(bz, qz)) < bz0) continue;
                float e1x = bx - ax, e1y = by - ay, e1z = bz - az, e2x = qx - ax, e2y = qy - ay, e2z = qz - az;
                float fx = e1y * e2z - e1z * e2y, fy = e1z * e2x - e1x * e2z, fz = e1x * e2y - e1y * e2x;
                float fl = (float) Math.sqrt(fx * fx + fy * fy + fz * fz);
                if (fl < 1e-9f) continue;
                float ny = fy / fl;
                if (ny > wallNy) continue;
                tris++;
                for (int c = 0; c < nCyl; c++) {
                    int o = 5 * c;
                    float ya = py + Math.max(cyl[o + 3], floorY0), yb = py + cyl[o + 4];
                    if (!(yb > ya)) continue;
                    int n = clip(ax, ay, az, bx, by, bz, qx, qy, qz, ya, yb);
                    if (n == 0) continue;
                    circle(poly, n, px + cyl[o], pz + cyl[o + 1], cyl[o + 2], dx, dz, t, tri);
                }
            }
        }
    }


    private int clip(float ax, float ay, float az, float bx, float by, float bz, float cx, float cy, float cz, float ya, float yb) {

        float[] in = tmp, out = poly;
        in[0] = ax; in[1] = ay; in[2] = az; in[3] = bx; in[4] = by; in[5] = bz; in[6] = cx; in[7] = cy; in[8] = cz;
        int n = clipPlane(in, 3, out, ya, true);
        if (n == 0) return 0;
        n = clipPlane(out, n, in, yb, false);
        if (n == 0) return 0;
        for (int i = 0; i < n; i++) { poly[2 * i] = in[3 * i]; poly[2 * i + 1] = in[3 * i + 2]; }
        return n;
    }

    private static int clipPlane(float[] in, int n, float[] out, float lim, boolean above) {
        int m = 0;
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            float yi = in[3 * i + 1], yj = in[3 * j + 1];
            boolean ii = above ? yi >= lim : yi <= lim, ij = above ? yj >= lim : yj <= lim;
            if (ii) { if (m >= 7) return m; out[3 * m] = in[3 * i]; out[3 * m + 1] = yi; out[3 * m + 2] = in[3 * i + 2]; m++; }
            if (ii != ij) {
                float s = (lim - yi) / (yj - yi);
                if (m >= 7) return m;
                out[3 * m] = in[3 * i] + (in[3 * j] - in[3 * i]) * s; out[3 * m + 1] = lim; out[3 * m + 2] = in[3 * i + 2] + (in[3 * j + 2] - in[3 * i + 2]) * s; m++;
            }
        }
        return m;
    }


    private void circle(float[] pl, int n, float cx, float cz, float r, float dx, float dz, StaticWorld.Tile t, int tri) {

        float best = Float.MAX_VALUE, kx = 0, kz = 0;
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            float x0 = pl[2 * i], z0 = pl[2 * i + 1], x1 = pl[2 * j], z1 = pl[2 * j + 1];
            float ex = x1 - x0, ez = z1 - z0, l2 = ex * ex + ez * ez;
            float s = l2 < 1e-12f ? 0f : ((cx - x0) * ex + (cz - z0) * ez) / l2;
            if (s < 0f) s = 0f; else if (s > 1f) s = 1f;
            float qx = x0 + ex * s, qz = z0 + ez * s, d2 = (cx - qx) * (cx - qx) + (cz - qz) * (cz - qz);
            if (d2 < best) { best = d2; kx = qx; kz = qz; }
        }
        float r2 = r * r;
        if (n >= 3 && inside(pl, n, cx, cz)) return;
        if (best < r2) {

            float ox = cx - kx, oz = cz - kz, ol = (float) Math.sqrt(ox * ox + oz * oz);
            if (ol < 1e-5f) return;
            ox /= ol; oz /= ol;
            if (dx * ox + dz * oz < 0f && 0f < toi) { toi = 0f; nx = ox; nz = oz; hitObject = t.names[t.tobj[tri]]; }
            return;
        }
        float dl2 = dx * dx + dz * dz;
        if (dl2 < 1e-12f) return;

        float first = toi;
        float hx = 0, hz = 0;
        boolean hit = false;
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            float x0 = pl[2 * i], z0 = pl[2 * i + 1], x1 = pl[2 * j], z1 = pl[2 * j + 1];

            float t0 = rayCircle(cx, cz, dx, dz, dl2, x0, z0, r2);
            if (t0 >= 0f && t0 < first) {
                float px = cx + dx * t0, pz = cz + dz * t0;
                first = t0; hx = px - x0; hz = pz - z0; hit = true;
            }
            float ex = x1 - x0, ez = z1 - z0, el = (float) Math.sqrt(ex * ex + ez * ez);
            if (el < 1e-6f) continue;
            float mx = -ez / el, mz = ex / el;
            float dn = dx * mx + dz * mz, cn = (cx - x0) * mx + (cz - z0) * mz;
            if (cn < 0f) { mx = -mx; mz = -mz; dn = -dn; cn = -cn; }
            if (dn >= 0f) continue;
            float tl = (cn - r) / -dn;
            if (tl < 0f || tl >= first) continue;
            float px = cx + dx * tl, pz = cz + dz * tl;
            float s = ((px - x0) * ex + (pz - z0) * ez) / (el * el);
            if (s < 0f || s > 1f) continue;
            first = tl; hx = mx; hz = mz; hit = true;
        }
        if (!hit || first > 1f) return;
        float hl = (float) Math.sqrt(hx * hx + hz * hz);
        if (hl < 1e-6f) return;
        toi = first; nx = hx / hl; nz = hz / hl; hitObject = t.names[t.tobj[tri]];
    }


    static boolean inside(float[] pl, int n, float x, float z) {
        int pos = 0, neg = 0;
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            float c = (pl[2 * j] - pl[2 * i]) * (z - pl[2 * i + 1]) - (pl[2 * j + 1] - pl[2 * i + 1]) * (x - pl[2 * i]);
            if (c > 1e-6f) pos++; else if (c < -1e-6f) neg++;
            if (pos > 0 && neg > 0) return false;
        }
        return pos > 0 || neg > 0 ? (pos == 0 || neg == 0) && (pos + neg >= 3) : false;
    }


    public static float rayCircle(float cx, float cz, float dx, float dz, float d2, float qx, float qz, float r2) {
        float ox = cx - qx, oz = cz - qz;
        float b = ox * dx + oz * dz, c = ox * ox + oz * oz - r2;
        if (c <= 0f) return -1f;
        if (b >= 0f) return -1f;
        float disc = b * b - d2 * c;
        if (disc < 0f) return -1f;
        return (-b - (float) Math.sqrt(disc)) / d2;
    }

    public String report() {
        return "body sweep: queries=" + queries + " hits=" + hits + " triangles tested=" + tris + " levels not loaded=" + misses;
    }
}
