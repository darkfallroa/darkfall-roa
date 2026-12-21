// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.terrain;

import dfhost.terrain.EditorHeightMap;
import dfhost.terrain.LevelObjects;
import dfhost.terrain.NavMeshGen;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.Tiles;
import dfhost.terrain.WorldEditNavigation;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

public final class WorldEditNavigation {
    private static final ExecutorService worker = Executors.newSingleThreadExecutor((ThreadFactory)new /* Unavailable Anonymous Inner Class!! */);
    private static final Map<String, Future<File>> jobs = new LinkedHashMap<String, Future<File>>();
    private static TerrainHeight terrain;
    private static TerrainHeight dungeonTerrain;

    static String name(File file, float f, float f2, float f3, float f4) throws Exception {
        String string = System.getProperty("dfhost.terrainRevision", "");
        String string2 = (f2 < -1000.0f ? "worldedit-v3|" + WorldEditNavigation.dungeonGeometry() + "|" : (string.isEmpty() ? "worldedit-v1|" : "worldedit-terrain|" + string + "|")) + file.getCanonicalPath() + "|" + f + "|" + f2 + "|" + f3 + "|" + f4;
        byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string2.getBytes(StandardCharsets.UTF_8));
        StringBuilder stringBuilder = new StringBuilder("worldedit_");
        for (int i = 0; i < 12; ++i) {
            stringBuilder.append(String.format(Locale.ROOT, "%02x", byArray[i] & 0xFF));
        }
        return stringBuilder.toString();
    }

    public static synchronized File prepare(File file, File file2, float f, float f2, float f3, float f4) throws Exception {
        return WorldEditNavigation.prepare(file, file2, f, f2, f3, f4, false);
    }

    public static synchronized File prepare(File file, File file2, float f, float f2, float f3, float f4, boolean bl) throws Exception {
        float f5 = Math.max(24.0f, Math.min(80.0f, f4 + 24.0f));
        String string = WorldEditNavigation.name(file, f, f2, f3, f5);
        File file3 = new File(file2, string);
        String string2 = string + (bl ? ".air" : ".ground");
        Future<File> future = jobs.get(string2);
        if (future == null) {
            if (file3.isFile() && (!bl || new File(file2, string + "_hmp").isFile())) {
                return file3;
            }
            if (jobs.size() >= 256) {
                throw new IllegalStateException("Navigation queue is full; remove unused generators before adding more");
            }
            future = worker.submit(new /* Unavailable Anonymous Inner Class!! */);
            jobs.put(string2, future);
        }
        if (!future.isDone()) {
            throw new Preparing();
        }
        try {
            return future.get();
        }
        catch (ExecutionException executionException) {
            throw new IllegalStateException("Cannot build navigation here: " + executionException.getCause().getMessage(), executionException.getCause());
        }
    }

    static File generate(File file, File file2, String string, float f, float f2, float f3, float f4) throws Exception {
        return WorldEditNavigation.generate(file, file2, string, f, f2, f3, f4, false);
    }

    static File generate(File file, File file2, String string, float f, float f2, float f3, float f4, boolean bl) throws Exception {
        Tiles.Level level;
        File file3;
        String string2;
        Tiles.Level level2;
        if (!file2.isDirectory() && !file2.mkdirs()) {
            throw new IllegalStateException("Cannot create local navigation folder");
        }
        if (terrain == null || !WorldEditNavigation.terrain.tiles.root.equals(file)) {
            terrain = WorldEditNavigation.loadTerrain(file);
        }
        if ((level2 = WorldEditNavigation.terrain.tiles.levelAt(f, f2, f3)) == null) {
            throw new IllegalArgumentException("No world terrain at this location");
        }
        TerrainHeight terrainHeight = terrain;
        if (level2.name.contains("_dungeon")) {
            if (bl) {
                throw new IllegalArgumentException("Flying generators require open outdoor terrain");
            }
            string2 = WorldEditNavigation.dungeonGeometry();
            if (!string2.isEmpty() && !level2.name.startsWith("roa_dfuw_")) {
                file3 = new File(string2);
                if (dungeonTerrain == null || !WorldEditNavigation.dungeonTerrain.tiles.root.equals(file3)) {
                    dungeonTerrain = WorldEditNavigation.loadTerrain(file3);
                }
                if ((level = WorldEditNavigation.dungeonTerrain.tiles.byId.get(level2.id)) == null || !level.name.equals(level2.name) || WorldEditNavigation.dungeonTerrain.tiles.levelAt(f, f2, f3) != level) {
                    throw new IllegalArgumentException("RoA collision does not match dungeon " + level2.name);
                }
                terrainHeight = dungeonTerrain;
            }
        }
        string2 = new Tiles.Spawnpoint(level2.id, f, f2, f3, string + ".xml");
        ((Tiles.Spawnpoint)string2).navMeshName = string;
        ((Tiles.Spawnpoint)string2).navMeshType = "NORMAL";
        ((Tiles.Spawnpoint)string2).radius = f4;
        file3 = new NavMeshGen(terrainHeight, file2);
        ((NavMeshGen)file3).startSearchCells = 0;
        level = file3.generate((Tiles.Spawnpoint)string2);
        if (!level.ok() || level.file == null || !level.file.isFile()) {
            throw new IllegalArgumentException(level.reason == null ? "No walkable navigation surface" : level.reason);
        }
        if (bl) {
            EditorHeightMap.write((File)file2, (String)string, (float)f, (float)f3, (EditorHeightMap.Surface)new /* Unavailable Anonymous Inner Class!! */);
        }
        return level.file;
    }

    private static String dungeonGeometry() {
        return System.getProperty("dfhost.worldEdit.dungeonGeometry", "").trim();
    }

    private static TerrainHeight loadTerrain(File file) throws Exception {
        TerrainHeight terrainHeight = new TerrainHeight(file, true, 2);
        terrainHeight.placed = new LevelObjects(file);
        terrainHeight.placedEverywhere = true;
        terrainHeight.placed.vertCacheLimit = 4000000L;
        terrainHeight.placed.collCacheLimit = 4000000L;
        return terrainHeight;
    }

    private WorldEditNavigation() {
    }

    static /* synthetic */ TerrainHeight access$000() {
        return terrain;
    }
}

