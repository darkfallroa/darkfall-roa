// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.terrain;

import dfhost.terrain.MeshFiles;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.TerrainTile;
import dfhost.terrain.Tiles;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public final class LevelObjects {
    public static final float PAD = 0.2f;
    public final File root;
    public final File overlay;
    public int overlaySchemes;
    public int overlayXml;
    public final List<XmlObject> library = new ArrayList<XmlObject>();
    public final Map<String, XmlObject> byPath = new HashMap<String, XmlObject>();
    public final Map<Integer, XmlObject> types = new HashMap<Integer, XmlObject>();
    public final Map<Integer, String> notes = new TreeMap<Integer, String>();
    public final Map<Integer, String> unresolved = new TreeMap<Integer, String>();
    public int xmlFiles;
    private final Map<String, String> meshDir = new HashMap<String, String>();
    private final Map<String, File> collDir = new HashMap<String, File>();
    private final Map<String, Lvl> lvlCache = new HashMap<String, Lvl>();
    private final Map<String, float[]> vertCache = new LinkedHashMap<String, float[]>(64, 0.75f, true);
    private long vertCacheFloats;
    private final Map<String, MeshFiles.Soup> collCache = new LinkedHashMap<String, MeshFiles.Soup>(64, 0.75f, true);
    private long collCacheFloats;
    public boolean verbose;
    public long vertCacheLimit = 60000000L;
    public long collCacheLimit = 80000000L;
    public float minObjectSize = 0.6f;

    public LevelObjects(File file) throws IOException {
        this(file, true);
    }

    public LevelObjects(File file, boolean bl) throws IOException {
        this.root = file;
        this.overlay = LevelObjects.overlayFolder();
        LevelObjects.index(new File(file, "mesh"), this.meshDir);
        LevelObjects.indexFiles(new File(file, "collision/partial"), this.collDir);
        if (this.overlay != null) {
            this.overlaySchemes = LevelObjects.indexFiles(new File(this.overlay, "collision/partial"), this.collDir);
            this.overlayXml = LevelObjects.countXml(new File(this.overlay, "xml"));
            System.out.println("LevelObjects: collision overlay " + this.overlay + ": " + this.overlaySchemes + " scheme files, " + this.overlayXml + " xml definitions");
        }
        if (bl) {
            this.scanXml(new File(file, "xml"), "");
        }
        Collections.sort(this.library, new Comparator<XmlObject>(){

            @Override
            public int compare(XmlObject xmlObject, XmlObject xmlObject2) {
                return xmlObject.path.compareTo(xmlObject2.path);
            }
        });
    }

    public synchronized XmlObject definition(String string) {
        XmlObject xmlObject = this.byPath.get(string);
        if (xmlObject != null || this.byPath.containsKey(string)) {
            return xmlObject;
        }
        try {
            xmlObject = LevelObjects.parseXml(this.xmlFile(string), string);
        }
        catch (IOException iOException) {
            xmlObject = null;
        }
        this.byPath.put(string, xmlObject);
        return xmlObject;
    }

    private static void index(File file, Map<String, String> map2) {
        String[] stringArray = file.list();
        if (stringArray == null) {
            return;
        }
        for (String string : stringArray) {
            map2.put(string.toLowerCase(Locale.ROOT), string);
        }
    }

    public File meshFile(String string) {
        String string2 = this.meshDir.get(string.toLowerCase(Locale.ROOT));
        return string2 == null ? null : new File(this.root, "mesh/" + string2);
    }

    public File collisionFile(String string) {
        return this.collDir.get(string.toLowerCase(Locale.ROOT));
    }

    static File overlayFolder() {
        String string = System.getProperty("dfhost.collisionOverlay", "").trim();
        if (string.length() == 0 || string.equalsIgnoreCase("off") || string.equalsIgnoreCase("none") || string.equalsIgnoreCase("false")) {
            return null;
        }
        File file = new File(string);
        if (!new File(file, "collision/partial").isDirectory()) {
            System.out.println("LevelObjects: collision overlay " + file + " has no collision/partial folder - ignored");
            return null;
        }
        return file;
    }

    private static int indexFiles(File file, Map<String, File> map2) {
        String[] stringArray = file.list();
        if (stringArray == null) {
            return 0;
        }
        int n = 0;
        for (String string : stringArray) {
            map2.put(string.toLowerCase(Locale.ROOT), new File(file, string));
            ++n;
        }
        return n;
    }

    private static int countXml(File file) {
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return 0;
        }
        int n = 0;
        for (File file2 : fileArray) {
            n += file2.isDirectory() ? LevelObjects.countXml(file2) : (file2.getName().toLowerCase(Locale.ROOT).endsWith(".xml") ? 1 : 0);
        }
        return n;
    }

    public File xmlFile(String string) {
        File file;
        if (this.overlay != null && (file = new File(this.overlay, "xml/" + string)).isFile()) {
            return file;
        }
        return new File(this.root, "xml/" + string);
    }

    private void scanXml(File file, String string) throws IOException {
        Object[] objectArray = file.listFiles();
        if (objectArray == null) {
            return;
        }
        Arrays.sort(objectArray);
        for (Object object : objectArray) {
            if (((File)object).isDirectory()) {
                this.scanXml((File)object, string + ((File)object).getName() + "/");
                continue;
            }
            if (!((File)object).getName().toLowerCase(Locale.ROOT).endsWith(".xml")) continue;
            ++this.xmlFiles;
            XmlObject xmlObject = LevelObjects.parseXml((File)(this.overlay != null ? this.xmlFile(string + ((File)object).getName()) : object), string + ((File)object).getName());
            if (xmlObject == null) continue;
            this.byPath.put(xmlObject.path, xmlObject);
            if (xmlObject.bb == null) continue;
            this.library.add(xmlObject);
        }
    }

    static XmlObject parseXml(File file, String string) throws IOException {
        int n;
        int n2;
        int n3;
        String string2 = new String(Tiles.readBytes(file), "ISO-8859-1");
        int n4 = string2.indexOf("<ObjectType>");
        if (n4 < 0) {
            return null;
        }
        String string3 = LevelObjects.value(string2, string2.indexOf("<SFString", n4));
        XmlObject xmlObject = new XmlObject();
        xmlObject.path = string;
        if (string.startsWith("dfuw/")) {
            xmlObject.importedLiquid = "Liquid".equalsIgnoreCase(LevelObjects.value(string2, string2.indexOf("<PhysicsObjectType ")));
        }
        xmlObject.animated = string3 != null && string3.equalsIgnoreCase("ANIMATEDOBJECT");
        int n5 = string2.indexOf("<FileName>");
        if (n5 >= 0 && (n3 = string2.indexOf("<Normal>", n5)) >= 0) {
            xmlObject.mesh = LevelObjects.value(string2, string2.indexOf("<SFString", n3));
        }
        if ((n3 = string2.indexOf("<BoundingBox>")) >= 0) {
            n2 = string2.indexOf("<Min>", n3);
            n = string2.indexOf("<Max>", n3);
            if (n2 >= 0 && n >= 0) {
                float[] fArray = LevelObjects.vec3(string2, string2.indexOf("<SFVector3", n2));
                float[] fArray2 = LevelObjects.vec3(string2, string2.indexOf("<SFVector3", n));
                if (fArray != null && fArray2 != null) {
                    xmlObject.bb = new float[]{fArray[0], fArray[1], fArray[2], fArray2[0], fArray2[1], fArray2[2]};
                }
            }
        }
        if ((n2 = string2.indexOf("<StaticScheme>")) >= 0) {
            n = string2.indexOf("</StaticScheme>", n2);
            xmlObject.schemeType = LevelObjects.attr(string2, n2, n, "<Type Value=\"");
            xmlObject.schemeFile = LevelObjects.attr(string2, n2, n, "<FileName Value=\"");
        }
        return xmlObject;
    }

    private static String value(String string, int n) {
        if (n < 0) {
            return null;
        }
        int n2 = string.indexOf("Value=\"", n);
        if (n2 < 0) {
            return null;
        }
        int n3 = string.indexOf(34, n2 + 7);
        return n3 < 0 ? null : string.substring(n2 + 7, n3);
    }

    private static String attr(String string, int n, int n2, String string2) {
        int n3 = string.indexOf(string2, n);
        if (n3 < 0 || n2 >= 0 && n3 > n2) {
            return null;
        }
        int n4 = string.indexOf(34, n3 + string2.length());
        return n4 < 0 ? null : string.substring(n3 + string2.length(), n4);
    }

    private static float[] vec3(String string, int n) {
        if (n < 0) {
            return null;
        }
        try {
            int n2 = string.indexOf("X=\"", n);
            int n3 = string.indexOf("Y=\"", n);
            int n4 = string.indexOf("Z=\"", n);
            if (n2 < 0 || n3 < 0 || n4 < 0) {
                return null;
            }
            return new float[]{Float.parseFloat(string.substring(n2 + 3, string.indexOf(34, n2 + 3))), Float.parseFloat(string.substring(n3 + 3, string.indexOf(34, n3 + 3))), Float.parseFloat(string.substring(n4 + 3, string.indexOf(34, n4 + 3)))};
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static Lvl readLvl(File file) throws IOException {
        int n;
        Object object;
        int n2;
        Object object2;
        int n3;
        ByteBuffer byteBuffer = ByteBuffer.wrap(Tiles.readBytes(file)).order(ByteOrder.LITTLE_ENDIAN);
        if (byteBuffer.remaining() < 28 || byteBuffer.getInt(0) != 1447839315) {
            throw new IOException("not SFLV: " + file);
        }
        int n4 = byteBuffer.getInt(4);
        if (n4 != 1 && n4 != 2) {
            throw new IOException("unsupported SFLV version: " + n4);
        }
        Lvl lvl2 = new Lvl();
        lvl2.name = file.getName().toLowerCase(Locale.ROOT).replace(".lvl", "");
        lvl2.cx = byteBuffer.getFloat(8);
        lvl2.cy = byteBuffer.getFloat(12);
        lvl2.cz = byteBuffer.getFloat(16);
        lvl2.radius = byteBuffer.getFloat(20);
        int n5 = byteBuffer.getInt(24);
        if (n5 < 0 || 28L + 37L * (long)n5 > (long)byteBuffer.limit()) {
            throw new IOException("bad object count " + n5 + ": " + file);
        }
        int n6 = 28;
        HashMap<Integer, Object> hashMap = new HashMap<Integer, Object>();
        for (n3 = 0; n3 < n5; ++n3) {
            if (n6 + 37 > byteBuffer.limit()) {
                throw new IOException("truncated placement: " + file);
            }
            object2 = new Placed();
            ((Placed)object2).guid = byteBuffer.getInt(n6);
            ((Placed)object2).flags = byteBuffer.get(n6 + 8) & 0xFF;
            ((Placed)object2).x = byteBuffer.getFloat(n6 + 9);
            ((Placed)object2).y = byteBuffer.getFloat(n6 + 13);
            ((Placed)object2).z = byteBuffer.getFloat(n6 + 17);
            ((Placed)object2).rx = byteBuffer.getFloat(n6 + 21);
            ((Placed)object2).ry = byteBuffer.getFloat(n6 + 25);
            ((Placed)object2).rz = byteBuffer.getFloat(n6 + 29);
            ((Placed)object2).typeId = byteBuffer.getInt(n6 + 33);
            lvl2.objects.add((Placed)object2);
            hashMap.put(((Placed)object2).guid, object2);
            n6 += 37;
            if (n4 != 2) continue;
            if (n6 + 4 > byteBuffer.limit()) {
                throw new IOException("missing placement path length: " + file);
            }
            n2 = byteBuffer.getInt(n6);
            if (n2 < 0 || n2 > 4096 || n2 > byteBuffer.limit() - (n6 += 4)) {
                throw new IOException("invalid placement path: " + file);
            }
            object = new String(byteBuffer.array(), n6, n2, StandardCharsets.UTF_8);
            n6 += n2;
            n = ((String)object).indexOf(0);
            if (n >= 0) {
                object = ((String)object).substring(0, n);
            }
            object = ((String)object).replace('\\', '/');
            while (((String)object).startsWith("/")) {
                object = ((String)object).substring(1);
            }
            ((Placed)object2).embeddedPath = ((String)object).startsWith("xml/") && !((String)object).contains(":") && !Arrays.asList(((String)object).split("/")).contains("..") ? ((String)object).substring(4) : "";
        }
        if (n6 + 4 > byteBuffer.limit()) {
            return lvl2;
        }
        n3 = byteBuffer.getInt(n6);
        if (n3 < 0 || (long)(n6 += 4) + 12L * (long)n3 > (long)byteBuffer.limit()) {
            return lvl2;
        }
        object2 = new HashMap();
        for (n2 = 0; n2 < n3; ++n2) {
            object = (Placed)hashMap.get(byteBuffer.getInt(n6));
            n = byteBuffer.getInt(n6 + 8);
            if (object != null) {
                object2.put(n, object);
            }
            n6 += 12;
        }
        if (n6 + 4 > byteBuffer.limit()) {
            return lvl2;
        }
        n2 = byteBuffer.getInt(n6);
        if (n2 < 0 || (long)(n6 += 4) + 32L * (long)n2 > (long)byteBuffer.limit()) {
            return lvl2;
        }
        for (int i = 0; i < n2; ++i) {
            n = byteBuffer.getInt(n6 + 24);
            int n7 = byteBuffer.getInt(n6 + 28);
            if (n7 > 0) {
                float[] fArray = new float[]{byteBuffer.getFloat(n6) + lvl2.cx, byteBuffer.getFloat(n6 + 4) + lvl2.cy, byteBuffer.getFloat(n6 + 8) + lvl2.cz, byteBuffer.getFloat(n6 + 12) + lvl2.cx, byteBuffer.getFloat(n6 + 16) + lvl2.cy, byteBuffer.getFloat(n6 + 20) + lvl2.cz};
                for (int j = 0; j < n7; ++j) {
                    Placed placed = (Placed)object2.get(n + j);
                    if (placed == null) continue;
                    placed.box = fArray;
                    placed.single = n7 == 1;
                }
            }
            n6 += 32;
        }
        return lvl2;
    }

    public synchronized Lvl level(Tiles.Level level) {
        File file;
        String string;
        Lvl lvl2 = this.lvlCache.get(level.name);
        if (lvl2 != null || this.lvlCache.containsKey(level.name)) {
            return lvl2;
        }
        File file2 = new File(this.root, "level/" + level.file);
        if (!file2.isFile()) {
            file2 = new File(this.root, "level/" + level.name + ".lvl");
        }
        if ((string = System.getProperty("dfhost.terrainPreview")) != null && level.name.matches("[a-z]{1,2}\\d{2}") && (file = new File(string, "level/" + level.name + ".lvl")).isFile()) {
            file2 = file;
        }
        try {
            lvl2 = file2.isFile() ? LevelObjects.readLvl(file2) : null;
        }
        catch (IOException iOException) {
            lvl2 = null;
        }
        this.lvlCache.put(level.name, lvl2);
        return lvl2;
    }

    public synchronized void forget(String string) {
        this.lvlCache.remove(string);
    }

    public static float[] rotation(float f, float f2, float f3) {
        double d = Math.cos(f);
        double d2 = Math.sin(f);
        double d3 = Math.cos(f2);
        double d4 = Math.sin(f2);
        double d5 = Math.cos(f3);
        double d6 = Math.sin(f3);
        double[] dArray = new double[]{d5, -d6, 0.0, d * d6, d * d5, -d2, d2 * d6, d2 * d5, d};
        return new float[]{(float)(d3 * dArray[0] + d4 * dArray[6]), (float)(d3 * dArray[1] + d4 * dArray[7]), (float)(d3 * dArray[2] + d4 * dArray[8]), (float)dArray[3], (float)dArray[4], (float)dArray[5], (float)(-d4 * dArray[0] + d3 * dArray[6]), (float)(-d4 * dArray[1] + d3 * dArray[7]), (float)(-d4 * dArray[2] + d3 * dArray[8])};
    }

    static boolean identity(float f, float f2, float f3) {
        return Math.abs(f) < 1.0E-4f && Math.abs(f2) < 1.0E-4f && Math.abs(f3) < 1.0E-4f;
    }

    static float[] rotatedBox(float[] fArray, float[] fArray2) {
        float[] fArray3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f};
        for (int i = 0; i < 8; ++i) {
            float f = fArray[(i & 1) == 0 ? 0 : 3];
            float f2 = fArray[(i & 2) == 0 ? 1 : 4];
            float f3 = fArray[(i & 4) == 0 ? 2 : 5];
            for (int j = 0; j < 3; ++j) {
                float f4 = fArray2[3 * j] * f + fArray2[3 * j + 1] * f2 + fArray2[3 * j + 2] * f3;
                fArray3[j] = Math.min(fArray3[j], f4);
                fArray3[3 + j] = Math.max(fArray3[3 + j], f4);
            }
        }
        return fArray3;
    }

    static float[] tightBox(float[] fArray, float[] fArray2) {
        float[] fArray3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f};
        for (int i = 0; i < fArray.length; i += 3) {
            float f = fArray[i];
            float f2 = fArray[i + 1];
            float f3 = fArray[i + 2];
            for (int j = 0; j < 3; ++j) {
                float f4 = fArray2[3 * j] * f + fArray2[3 * j + 1] * f2 + fArray2[3 * j + 2] * f3;
                if (f4 < fArray3[j]) {
                    fArray3[j] = f4;
                }
                if (!(f4 > fArray3[3 + j])) continue;
                fArray3[3 + j] = f4;
            }
        }
        return fArray3;
    }

    private synchronized float[] vertices(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        float[] fArray = this.vertCache.get(string2);
        if (fArray != null || this.vertCache.containsKey(string2)) {
            return fArray;
        }
        File file = this.meshFile(string);
        try {
            fArray = file == null ? null : MeshFiles.readSfm((File)file).v;
        }
        catch (IOException iOException) {
            fArray = null;
        }
        if (fArray != null) {
            this.vertCacheFloats += (long)fArray.length;
            while (this.vertCacheFloats > this.vertCacheLimit && !this.vertCache.isEmpty()) {
                String string3 = this.vertCache.keySet().iterator().next();
                float[] fArray2 = this.vertCache.remove(string3);
                if (fArray2 == null) continue;
                this.vertCacheFloats -= (long)fArray2.length;
            }
        }
        this.vertCache.put(string2, fArray);
        return fArray;
    }

    public synchronized int resolve(Collection<Lvl> collection) {
        ArrayList<Placed> arrayList;
        HashMap<Integer, ArrayList<Placed>> hashMap = new HashMap<Integer, ArrayList<Placed>>();
        TreeMap<Integer, Integer> treeMap = new TreeMap<Integer, Integer>();
        for (Lvl iterator : collection) {
            for (Placed placed : iterator.objects) {
                if (placed.embeddedPath != null) continue;
                Integer n = (Integer)treeMap.get(placed.typeId);
                treeMap.put(placed.typeId, n == null ? 1 : n + 1);
                if (placed.box == null || !placed.single) continue;
                arrayList = (ArrayList<Placed>)hashMap.get(placed.typeId);
                if (arrayList == null) {
                    arrayList = new ArrayList<Placed>();
                    hashMap.put(placed.typeId, arrayList);
                }
                arrayList.add(placed);
            }
        }
        int n = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            int n2 = (Integer)entry.getKey();
            if (this.types.containsKey(n2)) continue;
            List list = (List)hashMap.get(n2);
            if (list == null) {
                this.unresolved.put(n2, "no single-object leaf box (" + entry.getValue() + " objects)");
                continue;
            }
            Collections.sort(list, new Comparator<Placed>(){

                @Override
                public int compare(Placed placed, Placed placed2) {
                    return Float.compare(Math.abs(placed.rx) + Math.abs(placed.rz) + 0.01f * Math.abs(placed.ry), Math.abs(placed2.rx) + Math.abs(placed2.rz) + 0.01f * Math.abs(placed2.ry));
                }
            });
            arrayList = null;
            for (int i = 0; i < Math.min(3, list.size()); ++i) {
                Placed placed;
                float[] fArray = new float[]{placed.box[0] - placed.x + 0.2f, placed.box[1] - placed.y + 0.2f, placed.box[2] - placed.z + 0.2f, placed.box[3] - placed.x - 0.2f, placed.box[4] - placed.y - 0.2f, placed.box[5] - placed.z - 0.2f};
                placed = (Placed)list.get(i);
                List<Cand> list2 = this.candidates(fArray, placed.rotation());
                if (list2.isEmpty()) {
                    arrayList = "no xml object with matching bounds " + LevelObjects.fmt(fArray) + " rot (" + LevelObjects.fmt3(placed.rx, placed.ry, placed.rz) + ")";
                    continue;
                }
                Cand cand = list2.get(0);
                if (cand.err > 0.3f) {
                    arrayList = String.format(Locale.ROOT, "closest xml object %s off by %.2f m", cand.o.path, Float.valueOf(cand.err));
                    continue;
                }
                ArrayList<String> arrayList2 = new ArrayList<String>();
                for (int j = 1; j < list2.size() && list2.get((int)j).err < cand.err + 0.02f; ++j) {
                    if (LevelObjects.same(list2.get((int)j).o, cand.o)) continue;
                    arrayList2.add(list2.get((int)j).o.path);
                }
                this.types.put(n2, cand.o);
                ++n;
                if (!arrayList2.isEmpty()) {
                    this.notes.put(n2, "ambiguous: " + cand.o.path + " chosen over " + arrayList2);
                } else if (cand.err > 0.05f) {
                    this.notes.put(n2, String.format(Locale.ROOT, "loose match %.2f m: %s", Float.valueOf(cand.err), cand.o.path));
                }
                arrayList = null;
                break;
            }
            if (arrayList == null || this.types.containsKey(n2)) continue;
            this.unresolved.put(n2, arrayList + " (" + entry.getValue() + " objects)");
        }
        for (Lvl lvl2 : collection) {
            for (Placed placed : lvl2.objects) {
                placed.type = placed.embeddedPath == null ? this.types.get(placed.typeId) : (placed.embeddedPath.isEmpty() ? null : this.definition(placed.embeddedPath));
            }
        }
        return n;
    }

    private static boolean same(XmlObject xmlObject, XmlObject xmlObject2) {
        return xmlObject.mesh != null && xmlObject2.mesh != null && xmlObject.mesh.equalsIgnoreCase(xmlObject2.mesh);
    }

    private List<Cand> candidates(float[] fArray, float[] fArray2) {
        Object object;
        Object object2;
        boolean bl = (double)Math.abs(fArray2[0] - 1.0f) < 1.0E-6 && (double)Math.abs(fArray2[4] - 1.0f) < 1.0E-6 && (double)Math.abs(fArray2[8] - 1.0f) < 1.0E-6;
        ArrayList<Cand> arrayList = new ArrayList<Cand>();
        float f = fArray[3] - fArray[0];
        float f2 = fArray[4] - fArray[1];
        float f3 = fArray[5] - fArray[2];
        for (XmlObject xmlObject : this.library) {
            float f4;
            object2 = bl ? xmlObject.bb : LevelObjects.rotatedBox(xmlObject.bb, fArray2);
            if (object2[0] > fArray[0] + (f4 = 0.12f) || object2[1] > fArray[1] + f4 || object2[2] > fArray[2] + f4 || object2[3] < fArray[3] - f4 || object2[4] < fArray[4] - f4 || object2[5] < fArray[5] - f4) continue;
            reference var12_14 = object2[3] - object2[0];
            reference var13_16 = object2[4] - object2[1];
            object = object2[5] - object2[2];
            if (f < 0.45f * var12_14 - f4 || f2 < 0.45f * var13_16 - f4 || f3 < 0.45f * object - f4) continue;
            float f5 = 0.0f;
            for (int i = 0; i < 6; ++i) {
                f5 = Math.max(f5, Math.abs((float)(object2[i] - fArray[i])));
            }
            arrayList.add(new Cand(xmlObject, f5));
        }
        Collections.sort(arrayList, new Comparator<Cand>(){

            @Override
            public int compare(Cand cand, Cand cand2) {
                return Float.compare(cand.err, cand2.err);
            }
        });
        ArrayList arrayList2 = new ArrayList();
        int n = 0;
        object2 = arrayList.iterator();
        while (object2.hasNext()) {
            Cand cand = (Cand)object2.next();
            if (n >= 40 && !arrayList2.isEmpty()) break;
            if (cand.o.mesh == null) continue;
            float[] fArray3 = this.vertices(cand.o.mesh);
            ++n;
            if (fArray3 == null) {
                if (!bl || !(cand.err < 0.03f)) continue;
                arrayList2.add(new Cand(cand.o, cand.err + 0.02f));
                continue;
            }
            float[] fArray4 = LevelObjects.tightBox(fArray3, fArray2);
            object = 0.0f;
            for (int i = 0; i < 6; ++i) {
                object = Math.max(object, Math.abs(fArray4[i] - fArray[i]));
            }
            arrayList2.add(new Cand(cand.o, (float)object));
        }
        Collections.sort(arrayList2, new Comparator<Cand>(){

            @Override
            public int compare(Cand cand, Cand cand2) {
                return Float.compare(cand.err, cand2.err);
            }
        });
        return arrayList2;
    }

    static String fmt(float[] fArray) {
        StringBuilder stringBuilder = new StringBuilder("[");
        for (int i = 0; i < fArray.length; ++i) {
            stringBuilder.append(i == 0 ? "" : ", ").append(String.format(Locale.ROOT, "%.2f", Float.valueOf(fArray[i])));
        }
        return stringBuilder.append(']').toString();
    }

    static String fmt3(float f, float f2, float f3) {
        return String.format(Locale.ROOT, "%.3f, %.3f, %.3f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    private synchronized MeshFiles.Soup collisionSoup(XmlObject xmlObject) {
        Object object;
        Object object2;
        String string = xmlObject.schemeFile.toLowerCase(Locale.ROOT);
        MeshFiles.Soup soup = this.collCache.get(string);
        if (soup != null || this.collCache.containsKey(string)) {
            return soup;
        }
        try {
            object2 = this.collisionFile(xmlObject.schemeFile);
            if (object2 == null) {
                this.collCache.put(string, null);
                return null;
            }
            object = MeshFiles.readCollision((File)object2);
            if (((MeshFiles.Collision)object).own != null) {
                soup = ((MeshFiles.Collision)object).own;
            } else {
                File file;
                String string2 = string;
                int n = string2.indexOf(".static.");
                if (n > 0) {
                    string2 = string2.substring(0, n);
                }
                if (!string2.endsWith(".sfm")) {
                    string2 = string2 + ".sfm";
                }
                if ((file = this.meshFile(string2)) == null && xmlObject.mesh != null) {
                    file = this.meshFile(xmlObject.mesh);
                }
                if (file == null) {
                    this.collCache.put(string, null);
                    return null;
                }
                MeshFiles.Soup soup2 = MeshFiles.readSfm(file);
                soup = new MeshFiles.Soup();
                soup.v = soup2.v;
                soup.n = soup2.n;
                int[] nArray = new int[3 * ((MeshFiles.Collision)object).items.length];
                int n2 = 0;
                for (int n3 : ((MeshFiles.Collision)object).items) {
                    if (3 * n3 + 2 >= soup2.idx.length) continue;
                    nArray[n2++] = soup2.idx[3 * n3];
                    nArray[n2++] = soup2.idx[3 * n3 + 1];
                    nArray[n2++] = soup2.idx[3 * n3 + 2];
                }
                soup.idx = n2 == nArray.length ? nArray : Arrays.copyOf(nArray, n2);
            }
        }
        catch (IOException iOException) {
            soup = null;
        }
        if (soup != null) {
            this.collCacheFloats += (long)(soup.v.length + soup.idx.length);
            while (this.collCacheFloats > this.collCacheLimit && !this.collCache.isEmpty()) {
                object2 = this.collCache.keySet().iterator().next();
                object = this.collCache.remove(object2);
                if (object == null) continue;
                this.collCacheFloats -= (long)(((MeshFiles.Soup)object).v.length + ((MeshFiles.Soup)object).idx.length);
            }
        }
        this.collCache.put(string, soup);
        return soup;
    }

    public static XmlObject parseDefinition(File file, String string) throws IOException {
        return LevelObjects.parseXml(file, string);
    }

    public MeshFiles.Soup localCollision(XmlObject xmlObject) {
        return LevelObjects.usable(xmlObject) ? this.collisionSoup(xmlObject) : null;
    }

    public static boolean usable(XmlObject xmlObject) {
        return xmlObject != null && xmlObject.schemeType != null && xmlObject.schemeType.equalsIgnoreCase("SFAABBTREECOLLISIONSCHEME") && xmlObject.schemeFile != null && !xmlObject.animated;
    }

    public static boolean isTerrainObject(XmlObject xmlObject) {
        String string = xmlObject.mesh == null ? "" : xmlObject.mesh.toLowerCase(Locale.ROOT);
        return xmlObject.path.toLowerCase(Locale.ROOT).startsWith("terrain/") || string.startsWith("terrain_");
    }

    boolean tooSmall(XmlObject xmlObject) {
        if (xmlObject.bb == null || xmlObject.importedLiquid || TerrainTile.isLiquidName(xmlObject.mesh != null ? xmlObject.mesh : xmlObject.path)) {
            return false;
        }
        float f = xmlObject.bb[3] - xmlObject.bb[0];
        float f2 = xmlObject.bb[4] - xmlObject.bb[1];
        float f3 = xmlObject.bb[5] - xmlObject.bb[2];
        return f < this.minObjectSize && f3 < this.minObjectSize || f2 < 0.25f;
    }

    public List<PlacedSoup> geometry(Lvl lvl2, Set<String> set, GeometryStats geometryStats) {
        ArrayList<PlacedSoup> arrayList = new ArrayList<PlacedSoup>();
        if (lvl2 == null) {
            return arrayList;
        }
        if (geometryStats == null) {
            geometryStats = new GeometryStats();
        }
        for (Placed placed : lvl2.objects) {
            float f;
            float f2;
            float f3;
            int n;
            Object object;
            ++geometryStats.objects;
            XmlObject xmlObject = placed.type;
            if (xmlObject == null) continue;
            ++geometryStats.resolved;
            if (LevelObjects.isTerrainObject(xmlObject)) {
                ++geometryStats.skippedTerrain;
                continue;
            }
            if (!LevelObjects.usable(xmlObject)) {
                ++geometryStats.noScheme;
                continue;
            }
            if (this.tooSmall(xmlObject)) {
                ++geometryStats.small;
                continue;
            }
            ++geometryStats.usable;
            if (set != null) {
                object = xmlObject.schemeFile.toLowerCase(Locale.ROOT);
                int n2 = ((String)object).indexOf(".static.");
                if (n2 > 0) {
                    object = ((String)object).substring(0, n2);
                }
                if (((String)object).endsWith(".sfm")) {
                    object = ((String)object).substring(0, ((String)object).length() - 4);
                }
                if (set.contains(object)) continue;
            }
            if ((object = this.collisionSoup(xmlObject)) == null) {
                if (geometryStats.missing.size() >= 50) continue;
                geometryStats.missing.add(xmlObject.schemeFile);
                continue;
            }
            PlacedSoup placedSoup = new PlacedSoup();
            placedSoup.placed = placed;
            placedSoup.name = xmlObject.mesh != null ? xmlObject.mesh : xmlObject.path;
            placedSoup.liquid = xmlObject.importedLiquid || TerrainTile.isLiquidName(placedSoup.name);
            MeshFiles.Soup soup = new MeshFiles.Soup();
            float[] fArray = placed.rotation();
            soup.v = new float[((MeshFiles.Soup)object).v.length];
            for (n = 0; n < ((MeshFiles.Soup)object).v.length; n += 3) {
                f3 = ((MeshFiles.Soup)object).v[n];
                f2 = ((MeshFiles.Soup)object).v[n + 1];
                f = ((MeshFiles.Soup)object).v[n + 2];
                soup.v[n] = fArray[0] * f3 + fArray[1] * f2 + fArray[2] * f + placed.x;
                soup.v[n + 1] = fArray[3] * f3 + fArray[4] * f2 + fArray[5] * f + placed.y;
                soup.v[n + 2] = fArray[6] * f3 + fArray[7] * f2 + fArray[8] * f + placed.z;
            }
            if (((MeshFiles.Soup)object).n != null) {
                soup.n = new float[((MeshFiles.Soup)object).n.length];
                for (n = 0; n < ((MeshFiles.Soup)object).n.length; n += 3) {
                    f3 = ((MeshFiles.Soup)object).n[n];
                    f2 = ((MeshFiles.Soup)object).n[n + 1];
                    f = ((MeshFiles.Soup)object).n[n + 2];
                    soup.n[n] = fArray[0] * f3 + fArray[1] * f2 + fArray[2] * f;
                    soup.n[n + 1] = fArray[3] * f3 + fArray[4] * f2 + fArray[5] * f;
                    soup.n[n + 2] = fArray[6] * f3 + fArray[7] * f2 + fArray[8] * f;
                }
            }
            soup.idx = ((MeshFiles.Soup)object).idx;
            placedSoup.soup = soup;
            ++geometryStats.placed;
            geometryStats.tris += soup.idx.length / 3;
            arrayList.add(placedSoup);
        }
        return arrayList;
    }

    public static void main(String[] stringArray) throws Exception {
        Object object;
        String string = TerrainHeight.DEFAULT_ROOT;
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl = false;
        boolean bl2 = false;
        String string2 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].equals("-root")) {
                string = stringArray[++i];
                continue;
            }
            if (stringArray[i].equals("-dungeons")) {
                bl = true;
                continue;
            }
            if (stringArray[i].equals("-all")) {
                bl2 = true;
                continue;
            }
            if (stringArray[i].equals("-levels")) {
                arrayList.addAll(Arrays.asList(stringArray[++i].toLowerCase(Locale.ROOT).split(",")));
                continue;
            }
            if (!stringArray[i].equals("-csv")) continue;
            string2 = stringArray[++i];
        }
        long l = System.currentTimeMillis();
        File file = new File(string);
        Tiles tiles = new Tiles(file);
        LevelObjects levelObjects = new LevelObjects(file);
        System.out.println(String.format(Locale.ROOT, "xml objects: %d files, %d definitions, %d with bounds (%d ms)", levelObjects.xmlFiles, levelObjects.byPath.size(), levelObjects.library.size(), System.currentTimeMillis() - l));
        ArrayList<Lvl> arrayList2 = new ArrayList<Lvl>();
        HashSet<String> hashSet = new HashSet<String>();
        for (Tiles.Level object2 : tiles.levels) {
            Lvl n2;
            boolean lvl3 = bl2 || arrayList.contains(object2.name) || bl && object2.name.contains("_dungeon");
            if (!lvl3 || !hashSet.add(object2.name) || (n2 = levelObjects.level(object2)) == null) continue;
            arrayList2.add(n2);
        }
        int n = 0;
        for (Lvl lvl2 : arrayList2) {
            n += lvl2.objects.size();
        }
        System.out.println("levels: " + arrayList2.size() + ", objects: " + n);
        long l2 = System.currentTimeMillis();
        int n2 = levelObjects.resolve(arrayList2);
        System.out.println(String.format(Locale.ROOT, "resolved %d type ids, %d unresolved, %d notes (%d ms)", n2, levelObjects.unresolved.size(), levelObjects.notes.size(), System.currentTimeMillis() - l2));
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (Lvl lvl3 : arrayList2) {
            GeometryStats geometryStats = new GeometryStats();
            object = levelObjects.geometry(lvl3, null, geometryStats);
            n3 += geometryStats.placed;
            n4 += geometryStats.tris;
            n5 += geometryStats.resolved;
            System.out.println(String.format(Locale.ROOT, "%-16s objects %5d resolved %5d usable %5d placed %5d tris %8d terrain-objects %d no-scheme %d%s", lvl3.name, geometryStats.objects, geometryStats.resolved, geometryStats.usable, geometryStats.placed, geometryStats.tris, geometryStats.skippedTerrain, geometryStats.noScheme, geometryStats.missing.isEmpty() ? "" : " missing schemes " + geometryStats.missing));
        }
        System.out.println(String.format(Locale.ROOT, "objects %d, resolved %d (%.1f%%), with collision geometry %d, %d triangles", n, n5, 100.0 * (double)n5 / (double)Math.max(1, n), n3, n4));
        for (Map.Entry entry : levelObjects.notes.entrySet()) {
            System.out.println("note " + entry.getKey() + ": " + (String)entry.getValue());
        }
        for (Map.Entry entry : levelObjects.unresolved.entrySet()) {
            System.out.println("unresolved " + entry.getKey() + ": " + (String)entry.getValue());
        }
        if (string2 != null) {
            PrintStream printStream = new PrintStream(new FileOutputStream(string2), false, "UTF-8");
            printStream.println("type_id,xml,mesh,scheme_type,scheme_file,note");
            for (Map.Entry<Integer, XmlObject> entry : new TreeMap<Integer, XmlObject>(levelObjects.types).entrySet()) {
                object = entry.getValue();
                String string3 = levelObjects.notes.get(entry.getKey());
                printStream.println(entry.getKey() + "," + ((XmlObject)object).path + "," + ((XmlObject)object).mesh + "," + ((XmlObject)object).schemeType + "," + ((XmlObject)object).schemeFile + "," + (string3 == null ? "" : string3.replace(',', ';')));
            }
            printStream.close();
        }
        System.out.println("total " + (System.currentTimeMillis() - l) + " ms");
    }

    public static final class GeometryStats {
        public int objects;
        public int resolved;
        public int usable;
        public int placed;
        public int skippedTerrain;
        public int noScheme;
        public int small;
        public int tris;
        public final List<String> missing = new ArrayList<String>();
    }

    private static final class Cand {
        XmlObject o;
        float err;

        Cand(XmlObject xmlObject, float f) {
            this.o = xmlObject;
            this.err = f;
        }
    }

    public static final class PlacedSoup {
        public MeshFiles.Soup soup;
        public boolean liquid;
        public String name;
        public Placed placed;
    }

    public static final class Lvl {
        public String name;
        public float cx;
        public float cy;
        public float cz;
        public float radius;
        public final List<Placed> objects = new ArrayList<Placed>();
    }

    public static final class Placed {
        public int guid;
        public int typeId;
        public int flags;
        public float x;
        public float y;
        public float z;
        public float rx;
        public float ry;
        public float rz;
        public float[] box;
        public boolean single;
        public String embeddedPath;
        public XmlObject type;

        public float[] rotation() {
            return LevelObjects.rotation(this.rx, this.ry, this.rz);
        }
    }

    public static final class XmlObject {
        public boolean importedLiquid;
        public String path;
        public String mesh;
        public float[] bb;
        public String schemeType;
        public String schemeFile;
        public boolean animated;

        public String folder() {
            int n = this.path.lastIndexOf(47);
            return n < 0 ? "" : this.path.substring(0, n);
        }

        public String toString() {
            return this.path;
        }
    }
}

