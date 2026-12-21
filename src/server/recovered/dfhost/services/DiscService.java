package dfhost.services;

import dfhost.services.CastMotion;
import dfhost.services.DataFiles;
import dfhost.services.Ground;
import dfhost.services.LosService;
import dfhost.services.NativeServices;
import dfhost.services.Refl;
import dfhost.services.SensorService;
import dfhost.terrain.LevelObjects;
import dfhost.terrain.MeshFiles;
import dfhost.terrain.StaticWorld;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

final class DiscService {
    private final NativeServices s;
    private Map<String, Body> bodies;
    private final Map<Integer, String> models = new HashMap<Integer, String>();
    private final Set<Integer> missing = new HashSet<Integer>();
    private final Map<String, Body> structures = new HashMap<String, Body>();
    private final Map<Integer, Body> fallbacks = new HashMap<Integer, Body>();
    private final Map<Integer, Boolean> structureType = new HashMap<Integer, Boolean>();
    private final Map<Long, Body> postures = new LinkedHashMap<Long, Body>(256, 0.75f, true){
        private static final long serialVersionUID = 1L;

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Body> entry) {
            return this.size() > 20000;
        }
    };
    private final Map<String, Body> schemes = new HashMap<String, Body>();
    private static final int EODRIN = 101072;
    private static final int PLAYER_RACES = 59904;
    private static final float PVP_REACH_TRIM = Boolean.getBoolean("dfhost.melee.shortPvpReach") ? 0.25f : 0.0f;
    private static final String EODRIN_HIT_SCHEME = "eodrin.projectile.sfspherecollectioncollisionscheme.sfc";
    private Body eodrinHitBody;
    int postureSwaps = 0;
    int postureCleared = 0;
    private LevelObjects levelObjects;
    private boolean levelObjectsTried;
    int structureHits = 0;
    int fallbackHits = 0;
    int structureShapes = 0;
    int structureBoxes = 0;
    static final String ACTOR_COLLISION = DiscService.actorCollisionPath();
    static final float DISC_FRONT = 2.0943952f;
    static final float LINE_FRONT = 1.3707963f;
    static final float LINE_BACK = 1.7707964f;
    static final int LOCATED = 786624;
    static final int BIPED = 262144;
    static final String[] STRUCTURE_GROUPS = new String[]{"r_Structures", "r_Clanstones", "r_Dynamic Clan Bindstones", "r_Quest Target Props", "r_Teleporters", "r_Funhulks", "r_Artillery", "r_Clan Structures", "r_Control Points", "r_Player Houses", "r_Vehicles", "r_Destroyable Monster Structures"};
    private final Map<String, Movement> movements = new HashMap<String, Movement>();
    private static final Pattern DYN_SCHEME = Pattern.compile("<DynamicScheme>\\s*<Type\\s+Value=\"([^\"]*)\"\\s*/>\\s*<FileName\\s+Value=\"([^\"]+)\"", 2);
    private static final Pattern SWIM_SURFACE = Pattern.compile("<WaterTransition>.*?<Surface\\s+Value=\"([-0-9.eE+]+)\"", 34);
    int dynamicBodies;
    int dynamicMissing;

    boolean playerBody(SensorService.Obj obj) {
        return obj.owner != null && DiscService.playerSpace(obj.owner) && this.s.data.treeDescends(obj.type, 59904);
    }

    static String actorCollisionPath() {
        File file;
        File file2;
        String string = System.getProperty("dfhost.disc.actorCollision");
        if (string != null && string.trim().length() > 0) {
            return string.trim();
        }
        ArrayList<File> arrayList = new ArrayList<File>();
        String string2 = System.getProperty("dfhost." + "home");
        if (string2 != null && string2.trim().length() > 0) {
            arrayList.add(new File(string2.trim(), "data/actor_collision.bin"));
        }
        if ((file2 = new File(NativeServices.DATA_ROOT).getAbsoluteFile().getParentFile()) != null && file2.getParentFile() != null) {
            arrayList.add(new File(file2.getParentFile(), "actor_collision.bin"));
        }
        if ((file = DiscService.workspace()) != null) {
            arrayList.add(new File(file, "64bit/Client/data/actor_collision.bin"));
        }
        for (File file3 : arrayList) {
            if (!file3.isFile()) continue;
            return file3.getPath();
        }
        return new File(file != null ? file : new File("."), "64bit/Client/rebuild64/out/assets/actor_collision.bin").getPath();
    }

    static File workspace() {
        ArrayList<File> arrayList = new ArrayList<File>();
        arrayList.add(new File(System.getProperty("user.dir", ".")));
        try {
            arrayList.add(new File(DiscService.class.getProtectionDomain().getCodeSource().getLocation().toURI()));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        for (File file : arrayList) {
            for (File file2 = file.getAbsoluteFile(); file2 != null; file2 = file2.getParentFile()) {
                if (!new File(file2, "dfi_layout.tsv").isFile()) continue;
                return file2;
            }
        }
        return null;
    }

    DiscService(NativeServices nativeServices) {
        this.s = nativeServices;
    }

    static boolean finite(float f) {
        return !Float.isNaN(f) && !Float.isInfinite(f);
    }

    static String key(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.replace('\\', '/').toLowerCase(Locale.ROOT);
        if (string2.contains("..") || string2.contains(":")) {
            return "";
        }
        return string2.substring(string2.lastIndexOf(47) + 1);
    }

    
    private static byte[] read(File file, int n) throws IOException {
        long l = file.length();
        if (l <= 0L || l > (long)n) {
            throw new IOException("invalid size " + file);
        }
        byte[] byArray = new byte[(int)l];
        try (FileInputStream fileInputStream = new FileInputStream(file);){
            int n2;
            for (int i = 0; i < byArray.length; i += n2) {
                n2 = fileInputStream.read(byArray, i, byArray.length - i);
                if (n2 >= 0) continue;
                throw new IOException("short read");
            }
        }
        return byArray;
    }

    synchronized int loaded() {
        this.load();
        return this.bodies.size();
    }

    private void load() {
        if (this.bodies != null) {
            return;
        }
        HashMap<String, Body> hashMap = new HashMap<String, Body>();
        try {
            ByteBuffer byteBuffer = ByteBuffer.wrap(DiscService.read(new File(ACTOR_COLLISION), 0x1000000)).order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.getInt() != 1279477316 || byteBuffer.getInt() != 1) {
                throw new IOException("DFCL header");
            }
            int n = byteBuffer.getInt();
            if (n < 0 || n > 8192) {
                throw new IOException("DFCL count");
            }
            for (int i = 0; i < n; ++i) {
                int n2 = byteBuffer.getInt();
                if (n2 < 1 || n2 > 4096 || n2 > byteBuffer.remaining()) {
                    throw new IOException("DFCL name");
                }
                byte[] byArray = new byte[n2];
                byteBuffer.get(byArray);
                String string = DiscService.key(new String(byArray, "UTF-8"));
                byteBuffer.getFloat();
                byteBuffer.getFloat();
                byteBuffer.getFloat();
                float f = byteBuffer.getFloat();
                int n3 = byteBuffer.getInt();
                int n4 = byteBuffer.getInt();
                if (!DiscService.finite(f) || f < 0.0f || n4 < 0 || n4 > 4096 || n3 != 0 && n3 != 2 && n3 != 11) {
                    throw new IOException("DFCL shape");
                }
                float[] fArray = new float[n4 * 4];
                for (int j = 0; j < fArray.length; ++j) {
                    fArray[j] = byteBuffer.getFloat();
                    if (DiscService.finite(fArray[j]) && (j % 4 != 3 || !(fArray[j] < 0.0f))) continue;
                    throw new IOException("DFCL sphere");
                }
                Body body = new Body(fArray, f);
                body.physics = this.physics(string);
                body.name = string;
                hashMap.put(string, body);
            }
            if (byteBuffer.hasRemaining()) {
                throw new IOException("DFCL trailing bytes");
            }
            NativeServices.log("disc collision: loaded " + hashMap.size() + " authored body schemes from " + ACTOR_COLLISION);
        }
        catch (Exception exception) {
            hashMap.clear();
            NativeServices.log("disc collision unavailable (no fabricated body hits): " + ACTOR_COLLISION + ": " + exception);
        }
        this.bodies = hashMap;
    }

    private int physics(String string) throws IOException {
        File file;
        File file2 = new File(this.s.data.root, "xml/animations/" + string);
        if (!file2.isFile() && (file = this.s.data.find("xml/animations/" + string)) != null) {
            file2 = file;
        }
        return DiscService.physicsOf(new String(DiscService.read(file2, 0x800000), "UTF-8"), 1);
    }

    static int physicsOf(String string, int n) {
        Matcher matcher = Pattern.compile("<PhysicsObjectType\\s+Value=\"([^\"]+)\"").matcher(string);
        if (!matcher.find()) {
            return n;
        }
        String string2 = matcher.group(1).toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "");
        String[] stringArray = new String[]{"static", "liquid", "waterfall", "river", "tombstone", "ladder", "character", "mount", "smallboat", "tank", "largeboat", "elevator", "spawnable", "wildlife", "repulsive", "mediumboat", "targetablenoncollider", "seamonster", "bipedmonster", "quadpedmonster", "flyingmonster"};
        for (int i = 0; i < stringArray.length; ++i) {
            if (!string2.equals(stringArray[i])) continue;
            return 1 << i;
        }
        return n;
    }

    private String treeModel(SensorService.Obj obj) {
        String string = this.models.get(obj.type);
        if (string == null) {
            DataFiles.TreeEntry treeEntry = this.s.data.treeEntry(SensorService.typeName(obj.type));
            string = treeEntry == null || treeEntry.mesh == null || "NULL".equalsIgnoreCase(treeEntry.mesh) ? "" : treeEntry.mesh;
            this.models.put(obj.type, string);
        }
        return string;
    }

    synchronized Body body(SensorService.Obj obj) {
        this.load();
        Body body = this.bodies.get(DiscService.key(obj.model));
        if (body != null) {
            return body;
        }
        String string = this.treeModel(obj);
        body = this.bodies.get(DiscService.key(string));
        if (body != null) {
            return body;
        }
        body = this.structure(obj.model, obj.type);
        if (body == null) {
            body = this.structure(string, obj.type);
        }
        if (body != null) {
            return body;
        }
        if (!LosService.isBody(obj.type) || this.isStructureType(obj.type)) {
            return null;
        }
        body = this.fallbacks.get(obj.type);
        if (body == null) {
            float[] fArray = LosService.bodyDims(obj.type);
            body = DiscService.capsule(fArray[0], fArray[1]);
            int n = 262144;
            String string2 = obj.model != null && obj.model.length() > 0 ? obj.model : string;
            try {
                File file;
                File file2 = file = string2.length() > 0 ? this.s.data.resource(string2) : null;
                if (file != null) {
                    n = DiscService.physicsOf(new String(DiscService.read(file, 0x800000), "UTF-8"), 262144);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (n == 1) {
                n = 262144;
            }
            body.physics = n;
            body.kind = "fallback";
            body.name = string2;
            this.fallbacks.put(obj.type, body);
            if (this.missing.add(obj.type)) {
                NativeServices.log(String.format(Locale.ROOT, "disc collision: fallback capsule for body type %d (%s) model %s tree %s: radius %.2f m, height %.2f m (fallback types so far: %d)", obj.type, SensorService.typeName(obj.type), obj.model, string, Float.valueOf(fArray[0]), Float.valueOf(fArray[1]), this.fallbacks.size()));
            }
        }
        return body;
    }

    static Body capsule(float f, float f2) {
        f = Math.max(0.2f, f);
        f2 = Math.max(2.0f * f, f2);
        int n = Math.max(2, (int)Math.ceil((f2 - 2.0f * f) / f) + 1);
        float[] fArray = new float[n * 4];
        for (int i = 0; i < n; ++i) {
            fArray[4 * i] = 0.0f;
            fArray[4 * i + 1] = f + (f2 - 2.0f * f) * (float)i / (float)(n - 1);
            fArray[4 * i + 2] = 0.0f;
            fArray[4 * i + 3] = f;
        }
        return new Body(fArray, f2 * 0.5f + f);
    }

    synchronized boolean isStructureType(int n) {
        Boolean bl = this.structureType.get(n);
        if (bl == null) {
            boolean bl2 = false;
            for (String string : STRUCTURE_GROUPS) {
                DataFiles.TreeEntry treeEntry = this.s.data.treeEntry(string);
                if (treeEntry == null || treeEntry.type != n && !SensorService.isDescendant(n, treeEntry.type)) continue;
                bl2 = true;
                break;
            }
            bl = bl2;
            this.structureType.put(n, bl);
        }
        return bl;
    }

    private Body structure(String string, int n) {
        if (string == null || string.length() == 0) {
            return null;
        }
        String string2 = DataFiles.norm(string).toLowerCase(Locale.ROOT);
        if (string2.startsWith("xml/")) {
            string2 = string2.substring(4);
        }
        if (string2.startsWith("animations/") || string2.contains("..") || string2.contains(":") || !string2.endsWith(".xml")) {
            return null;
        }
        if (this.structures.containsKey(string2)) {
            return this.structures.get(string2);
        }
        Body body = null;
        if (SensorService.typeName(n) == null || this.isStructureType(n)) {
            try {
                LevelObjects.XmlObject xmlObject;
                File file = this.s.data.resource(string2);
                LevelObjects.XmlObject xmlObject2 = xmlObject = file == null ? null : LevelObjects.parseDefinition(file, string2);
                if (!(xmlObject == null || xmlObject.schemeType != null && xmlObject.schemeType.equalsIgnoreCase("SFDUMMYCOLLISIONSCHEME"))) {
                    String string3 = new String(DiscService.read(file, 0x800000), "ISO-8859-1");
                    MeshFiles.Soup soup = this.levelObjects() == null ? null : this.levelObjects.localCollision(xmlObject);
                    float[] fArray = xmlObject.bb;
                    if (soup != null && soup.idx.length >= 3) {
                        float[] fArray2 = new float[soup.idx.length * 3];
                        float[] fArray3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f};
                        for (int i = 0; i < soup.idx.length; ++i) {
                            for (int j = 0; j < 3; ++j) {
                                float f;
                                fArray2[3 * i + j] = f = soup.v[3 * soup.idx[i] + j];
                                fArray3[j] = Math.min(fArray3[j], f);
                                fArray3[3 + j] = Math.max(fArray3[3 + j], f);
                            }
                        }
                        body = new Body(new float[0], 0.0f);
                        body.tris = fArray2;
                        body.box = fArray3;
                        body.kind = "structure";
                        ++this.structureShapes;
                    } else if (fArray != null) {
                        body = new Body(new float[0], 0.0f);
                        body.box = (float[])fArray.clone();
                        body.kind = "structure-box";
                        ++this.structureBoxes;
                    }
                    if (body != null) {
                        body.physics = DiscService.physicsOf(string3, 1);
                        body.name = string2;
                        NativeServices.log("disc collision: structure shape " + string2 + " (type " + n + "): " + body.kind + (body.tris != null ? " " + body.tris.length / 9 + " triangles" : "") + String.format(Locale.ROOT, " box [%.1f %.1f %.1f .. %.1f %.1f %.1f]", Float.valueOf(body.box[0]), Float.valueOf(body.box[1]), Float.valueOf(body.box[2]), Float.valueOf(body.box[3]), Float.valueOf(body.box[4]), Float.valueOf(body.box[5])));
                    }
                }
            }
            catch (Exception exception) {
                NativeServices.log("disc collision: structure " + string2 + " unreadable: " + exception);
                body = null;
            }
        }
        this.structures.put(string2, body);
        return body;
    }

    private LevelObjects levelObjects() {
        if (this.levelObjects != null || this.levelObjectsTried) {
            return this.levelObjects;
        }
        this.levelObjectsTried = true;
        try {
            this.levelObjects = new LevelObjects(this.s.data.root, false);
            this.levelObjects.collCacheLimit = 8000000L;
        }
        catch (Exception exception) {
            NativeServices.log("disc collision: no collision schemes for structures (" + exception + "), bounding boxes only");
        }
        return this.levelObjects;
    }

    static float[] rotate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = 2.0f * (f2 * f7 - f3 * f6);
        float f9 = 2.0f * (f3 * f5 - f * f7);
        float f10 = 2.0f * (f * f6 - f2 * f5);
        return new float[]{f5 + f4 * f8 + f2 * f10 - f3 * f9, f6 + f4 * f9 + f3 * f8 - f * f10, f7 + f4 * f10 + f * f9 - f2 * f8};
    }

    static float bodyRay(Body body, SensorService.Obj obj, SFVector3 sFVector3, float[] fArray, float f) {
        float[] fArray2 = DiscService.rotate(-obj.qx, -obj.qy, -obj.qz, obj.qw, sFVector3.x - obj.x, sFVector3.y - obj.y, sFVector3.z - obj.z);
        float[] fArray3 = DiscService.rotate(-obj.qx, -obj.qy, -obj.qz, obj.qw, fArray[0], fArray[1], fArray[2]);
        float f2 = Float.NaN;
        if (body.box != null) {
            return DiscService.meshRay(body, fArray2, fArray3, f);
        }
        for (int i = 0; i < body.spheres.length; i += 4) {
            float f3;
            float f4 = fArray2[0] - body.spheres[i];
            float f5 = fArray2[1] - body.spheres[i + 1];
            float f6 = fArray2[2] - body.spheres[i + 2];
            float f7 = f4 * fArray3[0] + f5 * fArray3[1] + f6 * fArray3[2];
            float f8 = body.spheres[i + 3];
            float f9 = f4 * f4 + f5 * f5 + f6 * f6 - f8 * f8;
            float f10 = f7 * f7 - f9;
            if (f10 < 0.0f) continue;
            float f11 = f3 = f9 <= 0.0f ? 0.0f : -f7 - (float)Math.sqrt(f10);
            if (!(f3 >= 0.0f) || !(f3 <= f) || !Float.isNaN(f2) && !(f3 < f2)) continue;
            f2 = f3;
        }
        return f2;
    }

    static float meshRay(Body body, float[] fArray, float[] fArray2, float f) {
        float f2;
        float f3;
        float f4;
        float f5 = 0.0f;
        float f6 = f;
        float[] fArray3 = body.box;
        for (int i = 0; i < 3; ++i) {
            float f7 = fArray3[i] - 0.05f;
            float f8 = fArray3[3 + i] + 0.05f;
            if (Math.abs(fArray2[i]) < 1.0E-9f) {
                if (!(fArray[i] < f7) && !(fArray[i] > f8)) continue;
                return Float.NaN;
            }
            f4 = (f7 - fArray[i]) / fArray2[i];
            f3 = (f8 - fArray[i]) / fArray2[i];
            if (f4 > f3) {
                f2 = f4;
                f4 = f3;
                f3 = f2;
            }
            if (!((f5 = Math.max(f5, f4)) > (f6 = Math.min(f6, f3)))) continue;
            return Float.NaN;
        }
        if (body.tris == null) {
            return f5;
        }
        float f9 = Float.NaN;
        float[] fArray4 = body.tris;
        for (int i = 0; i < fArray4.length; i += 9) {
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            f4 = fArray4[i + 3] - fArray4[i];
            float f20 = fArray4[i + 8] - fArray4[i + 2];
            float f21 = fArray4[i + 7] - fArray4[i + 1];
            float f22 = fArray2[1] * f20 - fArray2[2] * f21;
            f3 = fArray4[i + 4] - fArray4[i + 1];
            float f23 = fArray4[i + 6] - fArray4[i];
            float f24 = fArray2[2] * f23 - fArray2[0] * f20;
            f2 = fArray4[i + 5] - fArray4[i + 2];
            float f25 = fArray2[0] * f21 - fArray2[1] * f23;
            float f26 = f4 * f22 + f3 * f24 + f2 * f25;
            if (Math.abs(f26) < 1.0E-8f || (f19 = ((f18 = fArray[0] - fArray4[i]) * f22 + (f17 = fArray[1] - fArray4[i + 1]) * f24 + (f16 = fArray[2] - fArray4[i + 2]) * f25) * (f15 = 1.0f / f26)) < 0.0f || f19 > 1.0f || (f14 = (fArray2[0] * (f13 = f17 * f2 - f16 * f3) + fArray2[1] * (f12 = f16 * f4 - f18 * f2) + fArray2[2] * (f11 = f18 * f3 - f17 * f4)) * f15) < 0.0f || f19 + f14 > 1.0f || (f10 = (f23 * f13 + f21 * f12 + f20 * f11) * f15) < 0.0f || f10 > f || !Float.isNaN(f9) && !(f10 < f9)) continue;
            f9 = f10;
        }
        return f9;
    }

    static float[] fan(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2 = (float)Math.sqrt(sFVector32.x * sFVector32.x + sFVector32.y * sFVector32.y + sFVector32.z * sFVector32.z);
        float f3 = (float)Math.sqrt(sFVector3.x * sFVector3.x + sFVector3.y * sFVector3.y + sFVector3.z * sFVector3.z);
        if (!(f2 > 1.0E-8f) || !(f3 > 1.0E-8f)) {
            return null;
        }
        float f4 = (float)Math.sin(f * 0.5f) / f2;
        return DiscService.rotate(sFVector32.x * f4, sFVector32.y * f4, sFVector32.z * f4, (float)Math.cos(f * 0.5f), sFVector3.x / f3, sFVector3.y / f3, sFVector3.z / f3);
    }

    static int location(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        float[] fArray = DiscService.rotate(-f, -f2, -f3, f4, f8 - f5, f9 - f6, f10 - f7);
        float f13 = (float)Math.sqrt(fArray[0] * fArray[0] + fArray[2] * fArray[2]);
        if (!(f13 > 1.0E-4f)) {
            return -1;
        }
        float f14 = (float)Math.acos(Math.max(-1.0f, Math.min(1.0f, -fArray[2] / f13)));
        return f14 <= f11 ? 0 : (f14 >= f12 ? 1 : -1);
    }

    static int missileLocation(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float[] fArray = DiscService.rotate(-f, -f2, -f3, f4, f5, f6, f7);
        float f8 = (float)Math.sqrt(fArray[0] * fArray[0] + fArray[2] * fArray[2]);
        if (!(f8 > 1.0E-4f)) {
            return -1;
        }
        float f9 = (float)Math.acos(Math.max(-1.0f, Math.min(1.0f, -fArray[2] / f8)));
        return f9 >= 1.3707963f ? 0 : (f9 <= 1.7707964f ? 1 : -1);
    }

    boolean located(SensorService.Obj obj) {
        Body body = this.body(obj);
        return body != null && body.box == null && (body.physics & 0xC00C0) != 0;
    }

    int lineLocation(SensorService.Obj obj, float f, float f2, float f3) {
        if (!this.located(obj)) {
            return -1;
        }
        return DiscService.location(obj.qx, obj.qy, obj.qz, obj.qw, obj.x, obj.y, obj.z, f, f2, f3, 1.3707963f, 1.7707964f);
    }

    String report() {
        return "disc collision: bodies " + (this.bodies == null ? "not loaded" : Integer.valueOf(this.bodies.size())) + ", fallback body types " + this.fallbacks.size() + " " + this.fallbacks.keySet() + ", structure shapes " + this.structureShapes + " (+" + this.structureBoxes + " boxes), hits on structures " + this.structureHits + ", on fallback bodies " + this.fallbackHits + ", collision scheme swaps " + this.postureSwaps + " (default / unknown " + this.postureCleared + ", swapped now " + this.postures.size() + ")";
    }

    static long objKey(SFGUID sFGUID) {
        return (long)sFGUID.getObjectSpaceGUID() << 32 ^ (long)sFGUID.getObjectGUID() & 0xFFFFFFFFL;
    }

    synchronized Body missileBody(SensorService.Obj obj) {
        Body body;
        Body body2 = body = this.postures.isEmpty() || obj.engine == null ? null : this.postures.get(DiscService.objKey(obj.engine));
        if (body != null) {
            return body;
        }
        Body body3 = this.body(obj);
        if (obj.type != 101072 || body3 == null || !"eodrin.xml".equals(body3.name)) {
            return body3;
        }
        if (this.eodrinHitBody == null) {
            Body body4 = this.scheme(EODRIN_HIT_SCHEME);
            if (body4 == null) {
                return body3;
            }
            this.eodrinHitBody = new Body(body4.spheres, Math.max(body3.radius, body4.radius));
            this.eodrinHitBody.physics = body3.physics;
            this.eodrinHitBody.name = body4.name;
        }
        return this.eodrinHitBody;
    }

    synchronized Movement movement(SensorService.Obj obj) {
        this.load();
        String string = obj.model != null && this.bodies.containsKey(DiscService.key(obj.model)) ? obj.model : this.treeModel(obj);
        String string2 = DiscService.key(string);
        Movement movement = this.movements.get(string2);
        if (movement != null) {
            return movement;
        }
        movement = new Movement();
        movement.model = string2;
        if (string2.length() > 0) {
            try {
                Object object;
                Object object2 = new File(this.s.data.root, "xml/animations/" + string2);
                if (!((File)object2).isFile() && (object = this.s.data.find("xml/animations/" + string2)) != null) {
                    object2 = object;
                }
                if (((File)object2).isFile()) {
                    float f;
                    Object object3;
                    object = new String(DiscService.read((File)object2, 0x800000), "UTF-8");
                    Matcher matcher = DYN_SCHEME.matcher((CharSequence)object);
                    Body body = this.bodies.get(string2);
                    if (matcher.find() && body != null && body.box == null) {
                        object3 = this.scheme(matcher.group(2));
                        if (object3 != null) {
                            Body body2 = new Body(((Body)object3).spheres, ((Body)object3).radius);
                            body2.physics = body.physics;
                            body2.kind = "dynamic";
                            body2.name = string2;
                            movement.dynamic = body2;
                            ++this.dynamicBodies;
                        } else {
                            ++this.dynamicMissing;
                        }
                    }
                    if (((Matcher)(object3 = SWIM_SURFACE.matcher((CharSequence)object))).find() && DiscService.finite(f = Float.parseFloat(((Matcher)object3).group(1))) && f > 0.0f && f < 20.0f) {
                        movement.swimDepth = f;
                    }
                }
            }
            catch (Exception exception) {
                NativeServices.log("disc collision: movement facts of " + string2 + " unreadable: " + exception);
            }
        }
        this.movements.put(string2, movement);
        return movement;
    }

    synchronized Body moveBody(SensorService.Obj obj) {
        Body body;
        Body body2 = body = this.postures.isEmpty() || obj.engine == null ? null : this.postures.get(DiscService.objKey(obj.engine));
        if (body != null) {
            return body;
        }
        Body body3 = this.body(obj);
        if (body3 == null || body3.box != null || !"scheme".equals(body3.kind)) {
            return body3;
        }
        Movement movement = this.movement(obj);
        return movement.dynamic != null ? movement.dynamic : body3;
    }

    synchronized void posture(SFGUID sFGUID, String string, SensorService.Obj obj) {
        Body body;
        if (sFGUID == null) {
            return;
        }
        long l = DiscService.objKey(sFGUID);
        Body body2 = string == null ? null : this.scheme(string);
        Body body3 = body = obj == null ? null : this.body(obj);
        if (body2 == null || body != null && body.box == null && Arrays.equals(body.spheres, body2.spheres)) {
            this.postures.remove(l);
            ++this.postureCleared;
            return;
        }
        int n = body != null && body.box == null ? body.physics : 64;
        String string2 = body2.name + "|" + n;
        Body body4 = this.schemes.get(string2);
        if (body4 == null) {
            body4 = new Body(body2.spheres, body2.radius);
            body4.physics = n;
            body4.kind = "posture";
            body4.name = body2.name;
            this.schemes.put(string2, body4);
        }
        this.postures.put(l, body4);
        ++this.postureSwaps;
    }

    private Body scheme(String string) {
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (string2.length() == 0 || string2.contains("/") || string2.contains("\\") || string2.contains(":") || string2.startsWith(".")) {
            return null;
        }
        if (this.schemes.containsKey(string2)) {
            return this.schemes.get(string2);
        }
        Body body = null;
        try {
            File fallback;
            File comparable2 = new File(this.s.data.root, "collision/partial/" + string2);
            if (!comparable2.isFile() && (fallback = this.s.data.find("collision/partial/" + string2)) != null) {
                comparable2 = fallback;
            }
            if (comparable2.isFile()) {
                ByteBuffer comparable = ByteBuffer.wrap(DiscService.read(comparable2, 0x100000)).order(ByteOrder.LITTLE_ENDIAN);
                int n = ((ByteBuffer)comparable).get() & 0xFF;
                int n2 = ((ByteBuffer)comparable).get() & 0xFF;
                int n3 = ((ByteBuffer)comparable).get() & 0xFF;
                int n4 = -1;
                if (n == 197 && n3 == 0 && n2 == 2 && ((Buffer)((Object)comparable)).remaining() == 16) {
                    n4 = 1;
                } else if (n == 197 && n3 == 0 && n2 == 11 && ((Buffer)((Object)comparable)).remaining() >= 4 && ((n4 = ((ByteBuffer)comparable).getInt()) < 1 || n4 > 4096 || ((Buffer)((Object)comparable)).remaining() != 16 * n4)) {
                    n4 = -1;
                }
                if (n4 > 0) {
                    int n5;
                    float[] fArray = new float[n4 * 4];
                    float f = 0.0f;
                    for (n5 = 0; n5 < fArray.length; ++n5) {
                        fArray[n5] = ((ByteBuffer)comparable).getFloat();
                        if (DiscService.finite(fArray[n5]) && (n5 % 4 != 3 || !(fArray[n5] < 0.0f))) continue;
                        throw new IOException("scheme sphere");
                    }
                    for (n5 = 0; n5 < fArray.length; n5 += 4) {
                        f = Math.max(f, (float)Math.sqrt(fArray[n5] * fArray[n5] + fArray[n5 + 1] * fArray[n5 + 1] + fArray[n5 + 2] * fArray[n5 + 2]) + fArray[n5 + 3]);
                    }
                    body = new Body(fArray, f);
                    body.kind = "posture";
                    body.name = string2;
                    body.physics = 64;
                    float f2 = -3.4028235E38f;
                    for (int i = 0; i < fArray.length; i += 4) {
                        f2 = Math.max(f2, fArray[i + 1] + fArray[i + 3]);
                    }
                    NativeServices.log(String.format(Locale.ROOT, "disc collision: scheme %s: %d sphere(s), top %.2f m", string2, n4, Float.valueOf(f2)));
                }
            }
        }
        catch (Exception exception) {
            NativeServices.log("disc collision: scheme " + string2 + " unreadable: " + exception);
            body = null;
        }
        this.schemes.put(string2, body);
        return body;
    }

    private static boolean playerSpace(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.getObjectSpaceGUID() >= 50000 && sFGUID.getObjectSpaceGUID() < 1100000;
    }

    List<Hit> cast(Object object) {
        Object object2;
        float f;
        IdentityHashMap<SensorService.Obj, SFVector3> identityHashMap;
        ArrayList<Hit> arrayList = new ArrayList<Hit>();
        Object object4 = Refl.getOr(object, "lpx", null);
        Object object5 = Refl.getOr(object, "lpy", null);
        Object object6 = Refl.getOr(object, "dvV", null);
        float f2 = Refl.getFloat(object, "dpc");
        float f3 = Refl.getFloat(object, "liF");
        int n = Refl.getInt(object, "lpz");
        int n2 = Refl.getInt(object, "glW");
        if (!(object4 instanceof SFVector3 && object5 instanceof SFVector3 && object6 instanceof SFVector3 && DiscService.finite(f2) && !(f2 <= 0.0f) && !(f2 > 65536.0f) && DiscService.finite(f3) && n >= 2 && n <= 4096)) {
            return arrayList;
        }
        SFVector3 sFVector3 = (SFVector3)object4;
        SFVector3 sFVector32 = (SFVector3)object5;
        SFVector3 sFVector33 = (SFVector3)object6;
        if (!(DiscService.finite(sFVector3.x) && DiscService.finite(sFVector3.y) && DiscService.finite(sFVector3.z) && DiscService.finite(sFVector32.x) && DiscService.finite(sFVector32.y) && DiscService.finite(sFVector32.z) && DiscService.finite(sFVector33.x) && DiscService.finite(sFVector33.y) && DiscService.finite(sFVector33.z))) {
            return arrayList;
        }
        SFGUID[] sFGUIDArray = (SFGUID[])Refl.getOr(object, "eiK", null);
        SFGUID sFGUID = (SFGUID)Refl.getOr(object, "ada", null);
        boolean bl = PVP_REACH_TRIM > 0.0f && DiscService.playerSpace(sFGUID);
        List<SensorService.Obj> list = this.s.sensors.objectsWithin(sFVector3.x, sFVector3.y, sFVector3.z, f2 + 64.0f);
        CastMotion.MeleeView meleeView = CastMotion.takeMelee(object, System.nanoTime());
        IdentityHashMap<SensorService.Obj, SFVector3> identityHashMap2 = identityHashMap = meleeView == null ? null : new IdentityHashMap<SensorService.Obj, SFVector3>();
        if (identityHashMap != null) {
            for (SensorService.Obj object32 : list) {
                float i = object32.x - sFVector3.x;
                float fArray = object32.y - sFVector3.y;
                f = object32.z - sFVector3.z;
                float object7 = f2 + 3.5f + 4.0f;
                if (i * i + fArray * fArray + f * f > object7 * object7 || (object2 = CastMotion.meleePose(this.s.sensors, this, object32, meleeView)) == null) continue;
                identityHashMap.put(object32, new SFVector3(sFVector3.x + object32.x - ((SFVector3)object2).x, sFVector3.y + object32.y - ((SFVector3)object2).y, sFVector3.z + object32.z - ((SFVector3)object2).z));
            }
        }
        float f7 = Math.max(0.0f, Math.min((float)Math.PI, f3 * 0.5f));
        HashSet<Long> hashSet = new HashSet<Long>();
        for (int i = 0; i < n; ++i) {
            float f4;
            SensorService.Obj f8;
            float[] fArray = DiscService.fan(sFVector32, sFVector33, ((float)i / (float)(n - 1) - 0.5f) * 2.0f * f7);
            if (fArray == null) {
                return arrayList;
            }
            f = f2;
            if (Ground.STATIC && (n2 & 1) == 0) {
                boolean[] blocked = new boolean[]{false};
                object2 = Ground.staticRay(sFVector3.x, sFVector3.y, sFVector3.z, fArray[0], fArray[1], fArray[2], f2, blocked);
                if (blocked[0]) continue;
                if (object2 != null) {
                    f = Math.min(f, ((StaticWorld.Hit)object2).t);
                }
            }
            if ((n2 & 1) == 0 && !Float.isNaN(f4 = Ground.terrainRay(sFVector3.x, sFVector3.y, sFVector3.z, fArray[0], fArray[1], fArray[2], -1.0E-6f, f, false, null))) {
                f = f4;
            }
            f8 = null;
            object2 = null;
            for (SensorService.Obj obj : list) {
                SFVector3 sFVector34;
                float f5;
                Body body;
                if (LosService.ignored(sFGUIDArray, obj) || sFGUID != null && obj.owner != null && sFGUID.getObjectSpaceGUID() == obj.owner.getObjectSpaceGUID() && sFGUID.getNodeID() == obj.owner.getNodeID() || (body = this.body(obj)) == null || (body.physics & n2) != 0 || Float.isNaN(f5 = DiscService.bodyRay(body, obj, (sFVector34 = identityHashMap == null || body.box != null ? null : (SFVector3)identityHashMap.get(obj)) != null ? sFVector34 : sFVector3, fArray, f)) || !(f5 < f) && (f5 != f || f8 != null)) continue;
                f = f5;
                f8 = obj;
                object2 = body;
            }
            if (f8 != null && bl && f > Math.max(0.0f, f2 - PVP_REACH_TRIM) && DiscService.playerSpace(f8.owner == null ? f8.engine : f8.owner) && this.s.data.treeDescends(f8.type, 59904) || f8 == null || !hashSet.add(f8.engine.getGUID())) continue;
            Hit hit = new Hit();
            hit.engine = f8.engine;
            hit.owner = f8.owner == null ? f8.engine : f8.owner;
            hit.position = f8.pos();
            hit.type = f8.type;
            hit.distance = f;
            hit.kind = ((Body)object2).kind;
            if (((Body)object2).box == null && (((Body)object2).physics & 0xC00C0) != 0) {
                hit.location = DiscService.location(f8.qx, f8.qy, f8.qz, f8.qw, f8.x, f8.y, f8.z, sFVector3.x, sFVector3.y, sFVector3.z, 2.0943952f, 2.0943952f);
            }
            if (((Body)object2).box != null) {
                ++this.structureHits;
            } else if ("fallback".equals(((Body)object2).kind)) {
                ++this.fallbackHits;
            }
            arrayList.add(hit);
        }
        return arrayList;
    }

    static final class Movement {
        Body dynamic;
        float swimDepth = Float.NaN;
        String model;

        Movement() {
        }
    }

    static final class Hit {
        SFGUID engine;
        SFGUID owner;
        SFVector3 position;
        int type;
        int location = -1;
        float distance;
        String kind;

        Hit() {
        }
    }

    static final class Body {
        final float[] spheres;
        final float radius;
        int physics;
        String kind = "scheme";
        float[] tris;
        float[] box;
        String name;

        Body(float[] fArray, float f) {
            this.spheres = fArray;
            this.radius = f;
        }
    }
}
