package dfhost.services;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import spenefett.util.SFVector2;
import spenefett.util.SFVector3;




















final class AIService {
    private final NativeServices s;

    private final Map<Integer, NavMesh> loaded = new HashMap<Integer, NavMesh>();
    final WalkSurfaceIndex walkSurfaces = new WalkSurfaceIndex();

    private final Map<String, NavMesh> cache = new HashMap<String, NavMesh>();
    private int nextHandle = 0;
    private final Random rnd = new Random(1048);


    int nPointsReq, nPointsEmpty, nPointsTotal, nInside, nOutside, nPathReady, nPathNoSource, nPathNoDest, nPathNoConn, nRandReady, nRandFail;
    private int logPoints, logPaths, logInside;
    static final int LOG_POINTS = Integer.getInteger("dfhost.services.logNavPoints", 200);
    static final int LOG_PATHS = Integer.getInteger("dfhost.services.logNavPaths", 60);

    AIService(NativeServices s) { this.s = s; }

    synchronized int loadedCount() { return loaded.size(); }
    synchronized void loadAuthoringMesh(File file){if(parse(file)==null)throw new IllegalArgumentException("Generated navigation file is invalid");}


    synchronized String[] authoringGround(float x, float y, float z) {
        String[] best=null;float distance=Float.MAX_VALUE;
        for(NavMesh mesh:cache.values()) {
            if(mesh==null)continue;
            NavMesh.Hit hit=mesh.locate(x,y,z,0);
            if(hit==null && mesh.name.startsWith("worldedit_")){

                hit=mesh.rayDown(x,y+15,z,30);
                if(hit==null){NavMesh.Hit nearby=mesh.nearest(x,y,z,15);if(nearby!=null && Math.hypot(nearby.x-x,nearby.z-z)<=3)hit=nearby;}
            }
            if(hit!=null && Math.abs(hit.y-y)<distance){distance=Math.abs(hit.y-y);best=new String[]{mesh.name,Float.toString(hit.y),Float.toString(hit.x),Float.toString(hit.z)};}
        }
        return best;
    }






    synchronized String navMeshNameAt(float x, float y, float z, float maxDist) {
        String best = null;
        float bestD2 = Float.MAX_VALUE;
        for (NavMesh m : cache.values()) {
            if (m == null) continue;
            NavMesh.Hit h = m.locate(x, y, z, 3);
            if (h == null) continue;
            float dx = h.x - x, dy = h.y - y, dz = h.z - z, d2 = dx * dx + dy * dy + dz * dz;
            if (d2 < bestD2) { bestD2 = d2; best = m.name; }
        }
        if (best != null) return best;
        bestD2 = maxDist * maxDist;
        for (NavMesh m : cache.values()) {
            if (m == null) continue;
            float dx = Math.max(0, Math.max(m.bounds[0] - x, x - m.bounds[3]));
            float dy = Math.max(0, Math.max(m.bounds[1] - y, y - m.bounds[4]));
            float dz = Math.max(0, Math.max(m.bounds[2] - z, z - m.bounds[5]));
            float d2 = dx * dx + dy * dy + dz * dz;
            if (d2 < bestD2) { bestD2 = d2; best = m.name; }
        }
        return best;
    }

    synchronized String navStats() {
        return String.format("navmesh queries: spawn-point requests=%d (empty=%d, points=%d) | inside=%d outside=%d"
                + " | nav paths ready=%d noSource=%d noDest=%d noConnection=%d | random paths ready=%d failed=%d | meshes parsed=%d"
                + " | native path shape=%s",
                nPointsReq, nPointsEmpty, nPointsTotal, nInside, nOutside, nPathReady, nPathNoSource, nPathNoDest, nPathNoConn,
                nRandReady, nRandFail, cache.size(), NavMesh.NATIVE_SHAPE);
    }

    boolean handle(Object req, NativeServices.Stat st) {
        int type = Refl.getInt(req, "ia");
        switch (type) {
            case 7: loadNavMesh(req, st); return true;
            case 8: unloadNavMesh(req, st); return true;
            case 6: randomPoints(req, st); return true;
            case 4: navPath(req, st, false); return true;
            case 5: navPath(req, st, true); return true;
            case 1: pointInNavMesh(req, st); return true;
            case 2: case 3: generate(req, st); return true;
            case 9: st.ignored++; return true;
            default:
                st.unknown++;
                s.unknown(req, "SFAIModule::handleAIRequests: Unknown AI request type " + type);
                return true;
        }
    }

    private Object response(String cls, Object req) {
        Object r = Refl.newInstance(cls);
        Refl.set(r, "ada", Refl.getOr(req, "ada", null));
        Refl.set(r, "pt", Refl.getOr(req, "GUID", null));
        return r;
    }

    private void send(Object r, NativeServices.Stat st) {
        if (Refl.getInt(r, "cW") != NativeServices.SF_OK) st.failed++;
        st.answered++;
        s.sendAI(r);
    }

    private synchronized NavMesh mesh(int handle) {
        NavMesh m = loaded.get(handle);
        if (m != null && m.name.startsWith("pirate_deck_")) {
            NavMesh c = PirateDecks.mesh(m.name);
            if (c != null) return c;
        }
        return m;
    }

    private synchronized NavMesh parse(File f) {
        String key = f.getAbsolutePath();
        if (cache.containsKey(key)) return cache.get(key);
        NavMesh m = null;
        try {
            long t0 = System.nanoTime();
            m = NavMesh.load(f);
            NativeServices.log(String.format("services: navmesh %s parsed: %d triangles, %d vertices, %d tree nodes, %d component(s), bbox x %.1f..%.1f y %.1f..%.1f z %.1f..%.1f (%.1f ms)",
                    f.getName(), m.triCount, m.vertCount, m.nodeCount, m.compSize.length, m.bounds[0], m.bounds[3], m.bounds[1], m.bounds[4],
                    m.bounds[2], m.bounds[5], (System.nanoTime() - t0) / 1e6));
        } catch (IOException e) {
            NativeServices.log("services: navmesh " + f + " rejected: " + e.getMessage());
        }
        cache.put(key, m);
        return m;
    }

    private static String fmt(SFVector3 p) {
        return p == null ? "null" : String.format("(%.1f, %.1f, %.1f)", p.x, p.y, p.z);
    }

    private static float[] arr(SFVector3 p) { return new float[] { p.x, p.y, p.z }; }








    private void loadNavMesh(Object req, NativeServices.Stat st) {
        String name = Refl.getStr(req, "FileName");
        boolean deck = name != null && name.startsWith("pirate_deck_");
        File f = deck ? null : s.data.navMesh(name);
        NavMesh m = deck ? PirateDecks.mesh(name) : f == null ? null : parse(f);
        Object r = response("cso", req);
        Refl.set(r, "FileName", name);
        if (m != null) {
            int h;
            synchronized (this) { h = ++nextHandle; loaded.put(h, m); walkSurfaces.retain(m); }
            Refl.set(r, "cW", NativeServices.SF_OK);
            Refl.set(r, "cLE", h);
            Refl.set(r, "dYQ", f == null ? 4096 : (int) Math.min(Integer.MAX_VALUE, f.length()));
            if (Refl.getBool(req, "hRB")) {
                SFVector3[] vs = new SFVector3[m.vertCount];
                for (int i = 0; i < vs.length; i++) vs[i] = new SFVector3(m.v[3 * i], m.v[3 * i + 1], m.v[3 * i + 2]);
                Refl.set(r, "dYP", m.idx.clone());
                Refl.set(r, "dYR", vs);
            }
        } else {
            Refl.set(r, "cW", NativeServices.SF_NOT_FOUND);
            Refl.set(r, "cLE", -1);
            Refl.set(r, "dYQ", 0);
        }
        send(r, st);
    }



    private void unloadNavMesh(Object req, NativeServices.Stat st) {
        int h = Refl.getInt(req, "cLE");
        boolean removed;
        synchronized (this) {
            NavMesh m = loaded.remove(h);
            removed = m != null;
            if (removed) walkSurfaces.release(m);
        }
        Object r = response("hei", req);
        Refl.set(r, "cLE", h);
        Refl.set(r, "fm", removed);
        Refl.set(r, "cW", NativeServices.SF_OK);
        send(r, st);
    }









    private void randomPoints(Object req, NativeServices.Stat st) {
        int h = Refl.getInt(req, "etE");
        NavMesh m = mesh(h);
        Object r = response("gnc", req);
        SFVector3[] pts = new SFVector3[0];
        SFVector3 c = (SFVector3) Refl.getOr(req, "Position", null);
        int n = Math.min(Math.max(Refl.getInt(req, "etD"), 0), 400);
        float radius = Refl.getFloat(req, "Radius");
        if (m == null) {
            Refl.set(r, "cW", NativeServices.SF_NOT_FOUND);
        } else {
            Refl.set(r, "cW", NativeServices.SF_OK);
            if (c != null) {
                float[][] q;
                synchronized (this) { q = m.randomPoints(c.x, c.y, c.z, radius, n, rnd); }
                pts = new SFVector3[q.length];
                for (int i = 0; i < q.length; i++) pts[i] = new SFVector3(q[i][0], q[i][1], q[i][2]);
                if (pts.length == 0 && NativeServices.APPROX_SPAWN_POINTS && n > 0 && radius > 0) {
                    pts = new SFVector3[n];
                    for (int i = 0; i < n; i++) {
                        double a = rnd.nextDouble() * Math.PI * 2, d = Math.sqrt(rnd.nextDouble()) * radius;
                        pts[i] = new SFVector3((float) (c.x + Math.cos(a) * d), c.y, (float) (c.z + Math.sin(a) * d));
                    }
                }
            }
            synchronized (this) {
                nPointsReq++;
                nPointsTotal += pts.length;
                if (pts.length == 0) nPointsEmpty++;
                if (logPoints++ < LOG_POINTS) {
                    float maxD = 0;
                    for (SFVector3 p : pts) maxD = Math.max(maxD, (float) Math.hypot(p.x - c.x, p.z - c.z));
                    NativeServices.log(String.format("services: navmesh spawn points %s handle=%d for %s centre=%s radius=%.0f count=%d -> %d points (max %.1f m from centre)%s",
                            m.name, h, Refl.getOr(req, "ada", null), fmt(c), radius, n, pts.length, maxD,
                            pts.length > 0 ? ", first " + fmt(pts[0]) : ""));
                }
            }
        }
        Refl.set(r, "hup", pts);
        if (m != null) s.probe.noteSpawnPoints(Refl.getOr(req, "ada", null), pts);
        if (m != null) AiProbe.noteSpawnpoint(Refl.getOr(req, "ada", null));
        send(r, st);
    }










    private void navPath(Object req, NativeServices.Stat st, boolean random) {
        int h = Refl.getInt(req, "cLE");
        NavMesh m = mesh(h);
        Object r = response(random ? "cxz" : "dvg", req);
        Refl.set(r, "egy", -1);
        Refl.set(r, "egz", -1);
        Refl.set(r, "egA", new SFVector2[0]);
        if (m == null) {
            Refl.set(r, "cW", NativeServices.SF_NOT_FOUND);
            send(r, st);
            return;
        }
        Refl.set(r, "cW", NativeServices.SF_OK);
        SFVector3 from = (SFVector3) Refl.getOr(req, "cLC", null);
        SFVector3 to = random ? null : (SFVector3) Refl.getOr(req, "cLF", null);
        NavMesh.PathResult p = null;
        long t0 = System.nanoTime();
        if (from != null && (random || to != null)) {
            synchronized (this) {
                p = random ? m.randomPath(arr(from), Refl.getBool(req, "hfF"), rnd)
                           : m.path(arr(from), arr(to), Refl.getBool(req, "cLB"), rnd);
            }
        }
        if (p != null) {
            Refl.set(r, "egz", p.src);
            Refl.set(r, "egy", p.dst);
            SFVector2[] way = new SFVector2[p.points()];
            for (int i = 0; i < way.length; i++) way[i] = new SFVector2(p.xz[2 * i], p.xz[2 * i + 1]);
            Refl.set(r, "egA", way);
        }
        if ((p == null || p.src < 0) && NativeServices.STRAIGHT_PATHS && from != null) {
            SFVector3 tgt = to != null ? to : randomNear(from, 20f);
            Refl.set(r, "egz", 0);
            Refl.set(r, "egy", 0);
            Refl.set(r, "egA", new SFVector2[] { new SFVector2(from.x, from.z), new SFVector2(tgt.x, tgt.z) });
        }
        SFVector2[] way = (SFVector2[]) Refl.get(r, "egA");
        int egz = Refl.getInt(r, "egz"), egy = Refl.getInt(r, "egy");
        String outcome = egz < 0 ? "PATH_NO_SOURCE" : egy < 0 ? "PATH_NO_DESTINATION" : way.length == 0 ? "PATH_NO_CONNECTION" : "PATH_READY";
        synchronized (this) {
            if (random) { if (way.length > 0) nRandReady++; else nRandFail++; }
            else if (egz < 0) nPathNoSource++;
            else if (egy < 0) nPathNoDest++;
            else if (way.length == 0) nPathNoConn++;
            else nPathReady++;
            if (logPaths++ < LOG_PATHS) {
                float len = 0;
                for (int i = 1; i < way.length; i++) len += (float) Math.hypot(way[i].x - way[i - 1].x, way[i].y - way[i - 1].y);
                NativeServices.log(String.format("services: navmesh %s %s handle=%d for %s from %s %s -> egz=%d egy=%d %d waypoints (%.1f m%s) %s (%.2f ms)",
                        random ? "random path" : "path", m.name, h, Refl.getOr(req, "ada", null), fmt(from),
                        random ? "preferHigh=" + Refl.getBool(req, "hfF") : "to " + fmt(to), egz, egy, way.length, len,
                        p != null && p.triangles > 0 ? ", " + p.triangles + " triangles" : "", outcome, (System.nanoTime() - t0) / 1e6));
            }
        }
        send(r, st);
    }

    private SFVector3 randomNear(SFVector3 c, float radius) {
        double a = rnd.nextDouble() * Math.PI * 2, d = (0.3 + 0.7 * rnd.nextDouble()) * radius;
        return new SFVector3((float) (c.x + Math.cos(a) * d), c.y, (float) (c.z + Math.sin(a) * d));
    }







    private void pointInNavMesh(Object req, NativeServices.Stat st) {
        int h = Refl.getInt(req, "cLE");
        NavMesh m = mesh(h);
        Object r = response("hns", req);
        SFVector3 p = (SFVector3) Refl.getOr(req, "dxd", null);
        Refl.set(r, "dxd", p);
        Refl.set(r, "etE", -1);
        Refl.set(r, "irU", false);
        if (m == null) {
            Refl.set(r, "cW", NativeServices.SF_NOT_FOUND);
        } else {
            Refl.set(r, "cW", NativeServices.SF_OK);
            NavMesh.Hit hit = p == null ? null : m.locate(p.x, p.y, p.z, 0);
            if (hit != null) { Refl.set(r, "irU", true); Refl.set(r, "etE", hit.tri); }
            synchronized (this) {
                if (hit != null) nInside++; else nOutside++;
                if (logInside++ < LOG_PATHS)
                    NativeServices.log("services: navmesh point " + m.name + " handle=" + h + " " + fmt(p) + " -> "
                            + (hit != null ? "inside, triangle " + hit.tri + String.format(" (mesh y %.2f)", hit.y) : "outside"));
            }
        }
        send(r, st);
    }








    private void generate(Object req, NativeServices.Stat st) {
        String name = Refl.getStr(req, "FileName");
        boolean exists = s.data.navMesh(name) != null;
        Object r = response("gnp", req);
        Refl.set(r, "cW", NativeServices.SF_OK);
        Refl.set(r, "hvj", 1.0f);
        Refl.set(r, "fm", exists);
        if (!exists) NativeServices.log("services: AI navmesh generation requested for '" + name + "' - not emulated, answered fm=false");
        send(r, st);
    }

}
