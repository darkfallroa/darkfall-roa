// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.services.NativeServices;
import dfhost.services.NavMesh;
import dfhost.services.WalkSurfaceIndex;
import dfhost.terrain.StaticWorld;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.TerrainTile;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

final class Ground {
    private static List<NavMesh> meshes;
    static int navHits;
    static int terrainHits;
    static int misses;
    static final boolean STATIC;
    static final boolean STATIC_FLOORS;
    static final boolean STATIC_WALK;
    static final float FLOOR_NY;
    static final float WALL_NY;
    static final float WALK_RADIUS;
    static final float STEP_UP;
    static final float[] WALK_RAY_HEIGHTS;
    static long staticFloorHits;
    static long walkBlocked;
    static long walkSlid;
    static long walkStopped;
    static long walkEmbedded;
    static long walkLedge;
    static final float MAX_DROP;
    private static volatile StaticWorld world;
    private static volatile boolean worldFailed;
    private static final AtomicBoolean startRequested;
    static final float WALK_FLOOR_NY;
    static long walkGroundSteep;
    static long walkGroundCrack;
    static long walkGroundActiveMesh;
    private static TerrainHeight terrainSvc;
    private static boolean terrainFailed;
    private static int tileCacheSize;

    private Ground() {
    }

    private static synchronized List<NavMesh> meshes() {
        if (meshes != null) {
            return meshes;
        }
        ArrayList<NavMesh> arrayList = new ArrayList<NavMesh>();
        File file = new File(NativeServices.DATA_ROOT, "pathgraphs");
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            for (File file2 : fileArray) {
                if (!file2.getName().startsWith("nm_")) continue;
                try {
                    arrayList.add(NavMesh.load(file2));
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        meshes = arrayList;
        NativeServices.log("ground: " + arrayList.size() + " navmeshes loaded for ray casts");
        return arrayList;
    }

    static float heightAt(float f, float f2, float f3, float f4) {
        return Ground.heightAt(f, f2, f3, f4, STATIC_FLOORS ? f3 : Float.NaN);
    }

    static float heightAt(float f, float f2, float f3, float f4, float f5) {
        float f6 = Ground.baseHeightAt(f, f2, f3, f4);
        if (Float.isNaN(f5)) {
            return f6;
        }
        float f7 = Ground.staticFloor(f, f2, f5, f3 - f4, 0L);
        if (Float.isNaN(f7) || !Float.isNaN(f6) && f7 <= f6) {
            return f6;
        }
        ++staticFloorHits;
        return f7;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static StaticWorld world() {
        StaticWorld staticWorld = world;
        if (staticWorld != null || !STATIC) {
            return staticWorld;
        }
        Class<Ground> clazz = Ground.class;
        synchronized (Ground.class) {
            if (world != null || worldFailed) {
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return world;
            }
            try {
                File file = new File(NativeServices.DATA_ROOT);
                long l = Long.getLong("dfhost.staticWorld.maxMB", Math.min(1024L, (Runtime.getRuntime().maxMemory() >> 20) / 6L));
                staticWorld = new StaticWorld(file, StaticWorld.defaultTypeTable(file), l << 20, true);
                staticWorld.log = new StaticWorld.Log(){

                    @Override
                    public void log(String string) {
                        NativeServices.log(string);
                    }
                };
                world = staticWorld;
                NativeServices.log("ground: static world up, budget " + l + " MB, " + staticWorld.typeSource + " (floors=" + STATIC_FLOORS + " walk=" + STATIC_WALK + ")");
            }
            catch (Throwable throwable) {
                worldFailed = true;
                NativeServices.log("ground: static world unavailable: " + throwable);
            }
            return world;
        }
    }

    static StaticWorld.Hit staticRay(float f, float f2, float f3, float f4, float f5, float f6, float f7, long l) {
        StaticWorld staticWorld = Ground.world();
        if (staticWorld == null) {
            return null;
        }
        try {
            return staticWorld.raycast(f, f2, f3, f4, f5, f6, f7, -1.0f, 1.0f, l);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static StaticWorld worldIfUp() {
        return world;
    }

    static void startAsync() {
        if (!STATIC || world != null || !startRequested.compareAndSet(false, true)) {
            return;
        }
        Thread thread = new Thread(new Runnable(){

            @Override
            public void run() {
                Ground.world();
            }
        }, "dfhost-static-world-start");
        thread.setDaemon(true);
        thread.start();
    }

    static StaticWorld.Hit staticRay(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean[] blArray) {
        StaticWorld staticWorld = world;
        if (staticWorld == null) {
            if (STATIC && !worldFailed) {
                blArray[0] = true;
                Ground.startAsync();
            }
            return null;
        }
        try {
            return staticWorld.raycast(f, f2, f3, f4, f5, f6, f7, -1.0f, 1.0f, 0L, blArray);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static float terrainRay(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean bl, float[] fArray) {
        Ground.terrain(f, f3);
        TerrainHeight terrainHeight = terrainSvc;
        if (terrainHeight == null || !(f8 > f7)) {
            return Float.NaN;
        }
        ArrayList arrayList = new ArrayList(2);
        int n = Math.max(1, (int)Math.ceil((f8 - f7) / 32.0f));
        for (int i = 0; i <= n; ++i) {
            Object object;
            float f9 = f7 + (f8 - f7) * (float)i / (float)n;
            try {
                object = terrainHeight.tileAt(f + f4 * f9, f3 + f6 * f9);
            }
            catch (Throwable throwable) {
                object = null;
            }
            if (object == null || arrayList.contains(object)) continue;
            arrayList.add(object);
        }
        float f10 = Float.NaN;
        float[] fArray2 = new float[3];
        for (TerrainTile terrainTile : arrayList) {
            float f9 = terrainTile.ray(f, f2, f3, f4, f5, f6, f7, Float.isNaN(f10) ? f8 : f10, bl, fArray2);
            if (Float.isNaN(f9) || !Float.isNaN(f10) && !(f9 < f10)) continue;
            f10 = f9;
            if (fArray == null) continue;
            fArray[0] = fArray2[0];
            fArray[1] = fArray2[1];
            fArray[2] = fArray2[2];
        }
        return f10;
    }

    static float liquidHeight(float f, float f2) {
        Ground.terrain(f, f2);
        TerrainHeight terrainHeight = terrainSvc;
        try {
            return terrainHeight == null ? Float.NaN : terrainHeight.liquidAt(f, f2);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    static float terrainHeight(float f, float f2) {
        return Ground.terrain(f, f2);
    }

    static float walkGround(float f, float f2, float f3) {
        return Ground.walkGround(f, f2, f3, f, f2, null);
    }

    static float walkGround(float f, float f2, float f3, float f4, float f5, WalkSurfaceIndex walkSurfaceIndex) {
        float f6 = f3 + 2.0f;
        float f7 = 8.0f;
        float f8 = STATIC_FLOORS ? f3 + STEP_UP : Float.NaN;
        float f9 = Ground.heightAt(f, f2, f6, f7, f8);
        if (Float.isNaN(f9) && walkSurfaceIndex != null && !Float.isNaN(f9 = walkSurfaceIndex.floor(f4, f3, f5, f, f2))) {
            ++walkGroundActiveMesh;
        }
        if (!Float.isNaN(f9) || !STATIC_FLOORS) {
            return f9;
        }
        StaticWorld staticWorld = Ground.world();
        if (staticWorld == null) {
            return f9;
        }
        try {
            float[][] fArrayArray;
            f9 = staticWorld.surfaceBelow(f, f2, f8, f6 - f7, WALK_FLOOR_NY, 0L);
            if (!Float.isNaN(f9)) {
                ++walkGroundSteep;
                return f9;
            }
            float f10 = Float.NaN;
            for (float[] fArray : fArrayArray = new float[][]{{0.35f, 0.0f}, {-0.35f, 0.0f}, {0.0f, 0.35f}, {0.0f, -0.35f}}) {
                float f11 = Ground.heightAt(f + fArray[0], f2 + fArray[1], f6, f7, f8);
                if (Float.isNaN(f11)) {
                    f11 = staticWorld.surfaceBelow(f + fArray[0], f2 + fArray[1], f8, f6 - f7, WALK_FLOOR_NY, 0L);
                }
                if (Float.isNaN(f11) || !Float.isNaN(f10) && !(f11 > f10)) continue;
                f10 = f11;
            }
            if (!Float.isNaN(f10)) {
                ++walkGroundCrack;
            }
            return f10;
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    static float staticFloor(float f, float f2, float f3, float f4, long l) {
        StaticWorld staticWorld = Ground.world();
        if (staticWorld == null) {
            return Float.NaN;
        }
        try {
            return staticWorld.surfaceBelow(f, f2, f3, f4, FLOOR_NY, l);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    private static StaticWorld.Hit wallHit(StaticWorld staticWorld, float f, float f2, float f3, float f4, float f5, float f6) {
        StaticWorld.Hit hit2 = null;
        for (float f7 : WALK_RAY_HEIGHTS) {
            StaticWorld.Hit hit3 = staticWorld.raycast(f, f2 + f7, f3, f4, 0.0f, f5, hit2 == null ? f6 : hit2.t, -1.0f, WALL_NY, 0L);
            if (hit3 == null) continue;
            hit2 = hit3;
        }
        return hit2;
    }

    static float[] walkStep(float f, float f2, float f3, float f4, float f5) {
        StaticWorld staticWorld;
        StaticWorld staticWorld2 = staticWorld = STATIC_WALK ? Ground.world() : null;
        if (staticWorld == null) {
            return new float[]{f4, f5};
        }
        try {
            float f6;
            float f7;
            float f8;
            float f9;
            float f10 = f4 - f;
            float f11 = f5 - f3;
            float f12 = (float)Math.sqrt(f10 * f10 + f11 * f11);
            if (f12 < 1.0E-5f) {
                return new float[]{f4, f5};
            }
            float f13 = f10 / f12;
            float f14 = f11 / f12;
            StaticWorld.Hit hit2 = Ground.wallHit(staticWorld, f, f2, f3, f13, f14, f12 + WALK_RADIUS);
            if (hit2 == null) {
                return new float[]{f4, f5};
            }
            ++walkBlocked;
            if (hit2.t < WALK_RADIUS + 0.05f && Ground.wallHit(staticWorld, f, f2, f3, -f13, -f14, WALK_RADIUS + 0.3f) != null) {
                ++walkEmbedded;
                return new float[]{f4, f5};
            }
            float f15 = Math.max(0.0f, hit2.t - WALK_RADIUS);
            float f16 = f12 - f15;
            float f17 = f + f13 * f15;
            float f18 = f3 + f14 * f15;
            float f19 = hit2.nx;
            float f20 = hit2.nz;
            float f21 = (float)Math.sqrt(f19 * f19 + f20 * f20);
            if (f21 > 0.001f && f16 > 1.0E-4f && (f9 = (float)Math.sqrt((f8 = (f13 - (f7 = f13 * (f19 /= f21) + f14 * (f20 /= f21)) * f19) * f16) * f8 + (f6 = (f14 - f7 * f20) * f16) * f6)) > 1.0E-4f && Ground.wallHit(staticWorld, f17, f2, f18, f8 / f9, f6 / f9, f9 + WALK_RADIUS) == null) {
                f17 += f8;
                f18 += f6;
                ++walkSlid;
            }
            if (Math.abs(f17 - f) + Math.abs(f18 - f3) < 1.0E-4f) {
                ++walkStopped;
                return null;
            }
            return new float[]{f17, f18};
        }
        catch (Throwable throwable) {
            return new float[]{f4, f5};
        }
    }

    private static float baseHeightAt(float f, float f2, float f3, float f4) {
        float f5 = Float.NaN;
        for (NavMesh navMesh : Ground.meshes()) {
            NavMesh.Hit hit2;
            if (f < navMesh.bounds[0] || f > navMesh.bounds[3] || f2 < navMesh.bounds[2] || f2 > navMesh.bounds[5] || (hit2 = navMesh.rayDown(f, f3, f2, f4)) == null || !Float.isNaN(f5) && !(hit2.y > f5)) continue;
            f5 = hit2.y;
        }
        if (!Float.isNaN(f5)) {
            ++navHits;
            return f5;
        }
        float f6 = Ground.terrain(f, f2);
        if (!Float.isNaN(f6) && f6 <= f3 && f6 >= f3 - f4) {
            ++terrainHits;
            return f6;
        }
        ++misses;
        return Float.NaN;
    }

    private static synchronized float terrain(float f, float f2) {
        if (terrainSvc == null && !terrainFailed) {
            try {
                int n = Math.max(24, Integer.getInteger("dfhost.groundTileCache", 256));
                int n2 = Math.max(5, Math.min(90, Integer.getInteger("dfhost.groundTileHeapPercent", 40)));
                long l = Runtime.getRuntime().maxMemory() >> 20;
                int n3 = (int)Math.min(Integer.MAX_VALUE, l * (long)n2 / 100L / 5L);
                int n4 = Math.max(24, Math.min(n, n3));
                terrainSvc = new TerrainHeight(new File(NativeServices.DATA_ROOT), true, n4);
                tileCacheSize = n4;
                NativeServices.log("ground: terrain height service up (" + NativeServices.DATA_ROOT + "), tile cache " + n4 + " (asked " + n + ", heap cap " + n3 + " = " + n2 + "% of " + l + " MB at 5 MB/tile)");
            }
            catch (Throwable throwable) {
                terrainFailed = true;
                NativeServices.log("ground: terrain height service unavailable: " + throwable);
            }
        }
        if (terrainSvc == null) {
            return Float.NaN;
        }
        try {
            return terrainSvc.heightAt(f, f2);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    static String report() {
        return "ground ray casts: navmesh hits=" + navHits + " terrain hits=" + terrainHits + " misses=" + misses + (meshes == null ? " (meshes not loaded)" : "") + " terrain tiles loaded=" + (terrainSvc == null ? 0 : Ground.terrainSvc.tilesLoaded) + (terrainSvc == null ? "" : " cached=" + terrainSvc.cachedTiles() + "/" + tileCacheSize) + (world == null ? " | static world " + (STATIC ? "not started" : "off") : " | static floors used=" + staticFloorHits + " walk blocked=" + walkBlocked + " (slid " + walkSlid + ", stopped " + walkStopped + ", embedded " + walkEmbedded + ") ledge stops=" + walkLedge + " ground rescued (active mesh " + walkGroundActiveMesh + ", steep " + walkGroundSteep + ", crack " + walkGroundCrack + ")\n   " + world.report());
    }

    static {
        navHits = 0;
        terrainHits = 0;
        misses = 0;
        STATIC = System.getProperty("dfhost.staticWorld") != null ? !"false".equalsIgnoreCase(System.getProperty("dfhost.staticWorld")) : NativeServices.OWN_NODE >= 300 && NativeServices.OWN_NODE < 500;
        STATIC_FLOORS = STATIC && !"false".equalsIgnoreCase(System.getProperty("dfhost.staticWorld.floors", "true"));
        STATIC_WALK = STATIC && !"false".equalsIgnoreCase(System.getProperty("dfhost.staticWorld.walk", "true"));
        FLOOR_NY = Float.parseFloat(System.getProperty("dfhost.staticWorld.floorNy", "0.6"));
        WALL_NY = Float.parseFloat(System.getProperty("dfhost.staticWorld.wallNy", "0.7"));
        WALK_RADIUS = Float.parseFloat(System.getProperty("dfhost.staticWorld.walkRadius", "0.4"));
        STEP_UP = Float.parseFloat(System.getProperty("dfhost.staticWorld.stepUp", "0.6"));
        WALK_RAY_HEIGHTS = new float[]{0.5f, 1.4f};
        MAX_DROP = Float.parseFloat(System.getProperty("dfhost.walk.maxDrop", "0"));
        startRequested = new AtomicBoolean();
        WALK_FLOOR_NY = Float.parseFloat(System.getProperty("dfhost.walk.floorNy", "0.45"));
    }
}

