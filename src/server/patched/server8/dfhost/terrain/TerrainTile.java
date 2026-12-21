package dfhost.terrain;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;












public final class TerrainTile {
    public static final float CELL = 4f;

    public final Tiles.Level level;
    public final float ox, oz;
    public final List<String> pieces = new ArrayList<String>();
    public final List<String> skipped = new ArrayList<String>();
    public int terrainTris;
    public float terrainMinY, terrainMaxY;

    private final Grid solid, liquid;


    static final class Grid {
        float[] v = new float[0];
        int[] idx = new int[0];
        float[] ny = new float[0];
        float minX, minZ;
        int nx, nz;
        int[] cellStart, cellTris;
        int tris() { return idx.length / 3; }

        void add(MeshFiles.Soup s, int[] only, float dx, float dz) {
            int nv0 = v.length / 3;
            float[] nv = new float[v.length + s.v.length];
            System.arraycopy(v, 0, nv, 0, v.length);
            for (int i = 0; i < s.v.length; i += 3) {
                nv[v.length + i] = s.v[i] + dx;
                nv[v.length + i + 1] = s.v[i + 1];
                nv[v.length + i + 2] = s.v[i + 2] + dz;
            }
            v = nv;
            int[] ni;
            if (only == null) {
                ni = new int[idx.length + s.idx.length];
                System.arraycopy(idx, 0, ni, 0, idx.length);
                for (int i = 0; i < s.idx.length; i++) ni[idx.length + i] = s.idx[i] + nv0;
            } else {
                ni = new int[idx.length + 3 * only.length];
                System.arraycopy(idx, 0, ni, 0, idx.length);
                int p = idx.length;
                for (int t : only) {
                    if (3 * t + 2 >= s.idx.length) continue;
                    ni[p++] = s.idx[3 * t] + nv0; ni[p++] = s.idx[3 * t + 1] + nv0; ni[p++] = s.idx[3 * t + 2] + nv0;
                }
                if (p < ni.length) { int[] c = new int[p]; System.arraycopy(ni, 0, c, 0, p); ni = c; }
            }
            idx = ni;


            float[] nn = new float[ni.length / 3];
            System.arraycopy(ny, 0, nn, 0, ny.length);
            for (int t = ny.length; t < nn.length; t++) {
                int a = ni[3 * t], b = ni[3 * t + 1], c = ni[3 * t + 2];
                float ux = v[3 * b] - v[3 * a], uy = v[3 * b + 1] - v[3 * a + 1], uz = v[3 * b + 2] - v[3 * a + 2];
                float wx = v[3 * c] - v[3 * a], wy = v[3 * c + 1] - v[3 * a + 1], wz = v[3 * c + 2] - v[3 * a + 2];
                float nx = uy * wz - uz * wy, nyy = uz * wx - ux * wz, nz = ux * wy - uy * wx;
                float len = (float) Math.sqrt(nx * nx + nyy * nyy + nz * nz);
                float fy = len == 0 ? 0 : nyy / len;
                if (s.n != null) {
                    float vn = s.n[3 * (a - nv0) + 1] + s.n[3 * (b - nv0) + 1] + s.n[3 * (c - nv0) + 1];
                    if (vn * fy < 0) fy = -fy;
                }
                nn[t] = fy;
            }
            ny = nn;
        }

        void build(float minX, float maxX, float minZ, float maxZ) {
            this.minX = minX; this.minZ = minZ;
            nx = Math.max(1, (int) Math.ceil((maxX - minX) / CELL) + 1);
            nz = Math.max(1, (int) Math.ceil((maxZ - minZ) / CELL) + 1);
            int t = tris();
            int[] count = new int[nx * nz + 1];
            int[] c0 = new int[t], c1 = new int[t], r0 = new int[t], r1 = new int[t];
            for (int i = 0; i < t; i++) {
                float ax = v[3 * idx[3 * i]], az = v[3 * idx[3 * i] + 2];
                float bx = v[3 * idx[3 * i + 1]], bz = v[3 * idx[3 * i + 1] + 2];
                float cx = v[3 * idx[3 * i + 2]], cz = v[3 * idx[3 * i + 2] + 2];
                c0[i] = clamp((int) Math.floor((Math.min(ax, Math.min(bx, cx)) - minX) / CELL), nx);
                c1[i] = clamp((int) Math.floor((Math.max(ax, Math.max(bx, cx)) - minX) / CELL), nx);
                r0[i] = clamp((int) Math.floor((Math.min(az, Math.min(bz, cz)) - minZ) / CELL), nz);
                r1[i] = clamp((int) Math.floor((Math.max(az, Math.max(bz, cz)) - minZ) / CELL), nz);
                for (int r = r0[i]; r <= r1[i]; r++) for (int c = c0[i]; c <= c1[i]; c++) count[r * nx + c + 1]++;
            }
            for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
            cellStart = count;
            cellTris = new int[count[count.length - 1]];
            int[] fill = new int[nx * nz];
            for (int i = 0; i < t; i++) {
                for (int r = r0[i]; r <= r1[i]; r++) for (int c = c0[i]; c <= c1[i]; c++) {
                    int cell = r * nx + c;
                    cellTris[cellStart[cell] + fill[cell]++] = i;
                }
            }
        }

        private static int clamp(int i, int n) { return i < 0 ? 0 : i >= n ? n - 1 : i; }

        float minY = Float.NaN, maxY = Float.NaN;






        float ray(float ox, float oy, float oz, float dx, float dy, float dz, float minT, float maxT, float[] out) {
            if (cellStart == null || tris() == 0) return Float.NaN;
            if (Float.isNaN(minY)) {
                float lo = Float.MAX_VALUE, hi = -Float.MAX_VALUE;
                for (int i = 1; i < v.length; i += 3) { lo = Math.min(lo, v[i]); hi = Math.max(hi, v[i]); }
                minY = lo; maxY = hi;
            }
            float y0 = oy + dy * minT, y1 = oy + dy * maxT;
            if (Math.max(y0, y1) < minY - 0.01f || Math.min(y0, y1) > maxY + 0.01f) return Float.NaN;
            float best = maxT;
            boolean hit = false;

            float sx = ox + dx * minT, sz = oz + dz * minT;
            int c = (int) Math.floor((sx - minX) / CELL), r = (int) Math.floor((sz - minZ) / CELL);
            int stepC = dx > 0 ? 1 : -1, stepR = dz > 0 ? 1 : -1;
            float tdc = Math.abs(dx) < 1e-9f ? Float.MAX_VALUE : CELL / Math.abs(dx);
            float tdr = Math.abs(dz) < 1e-9f ? Float.MAX_VALUE : CELL / Math.abs(dz);
            float tc = Math.abs(dx) < 1e-9f ? Float.MAX_VALUE : minT + ((dx > 0 ? (minX + (c + 1) * CELL) - sx : sx - (minX + c * CELL)) / Math.abs(dx));
            float tr = Math.abs(dz) < 1e-9f ? Float.MAX_VALUE : minT + ((dz > 0 ? (minZ + (r + 1) * CELL) - sz : sz - (minZ + r * CELL)) / Math.abs(dz));
            float tEnter = minT;
            for (int guard = 0; guard < 100000; guard++) {
                if (tEnter > best) break;
                if (c >= 0 && c < nx && r >= 0 && r < nz) {
                    int cell = r * nx + c;
                    for (int i = cellStart[cell]; i < cellStart[cell + 1]; i++) {
                        int t = cellTris[i];
                        int a = 3 * idx[3 * t], b = 3 * idx[3 * t + 1], cc = 3 * idx[3 * t + 2];
                        float ax = v[a], ay = v[a + 1], az = v[a + 2];
                        float e1x = v[b] - ax, e1y = v[b + 1] - ay, e1z = v[b + 2] - az;
                        float e2x = v[cc] - ax, e2y = v[cc + 1] - ay, e2z = v[cc + 2] - az;
                        float px = dy * e2z - dz * e2y, py = dz * e2x - dx * e2z, pz = dx * e2y - dy * e2x;
                        float det = e1x * px + e1y * py + e1z * pz;
                        if (det > -1e-5f && det < 1e-5f) continue;
                        float inv = 1f / det;
                        float qx0 = ox - ax, qy0 = oy - ay, qz0 = oz - az;
                        float u = (qx0 * px + qy0 * py + qz0 * pz) * inv;
                        if (u < 0f || u > 1f) continue;
                        float qx = qy0 * e1z - qz0 * e1y, qy = qz0 * e1x - qx0 * e1z, qz = qx0 * e1y - qy0 * e1x;
                        float w = (dx * qx + dy * qy + dz * qz) * inv;
                        if (w < 0f || u + w > 1f) continue;
                        float tt = (e2x * qx + e2y * qy + e2z * qz) * inv;
                        if (!(tt > minT) || tt >= best) continue;
                        float nx_ = e1y * e2z - e1z * e2y, ny_ = e1z * e2x - e1x * e2z, nz_ = e1x * e2y - e1y * e2x;
                        float nl = (float) Math.sqrt(nx_ * nx_ + ny_ * ny_ + nz_ * nz_);
                        if (nl < 1e-12f) continue;
                        nx_ /= nl; ny_ /= nl; nz_ /= nl;
                        if (nx_ * dx + ny_ * dy + nz_ * dz > 0f) { nx_ = -nx_; ny_ = -ny_; nz_ = -nz_; }
                        best = tt; hit = true;
                        out[0] = nx_; out[1] = ny_; out[2] = nz_;
                    }
                }
                if (tc >= maxT && tr >= maxT) break;
                if (tc < tr) { tEnter = tc; tc += tdc; c += stepC; } else { tEnter = tr; tr += tdr; r += stepR; }
                if ((stepC > 0 ? c >= nx : c < 0) && (stepR > 0 ? r >= nz : r < 0)) break;
            }
            return hit ? best : Float.NaN;
        }


        int heights(float x, float z, float[] out, int n, float minNy) {
            if (cellStart == null) return n;
            int c = (int) Math.floor((x - minX) / CELL), r = (int) Math.floor((z - minZ) / CELL);
            if (c < 0 || c >= nx || r < 0 || r >= nz) return n;
            int cell = r * nx + c;
            for (int i = cellStart[cell]; i < cellStart[cell + 1]; i++) {
                int t = cellTris[i];
                if (ny[t] < minNy) continue;
                float h = heightAt(t, x, z);
                if (!Float.isNaN(h)) { if (n < out.length) out[n++] = h; }
            }
            return n;
        }

        float heightAt(int t, float x, float z) {
            int a = idx[3 * t], b = idx[3 * t + 1], c = idx[3 * t + 2];
            double ax = v[3 * a], az = v[3 * a + 2], bx = v[3 * b], bz = v[3 * b + 2], cx = v[3 * c], cz = v[3 * c + 2];
            double d = (bz - cz) * (ax - cx) + (cx - bx) * (az - cz);
            if (Math.abs(d) < 1e-9) return Float.NaN;
            double l1 = ((bz - cz) * (x - cx) + (cx - bx) * (z - cz)) / d;
            double l2 = ((cz - az) * (x - cx) + (ax - cx) * (z - cz)) / d;
            double l3 = 1 - l1 - l2;
            final double e = -1e-6;
            if (l1 < e || l2 < e || l3 < e) return Float.NaN;
            return (float) (l1 * v[3 * a + 1] + l2 * v[3 * b + 1] + l3 * v[3 * c + 1]);
        }
    }


    public final boolean dungeon;
    public int placedObjects, placedTris, placedLiquidTris;
    public String placedNote = "";
    private final java.util.Set<String> pieceNames = new java.util.HashSet<String>();

    TerrainTile(Tiles tiles, Tiles.Level level, boolean withPieces) throws IOException { this(tiles, level, withPieces, null, false); }






    TerrainTile(Tiles tiles, Tiles.Level level, boolean withPieces, LevelObjects placed, boolean placedEverywhere) throws IOException {
        this.level = level;
        this.ox = level.centreX();
        this.oz = level.centreZ();
        solid = new Grid();
        liquid = new Grid();
        File ter = tiles.terrainFile(level);
        dungeon = ter == null;
        if (!dungeon) {
            MeshFiles.Soup t = MeshFiles.readTer(ter);
            terrainTris = t.tris();
            terrainMinY = t.minY();
            terrainMaxY = t.maxY();
            solid.add(t, null, ox, oz);
            if (withPieces) {
                loadPieces(tiles);
                File ocean = new File(tiles.root, "xml/dfuw/surface_" + level.name).isDirectory() ? null :
                        tiles.terrainAsset(level, "collision/ocean/" + level.name + ".sfm");
                if (ocean != null) {
                    liquid.add(MeshFiles.readSfm(ocean), null, ox, oz);
                    pieceNames.add("water_level_textured");
                    pieces.add("stock ocean [liquid]");
                }
            }
        } else {
            terrainMinY = level.minY;
            terrainMaxY = level.maxY;
        }
        if (placed != null && (dungeon || placedEverywhere)) loadPlaced(placed, level, false);
        Tiles.Level overlay = withPieces ? tiles.waterOverlay(level) : null;
        if (placed != null && overlay != null) loadPlaced(placed, overlay, true);
        if (withPieces && overlay == null && !pieceNames.contains("water_level_textured")
                && level.name.matches("[a-z]{1,2}\\d{2}")
                && !new File(tiles.root, "xml/dfuw/surface_" + level.name).isDirectory())
            loadStockOcean(tiles);
        if (dungeon && solid.tris() == 0 && liquid.tris() == 0) throw new IOException("level " + level.name + " has no placed collision geometry" + placedNote);
        float pad = 8f;
        float x0 = level.minX, x1 = level.maxX, z0 = level.minZ, z1 = level.maxZ;
        if (dungeon) {

            for (Grid g : new Grid[] { solid, liquid }) for (int i = 0; i < g.v.length; i += 3) { x0 = Math.min(x0, g.v[i]); x1 = Math.max(x1, g.v[i]); z0 = Math.min(z0, g.v[i + 2]); z1 = Math.max(z1, g.v[i + 2]); }
        }
        solid.build(x0 - pad, x1 + pad, z0 - pad, z1 + pad);
        liquid.build(x0 - pad, x1 + pad, z0 - pad, z1 + pad);
    }



    private void loadStockOcean(Tiles tiles) throws IOException {
        File file = new File(tiles.root, "level/" + level.file);
        if (!file.isFile()) return;
        for (LevelObjects.Placed p : LevelObjects.readLvl(file).objects) {
            if (p.rx != 0f || p.ry != 0f || p.rz != 0f) continue;
            boolean water = stockOceanModel(p, 75079, "water_level_textured");
            boolean bed = dungeon && stockOceanModel(p, 75077, "underwater_tile_01");
            if (!water && !bed) continue;
            String model = water ? "water_level_textured" : "underwater_tile_01";
            File mesh = new File(tiles.root, "mesh/" + model + ".sfm");
            if (!mesh.isFile()) continue;
            MeshFiles.Soup soup = MeshFiles.readSfm(mesh);
            for (int i = 1; i < soup.v.length; i += 3) soup.v[i] += p.y;
            (water ? liquid : solid).add(soup, null, p.x, p.z);
            pieces.add(model + (water ? " [liquid]" : " [solid]"));
            if (bed) {
                terrainTris = soup.tris();
                terrainMinY = soup.minY();
                terrainMaxY = soup.maxY();
            }
        }
    }

    private static boolean stockOceanModel(LevelObjects.Placed p, int type, String model) {
        return p.embeddedPath != null ? ("terrain/" + model + ".xml").equalsIgnoreCase(p.embeddedPath)
                : p.typeId == type;
    }


    private void loadPlaced(LevelObjects lo, Tiles.Level source, boolean liquidOnly) {
        LevelObjects.Lvl lv = lo.level(source);
        if (lv == null) { placedNote += " (no level/" + source.file + ")"; return; }
        lo.resolve(java.util.Collections.singletonList(lv));
        LevelObjects.GeometryStats st = new LevelObjects.GeometryStats();
        List<LevelObjects.PlacedSoup> gs = lo.geometry(lv, pieceNames, st);
        for (LevelObjects.PlacedSoup ps : gs) {
            if (liquidOnly && !ps.liquid) continue;
            (ps.liquid ? liquid : solid).add(ps.soup, null, 0f, 0f);
            placedObjects++;
            placedTris += ps.soup.tris();
            if (ps.liquid) placedLiquidTris += ps.soup.tris();
        }
        if (dungeon && solid.tris() > 0) {
            terrainMinY = Float.MAX_VALUE; terrainMaxY = -Float.MAX_VALUE;
            for (int i = 1; i < solid.v.length; i += 3) { terrainMinY = Math.min(terrainMinY, solid.v[i]); terrainMaxY = Math.max(terrainMaxY, solid.v[i]); }
        }
        placedNote += String.format(Locale.ROOT, " placed: %d objects, %d resolved, %d with collision, %d added, %d tris%s", st.objects, st.resolved, st.usable, st.placed, st.tris,
                st.missing.isEmpty() ? "" : ", missing schemes " + st.missing.subList(0, Math.min(5, st.missing.size())));
    }

    static boolean isLiquidName(String n) {
        n = n.toLowerCase(Locale.ROOT);
        String[] keys = { "water", "lake", "river", "swamp", "pond", "moat", "lava", "tar_", "_tar", "acid", "sea", "ocean", "liquid", "stream" };
        for (String k : keys) if (n.contains(k)) return true;
        return false;
    }

    private void loadPieces(Tiles tiles) {
        File dir = new File(tiles.root, "collision/partial");
        String[] names = dir.list();
        if (names == null) return;
        String p1 = level.name + "_", p2 = "terrain_" + level.name + "_";
        java.util.Set<String> done = new java.util.HashSet<String>();
        java.util.Arrays.sort(names);
        for (String n : names) {
            String ln = n.toLowerCase(Locale.ROOT);
            if (!ln.endsWith(".static.sfaabbtreecollisionscheme.sfc")) continue;
            if (!(ln.startsWith(p1) || ln.startsWith(p2))) continue;
            String base = n.substring(0, n.length() - ".static.sfaabbtreecollisionscheme.sfc".length());
            if (base.toLowerCase(Locale.ROOT).endsWith(".sfm")) base = base.substring(0, base.length() - 4);
            if (!done.add(base.toLowerCase(Locale.ROOT))) continue;
            pieceNames.add(base.toLowerCase(Locale.ROOT));
            try {
                MeshFiles.Collision c = MeshFiles.readCollision(new File(dir, n));
                MeshFiles.Soup s;
                int[] only = null;
                if (c.own != null) {
                    s = c.own;
                } else {
                    File sfm = new File(tiles.root, "mesh/" + base + ".sfm");
                    if (!sfm.isFile()) { skipped.add(n + ": no mesh/" + base + ".sfm"); continue; }
                    s = MeshFiles.readSfm(sfm);
                    only = c.items;
                }
                float minY = s.minY(), maxY = s.maxY();

                if (maxY < terrainMinY - 40f || minY > terrainMaxY + 60f || s.minX() < -520f || s.maxX() > 520f || s.minZ() < -520f || s.maxZ() > 520f) {
                    skipped.add(n + String.format(Locale.ROOT, ": object-local frame (y %.1f..%.1f, terrain %.1f..%.1f)", minY, maxY, terrainMinY, terrainMaxY));
                    continue;
                }
                boolean liq = isLiquidName(base);
                (liq ? liquid : solid).add(s, only, ox, oz);
                pieces.add(base + (liq ? " [liquid]" : " [solid]") + " tris=" + (only == null ? s.tris() : only.length));
            } catch (IOException e) {
                skipped.add(n + ": " + e.getMessage());
            }
        }
    }


    public float ray(float ox, float oy, float oz, float dx, float dy, float dz, float minT, float maxT, boolean liquidSurfaces, float[] n) {
        return (liquidSurfaces ? liquid : solid).ray(ox, oy, oz, dx, dy, dz, minT, maxT, n);
    }

    public int solidTris() { return solid.tris(); }
    public int liquidTris() { return liquid.tris(); }


    public static final float GROUND_MIN_NY = 0.05f;


    public float heightAt(float x, float z) {
        float[] tmp = new float[16];
        int n = solid.heights(x, z, tmp, 0, GROUND_MIN_NY);
        float best = Float.NaN;
        for (int i = 0; i < n; i++) if (Float.isNaN(best) || tmp[i] > best) best = tmp[i];
        return best;
    }


    public int solidSurfaces(float x, float z, float[] out) { return solidSurfaces(x, z, out, GROUND_MIN_NY); }


    public int solidSurfaces(float x, float z, float[] out, float minNy) {
        int n = solid.heights(x, z, out, 0, minNy);
        return sortDesc(out, dedupe(out, n));
    }





    public int allSurfaces(float x, float z, float[] out) {
        int n = solid.heights(x, z, out, 0, -2f);
        return sortDesc(out, dedupe(out, n));
    }


    public int liquidSurfaces(float x, float z, float[] out) {
        int n = liquid.heights(x, z, out, 0, -1f);
        return sortDesc(out, dedupe(out, n));
    }

    private static int dedupe(float[] a, int n) {

        int m = 0;
        for (int i = 0; i < n; i++) {
            boolean dup = false;
            for (int j = 0; j < m; j++) if (Math.abs(a[j] - a[i]) < 1e-3f) { dup = true; break; }
            if (!dup) a[m++] = a[i];
        }
        return m;
    }

    private static int sortDesc(float[] a, int n) {
        for (int i = 1; i < n; i++) {
            float x = a[i]; int j = i - 1;
            while (j >= 0 && a[j] < x) { a[j + 1] = a[j]; j--; }
            a[j + 1] = x;
        }
        return n;
    }
}
