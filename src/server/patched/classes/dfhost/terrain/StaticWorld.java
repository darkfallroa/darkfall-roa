// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.terrain;

import dfhost.Home;
import dfhost.terrain.LevelObjects;
import dfhost.terrain.MeshFiles;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.TerrainTile;
import dfhost.terrain.Tiles;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public final class StaticWorld {
    public static final float EDGE = 128.0f;
    static final int LEAF = 4;
    public final File root;
    public final Tiles tiles;
    private final LevelObjects lo;
    private final Map<Integer, String> typeTable;
    private final Map<Integer, LevelObjects.XmlObject> typeCache = new HashMap<Integer, LevelObjects.XmlObject>();
    private final Map<String, LevelState> states = new HashMap<String, LevelState>();
    private final List<LevelState> odd = new ArrayList<LevelState>();
    private final long budgetBytes;
    private final boolean async;
    private final LinkedList<LevelState> queue = new LinkedList();
    private final Object lock = new Object();
    private Thread loader;
    public Log log = new Log(){

        @Override
        public void log(String string) {
            System.out.println(string);
        }
    };
    public final String typeSource;
    public volatile long rays;
    public volatile long rayHits;
    public volatile long floors;
    public volatile long floorHits;
    public volatile long loads;
    public volatile long loadMsTotal;
    public volatile long evictions;
    public volatile long metas;
    public volatile long waits;
    public volatile long waitMsTotal;
    public volatile long missedNotLoaded;
    private long residentBytes;
    private int resident;
    private static int pass;
    private static int fail;

    public StaticWorld(File file, File file2, long l, boolean bl) throws IOException {
        this.root = file;
        this.tiles = new Tiles(file);
        this.budgetBytes = l;
        this.async = bl;
        Map<Integer, String> map2 = null;
        if (file2 != null && file2.isFile()) {
            map2 = StaticWorld.readTypeTable(file2);
        }
        this.typeTable = map2;
        this.lo = new LevelObjects(file, map2 == null);
        this.typeSource = map2 != null ? map2.size() + " type ids from " + file2 : "no type table (" + file2 + "): full xml scan, per-level resolution";
        this.lo.vertCacheLimit = 4000000L;
        this.lo.collCacheLimit = 6000000L;
        this.lo.minObjectSize = Float.parseFloat(System.getProperty("dfhost.staticWorld.minObject", "0.6"));
        for (Tiles.Level level : this.tiles.levels) {
            if (this.states.containsKey(level.name)) continue;
            boolean bl2 = Math.abs(level.maxX - level.minX - 1024.0f) < 0.01f && Math.abs(level.maxZ - level.minZ - 1024.0f) < 0.01f;
            LevelState levelState = new LevelState(level, bl2);
            this.states.put(level.name, levelState);
            if (bl2) continue;
            this.odd.add(levelState);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static Map<Integer, String> readTypeTable(File file) throws IOException {
        HashMap<Integer, String> hashMap = new HashMap<Integer, String>();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));
        try {
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                int n;
                if (string.length() == 0 || string.charAt(0) == '#' || string.startsWith("type_id") || (n = string.indexOf(44)) <= 0) continue;
                int n2 = string.indexOf(44, n + 1);
                hashMap.put(Integer.valueOf(string.substring(0, n).trim()), (n2 < 0 ? string.substring(n + 1) : string.substring(n + 1, n2)).trim());
            }
        }
        finally {
            bufferedReader.close();
        }
        return hashMap;
    }

    public Hit raycast(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long l) {
        return this.raycast(f, f2, f3, f4, f5, f6, f7, f8, f9, l, null);
    }

    public Hit raycast(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long l, boolean[] blArray) {
        float f10 = (float)Math.sqrt(f4 * f4 + f5 * f5 + f6 * f6);
        if (!(f10 > 1.0E-9f) || !(f7 > 0.0f) || Float.isNaN(f + f2 + f3)) {
            return null;
        }
        float f11 = f + (f4 /= f10) * f7;
        float f12 = f2 + (f5 /= f10) * f7;
        float f13 = f3 + (f6 /= f10) * f7;
        float[] fArray = new float[]{Math.min(f, f11), Math.min(f2, f12), Math.min(f3, f13), Math.max(f, f11), Math.max(f2, f12), Math.max(f3, f13)};
        List<Tile> list = this.tilesFor(fArray, l, blArray);
        ++this.rays;
        if (list.isEmpty()) {
            return null;
        }
        float[] fArray2 = new float[5];
        float f14 = f7;
        Tile tile = null;
        int n = -1;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        for (Tile tile2 : list) {
            int n2 = StaticWorld.ray(tile2, f, f2, f3, f4, f5, f6, f14, f8, f9, fArray2);
            if (n2 < 0) continue;
            f14 = fArray2[0];
            tile = tile2;
            n = n2;
            f15 = fArray2[1];
            f16 = fArray2[2];
            f17 = fArray2[3];
        }
        if (tile == null) {
            return null;
        }
        ++this.rayHits;
        Hit hit2 = new Hit();
        hit2.t = f14;
        hit2.x = f + f4 * f14;
        hit2.y = f2 + f5 * f14;
        hit2.z = f3 + f6 * f14;
        hit2.nx = f15;
        hit2.ny = f16;
        hit2.nz = f17;
        hit2.object = tile.names[tile.tobj[n]];
        hit2.level = tile.name;
        return hit2;
    }

    public float surfaceBelow(float f, float f2, float f3, float f4, float f5, long l) {
        if (!(f3 > f4)) {
            return Float.NaN;
        }
        float[] fArray = new float[]{f, f4, f2, f, f3, f2};
        List<Tile> list = this.tilesFor(fArray, l, null);
        ++this.floors;
        if (list.isEmpty()) {
            return Float.NaN;
        }
        float[] fArray2 = new float[5];
        float f6 = f3 - f4;
        boolean bl = false;
        for (Tile tile : list) {
            if (StaticWorld.ray(tile, f, f3, f2, 0.0f, -1.0f, 0.0f, f6, f5, 1.0f, fArray2) < 0) continue;
            f6 = fArray2[0];
            bl = true;
        }
        if (!bl) {
            return Float.NaN;
        }
        ++this.floorHits;
        return f3 - f6;
    }

    public void prefetch(float f, float f2, float f3, float f4) {
        this.tilesFor(new float[]{f - f4, f2 - f4, f3 - f4, f + f4, f2 + f4, f3 + f4}, 0L, null);
    }

    public boolean prefetchReady(float f, float f2, float f3, float f4) {
        boolean[] blArray = new boolean[1];
        long l = this.missedNotLoaded;
        this.tilesFor(new float[]{f - f4, f2 - f4, f3 - f4, f + f4, f2 + f4, f3 + f4}, 0L, blArray);
        this.missedNotLoaded = l;
        return !blArray[0];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<Tile> tilesFor(float[] fArray, long l, boolean[] blArray) {
        Tiles.Level level;
        ArrayList<Tile> arrayList = new ArrayList<Tile>(4);
        List<LevelState> list = null;
        int n = (int)Math.floor((fArray[0] - 128.0f) / 1024.0f);
        int n2 = (int)Math.floor((fArray[3] + 128.0f) / 1024.0f);
        int n3 = (int)Math.floor((fArray[2] - 128.0f) / 1024.0f);
        int n4 = (int)Math.floor((fArray[5] + 128.0f) / 1024.0f);
        if ((long)(n2 - n + 1) * (long)(n4 - n3 + 1) > 64L) {
            return arrayList;
        }
        long l2 = System.nanoTime();
        for (int i = n; i <= n2; ++i) {
            for (int j = n3; j <= n4; ++j) {
                LevelState levelState;
                level = this.tiles.levelAt((float)i * 1024.0f + 512.0f, (float)j * 1024.0f + 512.0f);
                if (level == null || (levelState = this.states.get(level.name)) == null || !levelState.fullTile) continue;
                list = this.consider(levelState, fArray, arrayList, list, l2);
            }
        }
        for (LevelState levelState : this.odd) {
            level = levelState.level;
            if (fArray[3] < level.minX - 128.0f || fArray[0] > level.maxX + 128.0f || fArray[5] < level.minZ - 128.0f || fArray[2] > level.maxZ + 128.0f || fArray[4] < level.minY - 128.0f || fArray[1] > level.maxY + 128.0f) continue;
            list = this.consider(levelState, fArray, arrayList, list, l2);
        }
        if (list != null && l > 0L) {
            long l3 = System.currentTimeMillis();
            long l4 = l3 + l;
            ++this.waits;
            block8: for (LevelState levelState : list) {
                while (true) {
                    Tile tile;
                    if ((tile = levelState.tile) != null) {
                        if (!StaticWorld.overlaps(tile.bounds, fArray) || arrayList.contains(tile)) continue block8;
                        arrayList.add(tile);
                        continue block8;
                    }
                    Object object = this.lock;
                    synchronized (object) {
                        long l5;
                        if (levelState.error != null || levelState.empty || levelState.meta != null && !StaticWorld.overlaps(levelState.meta, fArray)) {
                            continue block8;
                        }
                        if (!levelState.queued) {
                            this.request(levelState, fArray);
                        }
                        if ((l5 = l4 - System.currentTimeMillis()) <= 0L) {
                            continue block8;
                        }
                        if (!this.async) {
                            continue;
                        }
                        try {
                            this.lock.wait(Math.min(l5, 50L));
                        }
                        catch (InterruptedException interruptedException) {
                            Thread.currentThread().interrupt();
                            continue block8;
                        }
                    }
                }
            }
            this.waitMsTotal += System.currentTimeMillis() - l3;
        }
        if (list != null && blArray != null) {
            for (LevelState levelState : list) {
                Tile tile = levelState.tile;
                if (tile != null || levelState.error != null || levelState.empty || levelState.meta != null && !StaticWorld.overlaps(levelState.meta, fArray)) continue;
                blArray[0] = true;
                break;
            }
        }
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<LevelState> consider(LevelState levelState, float[] fArray, List<Tile> list, List<LevelState> list2, long l) {
        Tile tile = levelState.tile;
        if (tile != null) {
            if (StaticWorld.overlaps(tile.bounds, fArray)) {
                list.add(tile);
                levelState.lastUse = l;
            }
            return list2;
        }
        float[] fArray2 = levelState.meta;
        if (levelState.empty || levelState.error != null || fArray2 != null && !StaticWorld.overlaps(fArray2, fArray)) {
            return list2;
        }
        Object object = this.lock;
        synchronized (object) {
            if (levelState.tile == null && levelState.error == null && !levelState.empty) {
                this.request(levelState, fArray);
            }
        }
        if (levelState.tile != null) {
            if (StaticWorld.overlaps(levelState.tile.bounds, fArray)) {
                list.add(levelState.tile);
            }
            return list2;
        }
        ++this.missedNotLoaded;
        if (list2 == null) {
            list2 = new ArrayList<LevelState>(2);
        }
        list2.add(levelState);
        return list2;
    }

    private void request(LevelState levelState, float[] fArray) {
        float[] fArray2 = levelState.pendingBox = levelState.pendingBox == null ? (float[])fArray.clone() : StaticWorld.union(levelState.pendingBox, fArray);
        if (!this.async) {
            this.process(levelState);
            return;
        }
        if (levelState.queued) {
            return;
        }
        levelState.queued = true;
        this.queue.add(levelState);
        if (this.loader == null) {
            this.loader = new Thread(new Runnable(){

                @Override
                public void run() {
                    StaticWorld.this.loaderLoop();
                }
            }, "dfhost-static-world");
            this.loader.setDaemon(true);
            this.loader.setPriority(4);
            this.loader.start();
        }
        this.lock.notifyAll();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void loaderLoop() {
        while (true) {
            LevelState levelState;
            Object object = this.lock;
            synchronized (object) {
                while (this.queue.isEmpty()) {
                    try {
                        this.lock.wait();
                    }
                    catch (InterruptedException interruptedException) {
                        return;
                    }
                }
                levelState = this.queue.removeFirst();
            }
            try {
                this.process(levelState);
            }
            catch (Throwable throwable) {
                Object object2 = this.lock;
                synchronized (object2) {
                    levelState.error = throwable.toString();
                }
                this.log.log("static world: loading " + levelState.level.name + " failed: " + throwable);
            }
            object = this.lock;
            synchronized (object) {
                levelState.queued = false;
                this.lock.notifyAll();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void process(LevelState levelState) {
        float[] fArray;
        Object object = this.lock;
        synchronized (object) {
            fArray = levelState.pendingBox;
            levelState.pendingBox = null;
        }
        if (levelState.meta == null && !levelState.empty && levelState.error == null) {
            this.computeMeta(levelState);
        }
        if (levelState.empty || levelState.error != null || levelState.tile != null || fArray == null || !StaticWorld.overlaps(levelState.meta, fArray)) {
            return;
        }
        object = this.load(levelState);
        Object object2 = this.lock;
        synchronized (object2) {
            if (object == null) {
                levelState.empty = true;
                return;
            }
            levelState.tile = object;
            levelState.lastUse = System.nanoTime();
            this.residentBytes += ((Tile)object).bytes;
            ++this.resident;
            this.evict(levelState);
        }
        object2 = Runtime.getRuntime();
        this.log.log(String.format(Locale.ROOT, "static world: loaded %s: %d objects, %d triangles, %d nodes, %.1f MB in %d ms (build %d ms); resident %d level(s) %.1f MB of %.0f MB budget; heap used %d MB of %d MB", ((Tile)object).name, ((Tile)object).objects, ((Tile)object).tris, ((Tile)object).nodes, (double)((Tile)object).bytes / 1048576.0, ((Tile)object).loadMs, ((Tile)object).buildMs, this.resident, (double)this.residentBytes / 1048576.0, (double)this.budgetBytes / 1048576.0, ((Runtime)object2).totalMemory() - ((Runtime)object2).freeMemory() >> 20, ((Runtime)object2).maxMemory() >> 20));
    }

    private void evict(LevelState levelState) {
        while (this.residentBytes > this.budgetBytes) {
            LevelState levelState2 = null;
            for (LevelState levelState3 : this.states.values()) {
                if (levelState3 == levelState || levelState3.tile == null || levelState2 != null && levelState3.lastUse >= levelState2.lastUse) continue;
                levelState2 = levelState3;
            }
            if (levelState2 == null) {
                return;
            }
            Tile tile = levelState2.tile;
            levelState2.tile = null;
            this.residentBytes -= tile.bytes;
            --this.resident;
            ++this.evictions;
            this.log.log(String.format(Locale.ROOT, "static world: evicted %s (%.1f MB); resident %d level(s) %.1f MB", tile.name, (double)tile.bytes / 1048576.0, this.resident, (double)this.residentBytes / 1048576.0));
        }
    }

    private LevelObjects.XmlObject typeOf(int n) {
        Integer n2 = n;
        if (this.typeCache.containsKey(n2)) {
            return this.typeCache.get(n2);
        }
        String string = this.typeTable.get(n2);
        LevelObjects.XmlObject xmlObject = string == null ? null : this.lo.definition(string);
        this.typeCache.put(n2, xmlObject);
        return xmlObject;
    }

    private LevelObjects.Lvl resolved(LevelState levelState) {
        LevelObjects.Lvl lvl2 = this.lo.level(levelState.level);
        if (lvl2 == null) {
            return null;
        }
        if (this.typeTable != null) {
            for (LevelObjects.Placed placed : lvl2.objects) {
                placed.type = this.typeOf(placed.typeId);
            }
        } else {
            this.lo.resolve(Collections.singletonList(lvl2));
        }
        return lvl2;
    }

    private boolean collides(LevelObjects.XmlObject xmlObject) {
        return xmlObject != null && !LevelObjects.isTerrainObject(xmlObject) && LevelObjects.usable(xmlObject) && !this.lo.tooSmall(xmlObject) && !TerrainTile.isLiquidName(xmlObject.mesh != null ? xmlObject.mesh : xmlObject.path);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void computeMeta(LevelState levelState) {
        LevelObjects.Lvl lvl2 = this.resolved(levelState);
        float[] fArray = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f};
        int n = 0;
        if (lvl2 != null) {
            for (LevelObjects.Placed placed : lvl2.objects) {
                if (!this.collides(placed.type)) continue;
                ++n;
                if (placed.box != null) {
                    for (int i = 0; i < 3; ++i) {
                        fArray[i] = Math.min(fArray[i], placed.box[i]);
                        fArray[3 + i] = Math.max(fArray[3 + i], placed.box[3 + i]);
                    }
                    continue;
                }
                float[] fArray2 = new float[]{placed.x, placed.y, placed.z};
                for (int i = 0; i < 3; ++i) {
                    fArray[i] = Math.min(fArray[i], fArray2[i] - 60.0f);
                    fArray[3 + i] = Math.max(fArray[3 + i], fArray2[i] + 60.0f);
                }
            }
        }
        this.lo.forget(levelState.level.name);
        Object object = this.lock;
        synchronized (object) {
            ++this.metas;
            if (n == 0) {
                levelState.empty = true;
                levelState.meta = new float[6];
            } else {
                for (int i = 0; i < 3; ++i) {
                    int n2 = i;
                    fArray[n2] = fArray[n2] - 1.0f;
                    int n3 = 3 + i;
                    fArray[n3] = fArray[n3] + 1.0f;
                }
                levelState.meta = fArray;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Tile load(LevelState levelState) {
        long l = System.currentTimeMillis();
        LevelObjects.Lvl lvl2 = this.resolved(levelState);
        if (lvl2 == null) {
            return null;
        }
        LevelObjects.GeometryStats geometryStats = new LevelObjects.GeometryStats();
        List<LevelObjects.PlacedSoup> list = this.lo.geometry(lvl2, null, geometryStats);
        this.lo.forget(levelState.level.name);
        int n = 0;
        ArrayList<LevelObjects.PlacedSoup> arrayList = new ArrayList<LevelObjects.PlacedSoup>();
        for (LevelObjects.PlacedSoup object2 : list) {
            if (object2.liquid) continue;
            arrayList.add(object2);
            n += object2.soup.tris();
        }
        if (n == 0) {
            return null;
        }
        Tile tile = new Tile(levelState.level.name);
        float[] fArray = new float[9 * n];
        int[] nArray = new int[n];
        tile.names = new String[arrayList.size()];
        int n2 = 0;
        int n3 = 0;
        for (int l2 = 0; l2 < arrayList.size(); ++l2) {
            MeshFiles.Soup soup = ((LevelObjects.PlacedSoup)arrayList.get((int)l2)).soup;
            tile.names[l2] = ((LevelObjects.PlacedSoup)arrayList.get((int)l2)).name;
            for (int object4 = 0; object4 < soup.idx.length; object4 += 3) {
                int n4;
                for (n4 = 0; n4 < 3; ++n4) {
                    int object3 = 3 * soup.idx[object4 + n4];
                    fArray[9 * n2 + 3 * n4] = soup.v[object3];
                    fArray[9 * n2 + 3 * n4 + 1] = soup.v[object3 + 1];
                    fArray[9 * n2 + 3 * n4 + 2] = soup.v[object3 + 2];
                }
                if (soup.n != null && !StaticWorld.windingAgrees(fArray, n2, soup.n, soup.idx[object4], soup.idx[object4 + 1], soup.idx[object4 + 2])) {
                    for (n4 = 0; n4 < 3; ++n4) {
                        float f = fArray[9 * n2 + 3 + n4];
                        fArray[9 * n2 + 3 + n4] = fArray[9 * n2 + 6 + n4];
                        fArray[9 * n2 + 6 + n4] = f;
                    }
                    ++n3;
                }
                nArray[n2++] = l2;
            }
        }
        tile.objects = arrayList.size();
        tile.flipped = n3;
        long l2 = System.currentTimeMillis();
        StaticWorld.build(tile, fArray, nArray);
        tile.buildMs = System.currentTimeMillis() - l2;
        tile.loadMs = System.currentTimeMillis() - l;
        Object object = this.lock;
        synchronized (object) {
            ++this.loads;
            this.loadMsTotal += tile.loadMs;
        }
        return tile;
    }

    static boolean windingAgrees(float[] fArray, int n, float[] fArray2, int n2, int n3, int n4) {
        int n5 = 9 * n;
        float f = fArray[n5 + 4] - fArray[n5 + 1];
        float f2 = fArray[n5 + 8] - fArray[n5 + 2];
        float f3 = fArray[n5 + 5] - fArray[n5 + 2];
        float f4 = fArray[n5 + 7] - fArray[n5 + 1];
        float f5 = f * f2 - f3 * f4;
        float f6 = fArray2[3 * n2] + fArray2[3 * n3] + fArray2[3 * n4];
        float f7 = fArray[n5 + 6] - fArray[n5];
        float f8 = fArray[n5 + 3] - fArray[n5];
        float f9 = f3 * f7 - f8 * f2;
        float f10 = fArray2[3 * n2 + 1] + fArray2[3 * n3 + 1] + fArray2[3 * n4 + 1];
        float f11 = f8 * f4 - f * f7;
        float f12 = fArray2[3 * n2 + 2] + fArray2[3 * n3 + 2] + fArray2[3 * n4 + 2];
        return f5 * f6 + f9 * f10 + f11 * f12 >= 0.0f;
    }

    public static Tile tileOf(String string, float[] fArray, String string2) {
        Tile tile = new Tile(string);
        tile.names = new String[]{string2};
        tile.objects = 1;
        StaticWorld.build(tile, (float[])fArray.clone(), new int[fArray.length / 9]);
        return tile;
    }

    static void build(Tile tile, float[] fArray, int[] nArray) {
        int n;
        int n2;
        int n3 = fArray.length / 9;
        float[] fArray2 = new float[3 * n3];
        for (int i = 0; i < n3; ++i) {
            for (n2 = 0; n2 < 3; ++n2) {
                fArray2[3 * i + n2] = (fArray[9 * i + n2] + fArray[9 * i + 3 + n2] + fArray[9 * i + 6 + n2]) / 3.0f;
            }
        }
        int[] nArray2 = new int[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            nArray2[n2] = n2;
        }
        n2 = Math.max(2, 2 * (n3 / 4 + 1) + 1);
        float[] fArray3 = new float[6 * n2];
        int[] nArray3 = new int[2 * n2];
        int n4 = 1;
        int[] nArray4 = new int[384];
        int n5 = 0;
        nArray4[n5++] = 0;
        nArray4[n5++] = 0;
        nArray4[n5++] = n3;
        while (n5 > 0) {
            float f;
            float f2;
            int n6;
            int n7 = nArray4[--n5];
            int n8 = nArray4[--n5];
            n = nArray4[--n5];
            float f3 = Float.MAX_VALUE;
            float f4 = Float.MAX_VALUE;
            float f5 = Float.MAX_VALUE;
            float f6 = -3.4028235E38f;
            float f7 = -3.4028235E38f;
            float f8 = -3.4028235E38f;
            float f9 = Float.MAX_VALUE;
            float f10 = Float.MAX_VALUE;
            float f11 = Float.MAX_VALUE;
            float f12 = -3.4028235E38f;
            float f13 = -3.4028235E38f;
            float f14 = -3.4028235E38f;
            for (n6 = n8; n6 < n7; ++n6) {
                float f15;
                int n9 = nArray2[n6];
                for (int i = 0; i < 9; i += 3) {
                    f2 = fArray[9 * n9 + i];
                    f15 = fArray[9 * n9 + i + 1];
                    float f16 = fArray[9 * n9 + i + 2];
                    if (f2 < f3) {
                        f3 = f2;
                    }
                    if (f2 > f6) {
                        f6 = f2;
                    }
                    if (f15 < f4) {
                        f4 = f15;
                    }
                    if (f15 > f7) {
                        f7 = f15;
                    }
                    if (f16 < f5) {
                        f5 = f16;
                    }
                    if (!(f16 > f8)) continue;
                    f8 = f16;
                }
                f = fArray2[3 * n9];
                f2 = fArray2[3 * n9 + 1];
                f15 = fArray2[3 * n9 + 2];
                if (f < f9) {
                    f9 = f;
                }
                if (f > f12) {
                    f12 = f;
                }
                if (f2 < f10) {
                    f10 = f2;
                }
                if (f2 > f13) {
                    f13 = f2;
                }
                if (f15 < f11) {
                    f11 = f15;
                }
                if (!(f15 > f14)) continue;
                f14 = f15;
            }
            fArray3[6 * n] = f3;
            fArray3[6 * n + 1] = f4;
            fArray3[6 * n + 2] = f5;
            fArray3[6 * n + 3] = f6;
            fArray3[6 * n + 4] = f7;
            fArray3[6 * n + 5] = f8;
            n6 = n7 - n8;
            float f17 = f12 - f9;
            f = f13 - f10;
            f2 = f14 - f11;
            if (n6 <= 4 || Math.max(f17, Math.max(f, f2)) < 1.0E-5f || n5 + 6 > nArray4.length) {
                nArray3[2 * n] = n8;
                nArray3[2 * n + 1] = n6;
                continue;
            }
            int n10 = f17 >= f && f17 >= f2 ? 0 : (f >= f2 ? 1 : 2);
            int n11 = n8 + n7 >>> 1;
            StaticWorld.select(nArray2, fArray2, n10, n8, n7, n11);
            if (n4 + 2 > n2) {
                fArray3 = Arrays.copyOf(fArray3, 6 * (n2 *= 2));
                nArray3 = Arrays.copyOf(nArray3, 2 * n2);
            }
            int n12 = n4;
            n4 += 2;
            nArray3[2 * n] = n12;
            nArray3[2 * n + 1] = 0;
            nArray4[n5++] = n12;
            nArray4[n5++] = n8;
            nArray4[n5++] = n11;
            nArray4[n5++] = n12 + 1;
            nArray4[n5++] = n11;
            nArray4[n5++] = n7;
        }
        float[] fArray4 = new float[9 * n3];
        int[] nArray5 = new int[n3];
        for (n = 0; n < n3; ++n) {
            System.arraycopy(fArray, 9 * nArray2[n], fArray4, 9 * n, 9);
            nArray5[n] = nArray[nArray2[n]];
        }
        tile.tv = fArray4;
        tile.tobj = nArray5;
        tile.nb = Arrays.copyOf(fArray3, 6 * n4);
        tile.nc = Arrays.copyOf(nArray3, 2 * n4);
        tile.nodes = n4;
        tile.tris = n3;
        tile.bounds = new float[]{tile.nb[0], tile.nb[1], tile.nb[2], tile.nb[3], tile.nb[4], tile.nb[5]};
        tile.bytes = 40L * (long)n3 + 32L * (long)n4 + 64L * (long)tile.names.length + 256L;
    }

    static void select(int[] nArray, float[] fArray, int n, int n2, int n3, int n4) {
        --n3;
        while (n3 > n2) {
            float f = fArray[3 * nArray[n2 + n3 >>> 1] + n];
            int n5 = n2;
            int n6 = n3;
            while (n5 <= n6) {
                while (fArray[3 * nArray[n5] + n] < f) {
                    ++n5;
                }
                while (fArray[3 * nArray[n6] + n] > f) {
                    --n6;
                }
                if (n5 > n6) continue;
                int n7 = nArray[n5];
                nArray[n5] = nArray[n6];
                nArray[n6] = n7;
                ++n5;
                --n6;
            }
            if (n4 <= n6) {
                n3 = n6;
                continue;
            }
            if (n4 >= n5) {
                n2 = n5;
                continue;
            }
            return;
        }
    }

    static int ray(Tile tile, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float[] fArray) {
        float[] fArray2 = tile.nb;
        float[] fArray3 = tile.tv;
        int[] nArray = tile.nc;
        float f10 = 1.0f / (Math.abs(f4) < 1.0E-20f ? (f4 < 0.0f ? -1.0E-20f : 1.0E-20f) : f4);
        float f11 = 1.0f / (Math.abs(f5) < 1.0E-20f ? (f5 < 0.0f ? -1.0E-20f : 1.0E-20f) : f5);
        float f12 = 1.0f / (Math.abs(f6) < 1.0E-20f ? (f6 < 0.0f ? -1.0E-20f : 1.0E-20f) : f6);
        boolean bl = f8 > -1.0f || f9 < 1.0f;
        int[] nArray2 = new int[96];
        int n = 0;
        nArray2[n++] = 0;
        float f13 = f7;
        int n2 = -1;
        while (n > 0) {
            int n3 = nArray2[--n];
            int n4 = 6 * n3;
            float f14 = (fArray2[n4] - f) * f10;
            float f15 = (fArray2[n4 + 3] - f) * f10;
            float f16 = Math.min(f14, f15);
            float f17 = Math.max(f14, f15);
            float f18 = (fArray2[n4 + 1] - f2) * f11;
            float f19 = (fArray2[n4 + 4] - f2) * f11;
            f16 = Math.max(f16, Math.min(f18, f19));
            f17 = Math.min(f17, Math.max(f18, f19));
            float f20 = (fArray2[n4 + 2] - f3) * f12;
            float f21 = (fArray2[n4 + 5] - f3) * f12;
            f16 = Math.max(f16, Math.min(f20, f21));
            if ((f17 = Math.min(f17, Math.max(f20, f21))) < Math.max(f16, 0.0f) || f16 > f13) continue;
            int n5 = nArray[2 * n3 + 1];
            int n6 = nArray[2 * n3];
            if (n5 == 0) {
                if (n + 2 > nArray2.length) {
                    nArray2 = Arrays.copyOf(nArray2, nArray2.length * 2);
                }
                nArray2[n++] = n6 + 1;
                nArray2[n++] = n6;
                continue;
            }
            for (int i = n6; i < n6 + n5; ++i) {
                float f22;
                float f23;
                float f24;
                float f25;
                float f26;
                float f27;
                float f28;
                float f29;
                float f30;
                float f31;
                float f32;
                float f33;
                float f34;
                float f35;
                int n7 = 9 * i;
                float f36 = fArray3[n7];
                float f37 = fArray3[n7 + 3] - f36;
                float f38 = fArray3[n7 + 2];
                float f39 = fArray3[n7 + 8] - f38;
                float f40 = fArray3[n7 + 1];
                float f41 = fArray3[n7 + 7] - f40;
                float f42 = f5 * f39 - f6 * f41;
                float f43 = fArray3[n7 + 4] - f40;
                float f44 = fArray3[n7 + 6] - f36;
                float f45 = f6 * f44 - f4 * f39;
                float f46 = fArray3[n7 + 5] - f38;
                float f47 = f4 * f41 - f5 * f44;
                float f48 = f37 * f42 + f43 * f45 + f46 * f47;
                if (f48 > -1.0E-12f && f48 < 1.0E-12f || (f35 = ((f34 = f - f36) * f42 + (f33 = f2 - f40) * f45 + (f32 = f3 - f38) * f47) * (f31 = 1.0f / f48)) < 0.0f || f35 > 1.0f || (f30 = (f4 * (f29 = f33 * f46 - f32 * f43) + f5 * (f28 = f32 * f37 - f34 * f46) + f6 * (f27 = f34 * f43 - f33 * f37)) * f31) < 0.0f || f35 + f30 > 1.0f || (f26 = (f44 * f29 + f41 * f28 + f39 * f27) * f31) < 0.0f || f26 >= f13 || (f25 = (float)Math.sqrt((f24 = f43 * f39 - f46 * f41) * f24 + (f23 = f46 * f44 - f37 * f39) * f23 + (f22 = f37 * f41 - f43 * f44) * f22)) < 1.0E-12f) continue;
                f24 /= f25;
                f22 /= f25;
                if (bl && ((f23 /= f25) < f8 || Math.abs(f23) > f9)) continue;
                if (f24 * f4 + f23 * f5 + f22 * f6 > 0.0f) {
                    f24 = -f24;
                    f23 = -f23;
                    f22 = -f22;
                }
                f13 = f26;
                n2 = i;
                fArray[0] = f26;
                fArray[1] = f24;
                fArray[2] = f23;
                fArray[3] = f22;
            }
        }
        return n2;
    }

    static boolean overlaps(float[] fArray, float[] fArray2) {
        return fArray != null && fArray2 != null && fArray[0] <= fArray2[3] && fArray[3] >= fArray2[0] && fArray[1] <= fArray2[4] && fArray[4] >= fArray2[1] && fArray[2] <= fArray2[5] && fArray[5] >= fArray2[2];
    }

    static float[] union(float[] fArray, float[] fArray2) {
        return new float[]{Math.min(fArray[0], fArray2[0]), Math.min(fArray[1], fArray2[1]), Math.min(fArray[2], fArray2[2]), Math.max(fArray[3], fArray2[3]), Math.max(fArray[4], fArray2[4]), Math.max(fArray[5], fArray2[5])};
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Tile tile(String string, long l) {
        LevelState levelState = this.states.get(string.toLowerCase(Locale.ROOT));
        if (levelState == null) {
            return null;
        }
        if (levelState.tile == null) {
            Object object = this.lock;
            synchronized (object) {
                if (levelState.meta == null || levelState.empty) {
                    this.request(levelState, new float[]{-1.0E9f, -1.0E9f, -1.0E9f, 1.0E9f, 1.0E9f, 1.0E9f});
                } else {
                    this.request(levelState, levelState.meta);
                }
            }
            long l2 = System.currentTimeMillis() + l;
            while (levelState.tile == null && levelState.error == null && !levelState.empty && System.currentTimeMillis() < l2) {
                Object object2 = this.lock;
                synchronized (object2) {
                    if (!levelState.queued && levelState.tile == null && levelState.meta != null && !levelState.empty) {
                        this.request(levelState, levelState.meta);
                    }
                    try {
                        this.lock.wait(50L);
                    }
                    catch (InterruptedException interruptedException) {
                        break;
                    }
                }
            }
        }
        return levelState.tile;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String report() {
        Runtime runtime = Runtime.getRuntime();
        Object object = this.lock;
        synchronized (object) {
            return String.format(Locale.ROOT, "static world: resident %d level(s) %.1f MB / %.0f MB, loads %d (avg %d ms), evictions %d, metas %d, queued %d | rays %d (hits %d) floors %d (hits %d) not-loaded %d waits %d (%d ms) | heap %d/%d MB | %s", this.resident, (double)this.residentBytes / 1048576.0, (double)this.budgetBytes / 1048576.0, this.loads, this.loads == 0L ? 0L : this.loadMsTotal / this.loads, this.evictions, this.metas, this.queue.size(), this.rays, this.rayHits, this.floors, this.floorHits, this.missedNotLoaded, this.waits, this.waitMsTotal, runtime.totalMemory() - runtime.freeMemory() >> 20, runtime.maxMemory() >> 20, this.typeSource);
        }
    }

    public static File defaultTypeTable(File file) {
        String string = System.getProperty("dfhost.staticWorld.types");
        if (string != null) {
            return new File(string);
        }
        File file2 = file.getAbsoluteFile().getParentFile();
        if (file2 != null) {
            file2 = file2.getParentFile();
        }
        if (file2 != null) {
            file2 = file2.getParentFile();
        }
        if (file2 != null && new File(file2, "Source").isDirectory()) {
            return new File(file2, "Source/server_host/gen/static_world_types.csv");
        }
        return new File(Home.path("Source/server_host/gen/static_world_types.csv"));
    }

    public static void main(String[] stringArray) throws Exception {
        String string = TerrainHeight.DEFAULT_ROOT;
        File file = new File(string);
        if (stringArray.length > 0 && stringArray[0].equals("-buildtypes")) {
            File file2 = stringArray.length > 1 ? new File(stringArray[1]) : StaticWorld.defaultTypeTable(file);
            StaticWorld.buildTypes(file, file2);
            return;
        }
        StaticWorld staticWorld = new StaticWorld(file, StaticWorld.defaultTypeTable(file), 0x80000000L, false);
        if (stringArray.length > 0 && stringArray[0].equals("-ray")) {
            float[] fArray = new float[7];
            for (int i = 0; i < 7; ++i) {
                fArray[i] = Float.parseFloat(stringArray[1 + i]);
            }
            System.out.println(staticWorld.raycast(fArray[0], fArray[1], fArray[2], fArray[3], fArray[4], fArray[5], fArray[6], -1.0f, 1.0f, 1L));
            System.out.println(staticWorld.report());
            return;
        }
        if (stringArray.length > 0 && stringArray[0].equals("-floor")) {
            float[] fArray = new float[4];
            for (int i = 0; i < 4; ++i) {
                fArray[i] = Float.parseFloat(stringArray[1 + i]);
            }
            System.out.println("surface " + staticWorld.surfaceBelow(fArray[0], fArray[1], fArray[2], fArray[3], 0.6f, 1L));
            System.out.println(staticWorld.report());
            return;
        }
        System.exit(StaticWorld.selfTest(staticWorld, file) == 0 ? 0 : 1);
    }

    static void buildTypes(File file, File file2) throws IOException {
        long l = System.currentTimeMillis();
        Tiles tiles = new Tiles(file);
        LevelObjects levelObjects = new LevelObjects(file);
        System.out.println("xml library: " + levelObjects.library.size() + " definitions with bounds (" + (System.currentTimeMillis() - l) + " ms)");
        ArrayList<LevelObjects.Lvl> arrayList = new ArrayList<LevelObjects.Lvl>();
        HashSet<String> hashSet = new HashSet<String>();
        int n = 0;
        for (Tiles.Level level : tiles.levels) {
            LevelObjects.Lvl lvl2;
            if (!hashSet.add(level.name) || (lvl2 = levelObjects.level(level)) == null) continue;
            arrayList.add(lvl2);
            n += lvl2.objects.size();
        }
        System.out.println("levels " + arrayList.size() + ", objects " + n);
        int n2 = levelObjects.resolve(arrayList);
        int n3 = 0;
        int n4 = 0;
        for (LevelObjects.Lvl object2 : arrayList) {
            for (LevelObjects.Placed placed : object2.objects) {
                if (placed.type != null) {
                    ++n3;
                }
                if (placed.type == null || !LevelObjects.usable(placed.type)) continue;
                ++n4;
            }
        }
        File file3 = new File(file2.getPath() + ".tmp");
        if (file2.getParentFile() != null) {
            file2.getParentFile().mkdirs();
        }
        PrintStream printStream = new PrintStream(new FileOutputStream(file3), false, "UTF-8");
        printStream.println("# StaticWorld type table: .lvl type id -> dfdata/xml definition, resolved over all " + arrayList.size() + " levels by LevelObjects.resolve (" + new Date() + "); " + n2 + " type ids, " + levelObjects.unresolved.size() + " unresolved; objects " + n + ", resolved " + n3 + ", with static AABB scheme " + n4);
        printStream.println("type_id,xml,mesh,scheme_file,note");
        for (Map.Entry entry : new TreeMap<Integer, LevelObjects.XmlObject>(levelObjects.types).entrySet()) {
            LevelObjects.XmlObject xmlObject = (LevelObjects.XmlObject)entry.getValue();
            String string = levelObjects.notes.get(entry.getKey());
            printStream.println(entry.getKey() + "," + xmlObject.path + "," + xmlObject.mesh + "," + xmlObject.schemeFile + "," + (string == null ? "" : string.replace(',', ';')));
        }
        for (Map.Entry entry : levelObjects.unresolved.entrySet()) {
            printStream.println("# unresolved " + entry.getKey() + ": " + ((String)entry.getValue()).replace(',', ';'));
        }
        printStream.close();
        if (file2.exists() && !file2.delete()) {
            throw new IOException("cannot replace " + file2);
        }
        if (!file3.renameTo(file2)) {
            throw new IOException("cannot rename " + file3);
        }
        System.out.println(String.format(Locale.ROOT, "wrote %s: %d type ids (%d unresolved); objects %d, resolved %d (%.1f%%), with static AABB scheme %d; %d s", file2, levelObjects.types.size(), levelObjects.unresolved.size(), n, n3, 100.0 * (double)n3 / (double)Math.max(1, n), n4, (System.currentTimeMillis() - l) / 1000L));
    }

    private static void check(String string, boolean bl, String string2) {
        if (bl) {
            ++pass;
        } else {
            ++fail;
        }
        System.out.println((bl ? "PASS " : "FAIL ") + string + (string2 == null ? "" : " - " + string2));
    }

    static int selfTest(StaticWorld staticWorld, File file) throws IOException {
        Object object;
        float f;
        float f2;
        float f3;
        pass = 0;
        fail = 0;
        System.out.println("type table: " + staticWorld.typeSource);
        Tile tile = StaticWorld.tileOf("synthetic", new float[]{0.0f, 0.0f, 0.0f, 0.0f, 10.0f, 0.0f, 0.0f, 0.0f, 10.0f, 0.0f, 10.0f, 0.0f, 0.0f, 10.0f, 10.0f, 0.0f, 0.0f, 10.0f, 2.0f, 3.0f, 0.0f, 2.0f, 3.0f, 10.0f, 12.0f, 3.0f, 0.0f, 12.0f, 3.0f, 0.0f, 2.0f, 3.0f, 10.0f, 12.0f, 3.0f, 10.0f}, "synthetic");
        float[] fArray = new float[5];
        StaticWorld.check("synthetic: horizontal ray hits the x=0 wall at t=5", StaticWorld.ray(tile, -5.0f, 5.0f, 5.0f, 1.0f, 0.0f, 0.0f, 100.0f, -1.0f, 1.0f, fArray) >= 0 && (double)Math.abs(fArray[0] - 5.0f) < 1.0E-4 && fArray[1] == -1.0f, "t=" + fArray[0] + " n=" + fArray[1]);
        StaticWorld.check("synthetic: from the other side too (normal faces the ray)", StaticWorld.ray(tile, 1.0f, 5.0f, 5.0f, -1.0f, 0.0f, 0.0f, 100.0f, -1.0f, 1.0f, fArray) >= 0 && (double)Math.abs(fArray[0] - 1.0f) < 1.0E-4 && fArray[1] == 1.0f, "t=" + fArray[0] + " n=" + fArray[1]);
        StaticWorld.check("synthetic: walls-only filter ignores the floor", StaticWorld.ray(tile, 5.0f, 10.0f, 5.0f, 0.0f, -1.0f, 0.0f, 100.0f, -1.0f, 0.7f, fArray) < 0, null);
        StaticWorld.check("synthetic: floor-only probe finds the floor at y=3", StaticWorld.ray(tile, 5.0f, 10.0f, 5.0f, 0.0f, -1.0f, 0.0f, 100.0f, 0.6f, 1.0f, fArray) >= 0 && (double)Math.abs(fArray[0] - 7.0f) < 1.0E-4, "t=" + fArray[0]);
        Tile tile2 = StaticWorld.tileOf("room", new float[]{2.0f, 3.0f, 0.0f, 2.0f, 3.0f, 10.0f, 12.0f, 3.0f, 0.0f, 12.0f, 3.0f, 0.0f, 2.0f, 3.0f, 10.0f, 12.0f, 3.0f, 10.0f, 2.0f, 8.0f, 0.0f, 12.0f, 8.0f, 0.0f, 2.0f, 8.0f, 10.0f, 12.0f, 8.0f, 0.0f, 12.0f, 8.0f, 10.0f, 2.0f, 8.0f, 10.0f}, "room");
        StaticWorld.check("synthetic: a downward floor probe skips a down-facing ceiling (y=8) and finds the floor (y=3)", StaticWorld.ray(tile2, 5.0f, 10.0f, 5.0f, 0.0f, -1.0f, 0.0f, 100.0f, 0.6f, 1.0f, fArray) >= 0 && (double)Math.abs(fArray[0] - 7.0f) < 1.0E-4, "t=" + fArray[0]);
        StaticWorld.check("synthetic: without the floor filter the ceiling is the first face", StaticWorld.ray(tile2, 5.0f, 10.0f, 5.0f, 0.0f, -1.0f, 0.0f, 100.0f, -1.0f, 1.0f, fArray) >= 0 && (double)Math.abs(fArray[0] - 2.0f) < 1.0E-4, "t=" + fArray[0]);
        StaticWorld.check("synthetic: a too-short segment misses", StaticWorld.ray(tile, -5.0f, 5.0f, 5.0f, 1.0f, 0.0f, 0.0f, 4.9f, -1.0f, 1.0f, fArray) < 0, null);
        long l = System.currentTimeMillis();
        Tile tile3 = staticWorld.tile("v19", 600000L);
        long l2 = System.currentTimeMillis() - l;
        StaticWorld.check("v19 loads", tile3 != null, tile3 == null ? null : String.format(Locale.ROOT, "%d objects, %d triangles, %d nodes, %.1f MB, %d ms (build %d ms)", tile3.objects, tile3.tris, tile3.nodes, (double)tile3.bytes / 1048576.0, l2, tile3.buildMs));
        if (tile3 == null) {
            return 1;
        }
        Random random = new Random(42L);
        int n = 0;
        int n2 = 400;
        for (int i = 0; i < n2; ++i) {
            float f4;
            float f5 = 5300.0f + random.nextFloat() * 200.0f;
            float f6 = -2650.0f + random.nextFloat() * 200.0f;
            float f7 = 214.0f + random.nextFloat() * 25.0f;
            double d = random.nextDouble() * Math.PI * 2.0;
            double d2 = (random.nextDouble() - 0.5) * 0.6;
            float f8 = (float)(Math.cos(d) * Math.cos(d2));
            int n3 = StaticWorld.ray(tile3, f5, f7, f6, f8, f4 = (float)Math.sin(d2), f3 = (float)(Math.sin(d) * Math.cos(d2)), 80.0f, -1.0f, 1.0f, fArray);
            f2 = n3 >= 0 ? fArray[0] : -1.0f;
            if (!(Math.abs(f2 - (f = StaticWorld.brute(tile3, f5, f7, f6, f8, f4, f3, 80.0f))) < 0.001f)) continue;
            ++n;
        }
        StaticWorld.check("v19: BVH first hit == brute force over every triangle (400 random rays, 80 m)", n == n2, n + "/" + n2);
        LevelObjects.Lvl lvl2 = staticWorld.resolved(staticWorld.states.get("v19"));
        ArrayList<LevelObjects.Placed> arrayList = new ArrayList<LevelObjects.Placed>();
        for (LevelObjects.Placed placed : lvl2.objects) {
            String string;
            if (placed.type == null || placed.type.mesh == null || !staticWorld.collides(placed.type) || !(string = placed.type.mesh.toLowerCase(Locale.ROOT)).contains("wall") || string.contains("entrance") || string.contains("door") || string.contains("gate") || string.startsWith("v19_") || !(Math.hypot(placed.x - 5384.0f, placed.z + 2551.0f) < 120.0)) continue;
            arrayList.add(placed);
        }
        Collections.sort(arrayList, new Comparator<LevelObjects.Placed>(){

            @Override
            public int compare(LevelObjects.Placed placed, LevelObjects.Placed placed2) {
                return Double.compare(Math.hypot(placed.x - 5384.0f, placed.z + 2551.0f), Math.hypot(placed2.x - 5384.0f, placed2.z + 2551.0f));
            }
        });
        int n4 = 0;
        int n5 = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (LevelObjects.Placed placed : arrayList) {
            boolean bl;
            if (n4 >= 8) break;
            object = placed.type.bb;
            if (object == null) continue;
            float[] fArray2 = placed.rotation();
            boolean bl2 = object[3] - object[0] < object[5] - object[2];
            f3 = bl2 ? 1.0f : 0.0f;
            float f9 = bl2 ? 0.0f : 1.0f;
            f2 = fArray2[0] * f3 + fArray2[2] * f9;
            f = fArray2[6] * f3 + fArray2[8] * f9;
            float f10 = (float)Math.hypot(f2, f);
            f2 /= f10;
            f /= f10;
            float f11 = (object[0] + object[3]) / 2.0f;
            float f12 = object[1] + (object[4] - object[1]) * 0.35f;
            float f13 = (object[2] + object[5]) / 2.0f;
            float f14 = fArray2[0] * f11 + fArray2[1] * f12 + fArray2[2] * f13 + placed.x;
            float f15 = fArray2[3] * f11 + fArray2[4] * f12 + fArray2[5] * f13 + placed.y;
            float f16 = fArray2[6] * f11 + fArray2[7] * f12 + fArray2[8] * f13 + placed.z;
            float f17 = f14 - f2 * 15.0f;
            float f18 = f16 - f * 15.0f;
            Hit hit2 = staticWorld.raycast(f17, f15, f18, f2, 0.0f, f, 30.0f, -1.0f, 1.0f, 0L);
            ++n4;
            boolean bl3 = bl = hit2 != null && hit2.t < 18.5f;
            if (bl) {
                ++n5;
            }
            stringBuilder.append(String.format(Locale.ROOT, "%n      %s at [%.1f,%.1f,%.1f] ry %.2f: ray from [%.1f,%.1f,%.1f] dir [%.2f,0,%.2f] -> %s", placed.type.mesh, Float.valueOf(placed.x), Float.valueOf(placed.y), Float.valueOf(placed.z), Float.valueOf(placed.ry), Float.valueOf(f17), Float.valueOf(f15), Float.valueOf(f18), Float.valueOf(f2), Float.valueOf(f), hit2));
        }
        StaticWorld.check("v19 town walls: a 30 m ray through the middle of the wall stops at it (the arrow does not pass)", n4 >= 3 && n5 == n4, n5 + "/" + n4 + stringBuilder);
        Hit hit3 = staticWorld.raycast(5374.0f, 224.0f, -2560.0f, 0.0f, 0.0f, -1.0f, 60.0f, -1.0f, 1.0f, 0L);
        StaticWorld.check("v19 keep: a ray south from the square at y=224 stops at the keep before 60 m", hit3 != null, String.valueOf(hit3));
        TerrainHeight terrainHeight = new TerrainHeight(file, true, 8);
        object = null;
        for (LevelObjects.Placed placed : lvl2.objects) {
            String string;
            if (placed.type == null || placed.type.mesh == null || !staticWorld.collides(placed.type) || !(string = placed.type.mesh.toLowerCase(Locale.ROOT)).startsWith("human_house") || string.contains("chimney") || string.contains("door") || !(Math.hypot(placed.x - 5384.0f, placed.z + 2551.0f) < 150.0) || object != null && !(Math.hypot(placed.x - 5384.0f, placed.z + 2551.0f) < Math.hypot(object.x - 5384.0f, object.z + 2551.0f))) continue;
            object = placed;
        }
        if (object != null) {
            float f19 = (object.box[0] + object.box[3]) / 2.0f;
            float f20 = (object.box[2] + object.box[5]) / 2.0f;
            float f21 = staticWorld.surfaceBelow(f19, f20, 300.0f, -100.0f, 0.3f, 0L);
            Hit hit4 = staticWorld.raycast(f19, 300.0f, f20, 0.0f, -1.0f, 0.0f, 400.0f, -1.0f, 1.0f, 0L);
            f2 = terrainHeight.heightAt(f19, f20);
            StaticWorld.check("v19 roof: highest static surface over " + object.type.mesh + " is well above the terrain", !Float.isNaN(f21) && f21 > f2 + 2.5f, String.format(Locale.ROOT, "at (%.1f, %.1f): static %.2f, terrain %.2f, object box y %.1f..%.1f, first face from above %s", Float.valueOf(f19), Float.valueOf(f20), Float.valueOf(f21), Float.valueOf(f2), Float.valueOf(object.box[1]), Float.valueOf(object.box[4]), hit4));
        } else {
            StaticWorld.check("v19 roof: found a house near the city", false, null);
        }
        String[] stringArray = new String[]{"v19", "u19", "w19", "v18", "v20", "u18", "u20", "w18", "w20"};
        LevelObjects.Placed placed = null;
        String string = null;
        for (String string2 : stringArray) {
            LevelObjects.Lvl lvl3;
            Tiles.Level level = staticWorld.tiles.byName.get(string2);
            if (level == null || (lvl3 = staticWorld.resolved(staticWorld.states.get(string2))) == null) continue;
            for (LevelObjects.Placed placed2 : lvl3.objects) {
                if (placed2.type == null || placed2.type.mesh == null || !staticWorld.collides(placed2.type) || placed2.box == null || !placed2.type.mesh.toLowerCase(Locale.ROOT).contains("bridge") || placed != null && !(Math.hypot(placed2.x - 5384.0f, placed2.z + 2551.0f) < Math.hypot(placed.x - 5384.0f, placed.z + 2551.0f))) continue;
                placed = placed2;
                string = string2;
            }
            if (placed != null) break;
        }
        if (placed != null) {
            staticWorld.tile(string, 600000L);
            float f22 = (placed.box[0] + placed.box[3]) / 2.0f;
            float f23 = (placed.box[2] + placed.box[5]) / 2.0f;
            float f24 = staticWorld.surfaceBelow(f22, f23, placed.box[4] + 1.0f, placed.box[1] - 1.0f, 0.6f, 0L);
            float f25 = terrainHeight.heightAt(f22, f23);
            StaticWorld.check("bridge deck: walkable static surface on " + placed.type.mesh + " (" + string + ")", !Float.isNaN(f24), String.format(Locale.ROOT, "at (%.1f, %.1f): deck %.2f, terrain %.2f, liquid %.2f, box y %.1f..%.1f", Float.valueOf(f22), Float.valueOf(f23), Float.valueOf(f24), Float.valueOf(f25), Float.valueOf(terrainHeight.liquidAt(f22, f23)), Float.valueOf(placed.box[1]), Float.valueOf(placed.box[4])));
        } else {
            System.out.println("INFO no bridge object within the 9 tiles around v19");
        }
        Tile tile4 = staticWorld.tile("s19_dungeon1", 600000L);
        StaticWorld.check("s19_dungeon1 loads", tile4 != null, tile4 == null ? null : tile4.tris + " triangles, " + tile4.objects + " objects");
        if (tile4 != null) {
            float f26 = staticWorld.surfaceBelow(2517.4f, -2637.1f, -1980.0f, -2010.0f, 0.6f, 0L);
            StaticWorld.check("s19_dungeon1 floor under (2517.4, -2637.1) = TerrainHeight -probelevel walkable -2000.001 (the ceiling at -1990.73 is not a floor)", Math.abs(f26 + 2000.001f) < 0.01f, "floor " + f26);
        }
        StaticWorld.perf(staticWorld, tile3, random);
        System.out.println(staticWorld.report());
        System.out.println(String.format(Locale.ROOT, "SELFTEST %d passed, %d failed", pass, fail));
        return fail;
    }

    static float brute(Tile tile, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        Tile tile2 = new Tile("brute");
        tile2.tv = tile.tv;
        tile2.tobj = tile.tobj;
        tile2.names = tile.names;
        tile2.nb = new float[]{-1.0E9f, -1.0E9f, -1.0E9f, 1.0E9f, 1.0E9f, 1.0E9f};
        tile2.nc = new int[]{0, tile.tris};
        float[] fArray = new float[5];
        return StaticWorld.ray(tile2, f, f2, f3, f4, f5, f6, f7, -1.0f, 1.0f, fArray) >= 0 ? fArray[0] : -1.0f;
    }

    static void perf(StaticWorld staticWorld, Tile tile, Random random) {
        int n = 200000;
        float[] fArray = new float[7 * n];
        for (int i = 0; i < n; ++i) {
            fArray[7 * i] = 5250.0f + random.nextFloat() * 300.0f;
            fArray[7 * i + 2] = -2700.0f + random.nextFloat() * 300.0f;
            fArray[7 * i + 1] = 215.0f + random.nextFloat() * 6.0f;
            double d = random.nextDouble() * Math.PI * 2.0;
            fArray[7 * i + 3] = (float)Math.cos(d);
            fArray[7 * i + 4] = 0.0f;
            fArray[7 * i + 5] = (float)Math.sin(d);
        }
        for (int n2 : new int[]{2, 30, 150}) {
            int n3 = 0;
            for (int i = 0; i < 20000; ++i) {
                if (staticWorld.raycast(fArray[7 * i], fArray[7 * i + 1], fArray[7 * i + 2], fArray[7 * i + 3], 0.0f, fArray[7 * i + 5], n2, -1.0f, 1.0f, 0L) == null) continue;
                ++n3;
            }
            long l = System.nanoTime();
            n3 = 0;
            for (int i = 0; i < n; ++i) {
                if (staticWorld.raycast(fArray[7 * i], fArray[7 * i + 1], fArray[7 * i + 2], fArray[7 * i + 3], 0.0f, fArray[7 * i + 5], n2, -1.0f, 1.0f, 0L) == null) continue;
                ++n3;
            }
            long l2 = System.nanoTime() - l;
            System.out.println(String.format(Locale.ROOT, "PERF raycast %3d m horizontal in the v19 town: %.2f us/query (%d queries, %.1f%% hit)", n2, (double)l2 / 1000.0 / (double)n, n, 100.0 * (double)n3 / (double)n));
        }
        long l = System.nanoTime();
        int n4 = 0;
        for (int n2 = 0; n2 < n; ++n2) {
            if (Float.isNaN(staticWorld.surfaceBelow(fArray[7 * n2], fArray[7 * n2 + 2], fArray[7 * n2 + 1] + 0.6f, fArray[7 * n2 + 1] - 6.0f, 0.6f, 0L))) continue;
            ++n4;
        }
        long l3 = System.nanoTime() - l;
        System.out.println(String.format(Locale.ROOT, "PERF surfaceBelow (walker window y+0.6 .. y-6): %.2f us/query (%.1f%% found a static floor)", (double)l3 / 1000.0 / (double)n, 100.0 * (double)n4 / (double)n));
        l = System.nanoTime();
        n4 = 0;
        for (int i = 0; i < n / 10; ++i) {
            if (Float.isNaN(staticWorld.surfaceBelow(fArray[7 * i], fArray[7 * i + 2], 750.0f, -250.0f, 0.3f, 0L))) continue;
            ++n4;
        }
        l3 = System.nanoTime() - l;
        System.out.println(String.format(Locale.ROOT, "PERF surfaceBelow teleport probe (750 .. -250): %.2f us/query (%.1f%% found)", (double)l3 / 1000.0 / (double)(n / 10), 100.0 * (double)n4 / (double)(n / 10)));
    }

    static final class LevelState {
        final Tiles.Level level;
        final boolean fullTile;
        float[] meta;
        boolean empty;
        String error;
        volatile Tile tile;
        volatile long lastUse;
        boolean queued;
        float[] pendingBox;

        LevelState(Tiles.Level level, boolean bl) {
            this.level = level;
            this.fullTile = bl;
        }
    }

    public static final class Tile {
        public final String name;
        public int objects;
        public int tris;
        public int nodes;
        public int flipped;
        public long bytes;
        public long loadMs;
        public long buildMs;
        public float[] bounds;
        float[] tv;
        int[] tobj;
        String[] names;
        float[] nb;
        int[] nc;

        Tile(String string) {
            this.name = string;
        }
    }

    public static final class Hit {
        public float t;
        public float x;
        public float y;
        public float z;
        public float nx;
        public float ny;
        public float nz;
        public String object;
        public String level;

        public String toString() {
            return String.format(Locale.ROOT, "hit %s (%s) t=%.2f at [%.2f,%.2f,%.2f] n=[%.2f,%.2f,%.2f]", this.object, this.level, Float.valueOf(this.t), Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.z), Float.valueOf(this.nx), Float.valueOf(this.ny), Float.valueOf(this.nz));
        }
    }

    public static interface Log {
        public void log(String var1);
    }
}

