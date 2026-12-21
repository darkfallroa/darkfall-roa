// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.terrain.LevelObjects;
import dfhost.terrain.StaticWorld;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.Tiles;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DfStaticObjects {
    private static final Pattern BOUNDS = Pattern.compile("<BoundingBox>\\s*<Min>\\s*<SFVector3 X=\"([^\"]+)\" Y=\"([^\"]+)\" Z=\"([^\"]+)\"\\s*/>\\s*</Min>\\s*<Max>\\s*<SFVector3 X=\"([^\"]+)\" Y=\"([^\"]+)\" Z=\"([^\"]+)\"");
    private static final Pattern GAMEINFO_RES = Pattern.compile("<GameInfo>\\s*<ResourceType Value=\"([^\"]*)\"");
    private static final Pattern TREE_ENTRY = Pattern.compile("<SFName>\\s*<SFString Value=\"([^\"]*)\"\\s*/>\\s*</SFName>\\s*<SFValue>\\s*<SFInteger Value=\"(-?\\d+)\"");
    static final float TRUNK = Float.parseFloat(System.getProperty("dfhost.validate.trunk", "2"));
    private static volatile DfStaticObjects instance;
    private static volatile boolean failed;
    final File root;
    final Tiles tiles;
    private final Map<Integer, String> typeXml = new HashMap<Integer, String>();
    private final Map<Integer, Integer> typeRes = new HashMap<Integer, Integer>();
    private final Map<Integer, float[]> typeExt = new HashMap<Integer, float[]>();
    private final Map<String, Integer> resIds = new HashMap<String, Integer>();
    private final Map<String, Lvl> levels = new HashMap<String, Lvl>();
    long loadMs;
    long kept;
    long levelsLoaded;

    private DfStaticObjects(File file) throws Exception {
        File file2;
        this.root = file;
        this.tiles = new Tiles(file);
        File file3 = file2 = StaticWorld.defaultTypeTable(file);
        for (String string : new String(!file3.isFile() ? new byte[]{} : DfStaticObjects.read(file3), "UTF-8").split("\n")) {
            if (string.length() == 0 || string.charAt(0) == '#' || string.startsWith("type_id")) continue;
            int n = string.indexOf(44);
            int n2 = string.indexOf(44, n + 1);
            if (n <= 0) continue;
            try {
                this.typeXml.put(Integer.valueOf(string.substring(0, n).trim()), (n2 < 0 ? string.substring(n + 1) : string.substring(n + 1, n2)).trim());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        Matcher matcher = TREE_ENTRY.matcher(new String(DfStaticObjects.read(new File(file, "xml-files/gamelogicinfo/resourcetree.xml")), "UTF-8"));
        while (matcher.find()) {
            this.resIds.put(matcher.group(1).toLowerCase(Locale.ROOT), Integer.valueOf(matcher.group(2)));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static DfStaticObjects get() {
        DfStaticObjects dfStaticObjects = instance;
        if (dfStaticObjects != null || failed) {
            return dfStaticObjects;
        }
        Class<DfStaticObjects> clazz = DfStaticObjects.class;
        synchronized (DfStaticObjects.class) {
            if (instance != null || failed) {
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return instance;
            }
            try {
                File file = new File(System.getProperty("dfhost.dataRoot", TerrainHeight.DEFAULT_ROOT));
                long l = System.currentTimeMillis();
                instance = dfStaticObjects = new DfStaticObjects(file);
                DfInteractGuard.log("static objects: " + dfStaticObjects.typeXml.size() + " type ids, " + dfStaticObjects.resIds.size() + " resources, " + dfStaticObjects.tiles.levels.size() + " levels under " + file + " (" + (System.currentTimeMillis() - l) + " ms)");
                if (!"false".equalsIgnoreCase(System.getProperty("dfhost.validate.prewarm", "true"))) {
                    final DfStaticObjects dfStaticObjects2 = dfStaticObjects;
                    Thread thread = new Thread(new Runnable(){

                        @Override
                        public void run() {
                            dfStaticObjects2.prewarm();
                        }
                    }, "dfhost-validate-static");
                    thread.setDaemon(true);
                    thread.setPriority(1);
                    thread.start();
                }
            }
            catch (Throwable throwable) {
                failed = true;
                DfInteractGuard.log("static objects UNAVAILABLE (static checks allow everything): " + throwable);
            }
            return instance;
        }
    }

    void prewarm() {
        long l = System.currentTimeMillis();
        for (Tiles.Level level : this.tiles.levels) {
            try {
                this.level(level);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            Thread.yield();
        }
        DfInteractGuard.log("static objects: pre-loaded " + this.levelsLoaded + " levels, " + this.kept + " typed records in " + (System.currentTimeMillis() - l) + " ms");
    }

    public int resource(String string) {
        Integer n = string == null ? null : this.resIds.get(string.toLowerCase(Locale.ROOT));
        return n == null ? 0 : n;
    }

    private synchronized int typeResource(int n) {
        Integer n2 = this.typeRes.get(n);
        if (n2 != null) {
            return n2;
        }
        int n3 = 0;
        String string = this.typeXml.get(n);
        if (string != null) {
            try {
                File file = new File(this.root, "xml/" + string);
                if (file.isFile()) {
                    Object object;
                    String string2 = new String(DfStaticObjects.read(file), "UTF-8");
                    Matcher matcher = GAMEINFO_RES.matcher(string2);
                    if (matcher.find() && !((String)(object = matcher.group(1).trim().toLowerCase(Locale.ROOT))).equals("r_generic prop") && !((String)object).equals("r_props") && !((String)object).equals("r_terrain")) {
                        n3 = this.resource((String)object);
                    }
                    object = BOUNDS.matcher(string2);
                    if (n3 > 0 && ((Matcher)object).find()) {
                        float f = Float.parseFloat(((Matcher)object).group(1));
                        float f2 = Float.parseFloat(((Matcher)object).group(2));
                        float f3 = Float.parseFloat(((Matcher)object).group(3));
                        float f4 = Float.parseFloat(((Matcher)object).group(4));
                        float f5 = Float.parseFloat(((Matcher)object).group(5));
                        float f6 = Float.parseFloat(((Matcher)object).group(6));
                        float f7 = Math.max(Math.abs(f), Math.abs(f4));
                        float f8 = Math.max(Math.abs(f3), Math.abs(f6));
                        float f9 = (float)Math.sqrt(f7 * f7 + f8 * f8);
                        if (matcher.group(1).trim().toLowerCase(Locale.ROOT).startsWith("r_logging")) {
                            f9 = Math.min(f9, TRUNK);
                        }
                        this.typeExt.put(n, new float[]{f9, Math.min(f2, f5), Math.max(f2, f5)});
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.typeRes.put(n, n3);
        return n3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Lvl level(Tiles.Level level) {
        Object object;
        Lvl lvl2;
        long l;
        block19: {
            Map<String, Lvl> map2 = this.levels;
            synchronized (map2) {
                Lvl lvl3 = this.levels.get(level.name);
                if (lvl3 != null || this.levels.containsKey(level.name)) {
                    return lvl3;
                }
            }
            l = System.currentTimeMillis();
            lvl2 = null;
            try {
                object = new File(this.root, "level/" + level.file);
                if (!((File)object).isFile()) {
                    object = new File(this.root, "level/" + level.name + ".lvl");
                }
                if (!((File)object).isFile()) break block19;
                LevelObjects.Lvl lvl4 = LevelObjects.readLvl((File)object);
                ArrayList<LevelObjects.Placed> arrayList = new ArrayList<LevelObjects.Placed>();
                ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
                for (LevelObjects.Placed placed : lvl4.objects) {
                    int n = this.typeResource(placed.typeId);
                    if (n <= 0) continue;
                    arrayList.add(placed);
                    arrayList2.add(n);
                }
                lvl2 = new Lvl();
                lvl2.name = level.name;
                lvl2.minX = level.minX;
                lvl2.maxX = level.maxX;
                lvl2.minZ = level.minZ;
                lvl2.maxZ = level.maxZ;
                lvl2.n = arrayList.size();
                lvl2.guid = new int[lvl2.n];
                lvl2.res = new int[lvl2.n];
                lvl2.pos = new float[3 * lvl2.n];
                lvl2.ext = new float[3 * lvl2.n];
                lvl2.box = new float[6 * lvl2.n];
                for (int i = 0; i < lvl2.n; ++i) {
                    int n;
                    float[] fArray;
                    LevelObjects.Placed placed;
                    placed = (LevelObjects.Placed)arrayList.get(i);
                    lvl2.guid[i] = placed.guid;
                    lvl2.res[i] = (Integer)arrayList2.get(i);
                    lvl2.pos[3 * i] = placed.x;
                    lvl2.pos[3 * i + 1] = placed.y;
                    lvl2.pos[3 * i + 2] = placed.z;
                    DfStaticObjects dfStaticObjects = this;
                    synchronized (dfStaticObjects) {
                        fArray = this.typeExt.get(placed.typeId);
                    }
                    for (n = 0; n < 3; ++n) {
                        lvl2.ext[3 * i + n] = fArray == null ? Float.NaN : fArray[n];
                    }
                    for (n = 0; n < 6; ++n) {
                        lvl2.box[6 * i + n] = placed.box == null || !placed.single ? Float.NaN : placed.box[n];
                    }
                }
            }
            catch (Exception exception) {
                DfInteractGuard.log("static objects: level " + level.name + " unreadable: " + exception);
            }
        }
        object = this.levels;
        synchronized (object) {
            if (!this.levels.containsKey(level.name)) {
                this.levels.put(level.name, lvl2);
                ++this.levelsLoaded;
                if (lvl2 != null) {
                    this.kept += (long)lvl2.n;
                }
                this.loadMs += System.currentTimeMillis() - l;
            }
            return this.levels.get(level.name);
        }
    }

    public List<Hit> near(float f, float f2, float f3, float f4) {
        ArrayList<Hit> arrayList = new ArrayList<Hit>();
        for (Tiles.Level level : this.tiles.levels) {
            Lvl lvl2;
            if (f < level.minX - f4 || f > level.maxX + f4 || f3 < level.minZ - f4 || f3 > level.maxZ + f4 || (lvl2 = this.level(level)) == null) continue;
            for (int i = 0; i < lvl2.n; ++i) {
                float f5;
                float f6 = lvl2.pos[3 * i] - f;
                float f7 = lvl2.pos[3 * i + 1] - f2;
                float f8 = lvl2.pos[3 * i + 2] - f3;
                if (!Float.isNaN(lvl2.ext[3 * i])) {
                    float f9 = Math.max(0.0f, (float)Math.sqrt(f6 * f6 + f8 * f8) - lvl2.ext[3 * i]);
                    float f10 = Math.max(0.0f, Math.max(lvl2.pos[3 * i + 1] + lvl2.ext[3 * i + 1] - f2, f2 - (lvl2.pos[3 * i + 1] + lvl2.ext[3 * i + 2])));
                    f5 = (float)Math.sqrt(f9 * f9 + f10 * f10);
                } else {
                    f5 = !Float.isNaN(lvl2.box[6 * i]) ? DfStaticObjects.boxDist(lvl2.box, 6 * i, f, f2, f3) : (float)Math.sqrt(f6 * f6 + f7 * f7 + f8 * f8);
                }
                if (f5 > f4) continue;
                Hit hit2 = new Hit();
                hit2.res = lvl2.res[i];
                hit2.guid = lvl2.guid[i];
                hit2.x = lvl2.pos[3 * i];
                hit2.y = lvl2.pos[3 * i + 1];
                hit2.z = lvl2.pos[3 * i + 2];
                hit2.dist = f5;
                hit2.level = lvl2.name;
                arrayList.add(hit2);
            }
        }
        return arrayList;
    }

    static float boxDist(float[] fArray, int n, float f, float f2, float f3) {
        float f4 = Math.max(Math.max(fArray[n] - f, 0.0f), f - fArray[n + 3]);
        float f5 = Math.max(Math.max(fArray[n + 1] - f2, 0.0f), f2 - fArray[n + 4]);
        float f6 = Math.max(Math.max(fArray[n + 2] - f3, 0.0f), f3 - fArray[n + 5]);
        return (float)Math.sqrt(f4 * f4 + f5 * f5 + f6 * f6);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String report() {
        Map<String, Lvl> map2 = this.levels;
        synchronized (map2) {
            return "static objects: " + this.levelsLoaded + " of " + this.tiles.levels.size() + " levels loaded, " + this.kept + " typed records, " + this.loadMs + " ms reading";
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static byte[] read(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int n;
            byte[] byArray = new byte[(int)file.length()];
            for (int i = 0; i < byArray.length && (n = fileInputStream.read(byArray, i, byArray.length - i)) >= 0; i += n) {
            }
            byte[] byArray2 = byArray;
            return byArray2;
        }
        finally {
            fileInputStream.close();
        }
    }

    public static void main(String[] stringArray) throws Exception {
        if (stringArray.length > 4) {
            System.setProperty("dfhost.dataRoot", stringArray[4]);
        }
        DfStaticObjects dfStaticObjects = new DfStaticObjects(new File(System.getProperty("dfhost.dataRoot", TerrainHeight.DEFAULT_ROOT)));
        long l = System.currentTimeMillis();
        if (stringArray.length > 0 && stringArray[0].equals("all")) {
            dfStaticObjects.prewarm();
            System.out.println(dfStaticObjects.report() + ", heap used " + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory() >> 20) + " MB");
            return;
        }
        List<Hit> list = dfStaticObjects.near(Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]), Float.parseFloat(stringArray[3]));
        for (Hit hit2 : list) {
            System.out.println(hit2 + " " + dfStaticObjects.nameOf(hit2.res));
        }
        System.out.println(list.size() + " hits in " + (System.currentTimeMillis() - l) + " ms; " + dfStaticObjects.report());
    }

    String nameOf(int n) {
        for (Map.Entry<String, Integer> entry : this.resIds.entrySet()) {
            if (entry.getValue() != n) continue;
            return entry.getKey();
        }
        return "?";
    }

    static final class Lvl {
        String name;
        float minX;
        float maxX;
        float minZ;
        float maxZ;
        int n;
        int[] guid;
        int[] res;
        float[] pos;
        float[] ext;
        float[] box;

        Lvl() {
        }
    }

    public static final class Hit {
        public int res;
        public int guid;
        public float x;
        public float y;
        public float z;
        public float dist;
        public String level;

        public String toString() {
            return String.format(Locale.ROOT, "%s guid %d res %d at [%.1f, %.1f, %.1f] %.1f m", this.level, this.guid, this.res, Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.z), Float.valueOf(this.dist));
        }
    }
}

