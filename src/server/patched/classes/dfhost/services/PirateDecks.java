// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.services.DeployProbe;
import dfhost.services.NativeServices;
import dfhost.services.NavMesh;
import dfhost.terrain.MeshFiles;
import dfhost.terrain.NmFile;
import dfhost.terrain.TerrainHeight;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import spenefett.util.SFGUID;

public final class PirateDecks {
    public static final int TYPE = 32515;
    public static final int MAGIC = 1346982449;
    public static final int SAILING = 1;
    public static final int FIGHT = 2;
    public static final int LOOTED = 3;
    public static final int GONE = 4;
    public static final int BOARDED = 256;
    static final long STALE_NS = 30000000000L;
    static final Map<Integer, Deck> decks = new HashMap<Integer, Deck>();
    static final Map<String, Model> models = new HashMap<String, Model>();
    static long framesIn;
    static long carried;
    static long pinned;
    static long refusedEdge;
    static long meshBuilds;
    static long nextCarryLog;
    static int logged;
    static final float HEADROOM = 2.0f;
    static final float[] REFUSE;

    private PirateDecks() {
    }

    public static float[] toWorld(float f, float f2, float f3, float f4, float f5) {
        float f6 = (float)Math.sin(f3);
        float f7 = (float)Math.cos(f3);
        return new float[]{f + f7 * f4 + f6 * f5, f2 - f6 * f4 + f7 * f5};
    }

    public static float[] toLocal(float f, float f2, float f3, float f4, float f5) {
        float f6 = (float)Math.sin(f3);
        float f7 = (float)Math.cos(f3);
        float f8 = f4 - f;
        float f9 = f5 - f2;
        return new float[]{f7 * f8 - f6 * f9, f6 * f8 + f7 * f9};
    }

    public static byte[] encode(int n, int n2, int n3, int n4, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(60).order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putInt(1346982449).putInt(n).putInt(n2).putInt(n3).putInt(n4);
        byteBuffer.putFloat(f).putFloat(f2).putFloat(f3).putFloat(f4).putFloat(f5).putFloat(f6).putFloat(f7);
        byteBuffer.putFloat(f8).putFloat(f9).putFloat(f10);
        return byteBuffer.array();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void onFrame(byte[] byArray) {
        if (byArray == null || byArray.length < 60) {
            return;
        }
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        if (byteBuffer.getInt() != 1346982449) {
            return;
        }
        int n = byteBuffer.getInt();
        int n2 = byteBuffer.getInt();
        int n3 = byteBuffer.getInt();
        int n4 = byteBuffer.getInt();
        n2 &= 0xFF;
        float f = byteBuffer.getFloat();
        float f2 = byteBuffer.getFloat();
        float f3 = byteBuffer.getFloat();
        float f4 = byteBuffer.getFloat();
        float f5 = byteBuffer.getFloat();
        float f6 = byteBuffer.getFloat();
        float f7 = byteBuffer.getFloat();
        float f8 = byteBuffer.getFloat();
        float f9 = byteBuffer.getFloat();
        float f10 = byteBuffer.getFloat();
        Map<Integer, Deck> map2 = decks;
        synchronized (map2) {
            ++framesIn;
            Deck deck = decks.get(n);
            if (n2 == 4) {
                if (deck != null) {
                    deck.state = 4;
                    deck.recvNs = System.nanoTime();
                }
                return;
            }
            if (deck == null) {
                deck = new Deck(n);
                decks.put(n, deck);
                PirateDecks.log("deck " + n + " registered: res " + n3 + " at " + PirateDecks.f(f) + "," + PirateDecks.f(f2) + "," + PirateDecks.f(f3) + " yaw " + PirateDecks.f((float)Math.toDegrees(f4)));
            }
            if (deck.state != n2 && deck.frames > 0) {
                PirateDecks.log("deck " + n + " state " + deck.state + " -> " + n2);
            }
            deck.state = n2;
            deck.res = n3;
            deck.captainType = n4;
            deck.x = f;
            deck.y = f2;
            deck.z = f3;
            deck.yaw = f4;
            deck.vx = f5;
            deck.vz = f6;
            deck.yawRate = f7;
            deck.helmX = f8;
            deck.helmY = f9;
            deck.helmZ = f10;
            deck.recvNs = System.nanoTime();
            ++deck.frames;
        }
    }

    static Model model(Deck deck) {
        if (deck.model != null) {
            return deck.model;
        }
        String string = deck.resName;
        if (string == null) {
            try {
                string = PirateDecks.hsjName(deck.res);
            }
            catch (Throwable throwable) {
                string = null;
            }
            deck.resName = string;
        }
        deck.model = PirateDecks.modelOf(string);
        return deck.model;
    }

    static String hsjName(int n) throws Exception {
        Object object = Class.forName("hsj").getMethod("bvJ", new Class[0]).invoke(null, new Object[0]);
        return (String)object.getClass().getMethod("getName", Integer.TYPE).invoke(object, n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Model modelOf(String string) {
        Map<String, Model> map2 = models;
        synchronized (map2) {
            float f;
            String string2 = string == null ? "default" : string.toLowerCase(Locale.ROOT);
            Model model = models.get(string2);
            if (model != null) {
                return model;
            }
            DeployProbe.Hull hull = DeployProbe.hullOf(string);
            model = new Model();
            model.res = string;
            model.model = hull.model;
            model.x0 = hull.x0;
            model.x1 = hull.x1;
            model.z0 = hull.z0;
            model.z1 = hull.z1;
            model.nx = Math.max(1, (int)Math.ceil((model.x1 - model.x0) / model.cell));
            model.nz = Math.max(1, (int)Math.ceil((model.z1 - model.z0) / model.cell));
            model.h = new float[model.nx * model.nz];
            Arrays.fill(model.h, Float.NaN);
            model.surf = new float[model.nx * model.nz][];
            try {
                MeshFiles.Soup soup = PirateDecks.hullSoup(hull.model);
                if (soup != null) {
                    PirateDecks.raster(model, soup);
                }
            }
            catch (Throwable throwable) {
                PirateDecks.log("deck of " + string + ": collision unreadable (" + throwable + "), flat deck used");
            }
            int n = 0;
            float[] fArray = model.h;
            int n2 = fArray.length;
            for (int i = 0; i < n2; ++i) {
                f = fArray[i];
                if (Float.isNaN(f)) continue;
                ++n;
            }
            if (n < model.h.length / 10) {
                for (int i = 0; i < model.nx; ++i) {
                    for (n2 = 0; n2 < model.nz; ++n2) {
                        float f2;
                        float f3 = model.x0 + ((float)i + 0.5f) * model.cell;
                        f = model.z0 + ((float)n2 + 0.5f) * model.cell;
                        if (!(f3 > model.x0 + 1.0f) || !(f3 < model.x1 - 1.0f) || !(f > model.z0 + 2.0f) || !(f < model.z1 - 2.0f)) continue;
                        model.h[i * model.nz + n2] = f2 = Math.max(1.5f, hull.draft * 0.6f);
                        model.surf[i * model.nz + n2] = new float[]{f2};
                    }
                }
            }
            fArray = new float[model.h.length];
            n2 = 0;
            for (float f4 : model.h) {
                if (Float.isNaN(f4)) continue;
                fArray[n2++] = f4;
            }
            Arrays.sort(fArray, 0, n2);
            model.mainDeck = n2 == 0 ? 2.0f : fArray[n2 / 2];
            PirateDecks.levels(model);
            PirateDecks.candidates(model);
            models.put(string2, model);
            PirateDecks.log("deck model " + model);
            return model;
        }
    }

    static String dataRoot() {
        return System.getProperty("dfhost.dataRoot", TerrainHeight.DEFAULT_ROOT);
    }

    static MeshFiles.Soup hullSoup(String string) throws Exception {
        Object object;
        File file = new File(PirateDecks.dataRoot(), "collision/partial");
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return null;
        }
        File file2 = null;
        String string2 = string.toLowerCase(Locale.ROOT) + ".";
        for (File file3 : fileArray) {
            object = file3.getName().toLowerCase(Locale.ROOT);
            if (!((String)object).startsWith(string2) || !((String)object).contains("static") || !((String)object).contains("sfaabbtreecollisionscheme")) continue;
            file2 = file3;
            break;
        }
        if (file2 == null) {
            return null;
        }
        MeshFiles.Collision collision = MeshFiles.readCollision(file2);
        if (collision.own != null) {
            return collision.own;
        }
        File file4 = new File(PirateDecks.dataRoot(), "mesh/" + string + ".sfm");
        if (!file4.isFile()) {
            return null;
        }
        MeshFiles.Soup soup = MeshFiles.readSfm(file4);
        MeshFiles.Soup soup2 = new MeshFiles.Soup();
        soup2.v = soup.v;
        object = new int[3 * collision.items.length];
        int n = 0;
        for (int n2 : collision.items) {
            if (3 * n2 + 2 >= soup.idx.length) continue;
            object[n++] = soup.idx[3 * n2];
            object[n++] = soup.idx[3 * n2 + 1];
            object[n++] = soup.idx[3 * n2 + 2];
        }
        soup2.idx = (int[])(n == ((Object)object).length ? object : (Object)Arrays.copyOf((int[])object, n));
        return soup2;
    }

    static void raster(Model model, MeshFiles.Soup soup) {
        int n;
        float f = Float.MAX_VALUE;
        float f2 = -3.4028235E38f;
        for (int i = 1; i < soup.v.length; i += 3) {
            f = Math.min(f, soup.v[i]);
            f2 = Math.max(f2, soup.v[i]);
        }
        model.hullMinY = f;
        model.hullMaxY = f2;
        float f3 = Float.parseFloat(System.getProperty("dfhost.pirates.deckCap", "16"));
        ArrayList<ArrayList<float[]>> arrayList = new ArrayList<ArrayList<float[]>>(model.nx * model.nz);
        for (n = 0; n < model.nx * model.nz; ++n) {
            arrayList.add(null);
        }
        n = 0;
        while (n + 2 < soup.idx.length) {
            int n2 = 3 * soup.idx[n + 1];
            float f4 = soup.v[n2 + 1];
            int n3 = 3 * soup.idx[n];
            float f5 = soup.v[n3 + 1];
            float f6 = f4 - f5;
            int n4 = 3 * soup.idx[n + 2];
            float f7 = soup.v[n4 + 2];
            float f8 = soup.v[n3 + 2];
            float f9 = f7 - f8;
            float f10 = soup.v[n2 + 2];
            float f11 = f10 - f8;
            float f12 = soup.v[n4 + 1];
            float f13 = f12 - f5;
            float f14 = f6 * f9 - f11 * f13;
            float f15 = soup.v[n4];
            float f16 = soup.v[n3];
            float f17 = f15 - f16;
            float f18 = soup.v[n2];
            float f19 = f18 - f16;
            float f20 = f11 * f17 - f19 * f9;
            float f21 = f19 * f13 - f6 * f17;
            float f22 = (float)Math.sqrt(f14 * f14 + f20 * f20 + f21 * f21);
            if (!(f22 < 1.0E-6f)) {
                boolean bl = f20 / f22 > 0.75f;
                float f23 = Math.min(f16, Math.min(f18, f15));
                float f24 = Math.max(f16, Math.max(f18, f15));
                float f25 = Math.min(f8, Math.min(f10, f7));
                float f26 = Math.max(f8, Math.max(f10, f7));
                int n5 = Math.max(0, (int)Math.floor((f23 - model.x0) / model.cell));
                int n6 = Math.min(model.nx - 1, (int)Math.floor((f24 - model.x0) / model.cell));
                int n7 = Math.max(0, (int)Math.floor((f25 - model.z0) / model.cell));
                int n8 = Math.min(model.nz - 1, (int)Math.floor((f26 - model.z0) / model.cell));
                float f27 = (f10 - f7) * (f16 - f15) + (f15 - f18) * (f8 - f7);
                if (!(Math.abs(f27) < 1.0E-9f)) {
                    for (int i = n5; i <= n6; ++i) {
                        for (int j = n7; j <= n8; ++j) {
                            float f28 = model.x0 + ((float)i + 0.5f) * model.cell;
                            float f29 = model.z0 + ((float)j + 0.5f) * model.cell;
                            float f30 = ((f10 - f7) * (f28 - f15) + (f15 - f18) * (f29 - f7)) / f27;
                            float f31 = ((f7 - f8) * (f28 - f15) + (f16 - f15) * (f29 - f7)) / f27;
                            float f32 = 1.0f - f30 - f31;
                            if (f30 < -0.02f || f31 < -0.02f || f32 < -0.02f) continue;
                            float f33 = f30 * f5 + f31 * f4 + f32 * f12;
                            int n9 = i * model.nz + j;
                            ArrayList<float[]> arrayList2 = (ArrayList<float[]>)arrayList.get(n9);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList<float[]>(4);
                                arrayList.set(n9, arrayList2);
                            }
                            arrayList2.add(new float[]{f33, bl ? 1.0f : 0.0f});
                        }
                    }
                }
            }
            n += 3;
        }
        for (n = 0; n < arrayList.size(); ++n) {
            List list = (List)arrayList.get(n);
            if (list == null) continue;
            ArrayList<Float> arrayList3 = new ArrayList<Float>();
            for (float[] fArray : list) {
                Object object;
                if (fArray[1] == 0.0f || fArray[0] > f3 || fArray[0] < -4.0f) continue;
                boolean bl = true;
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    object = (float[])iterator.next();
                    if (!(object[0] > fArray[0] + 0.3f) || !(object[0] < fArray[0] + 2.0f)) continue;
                    bl = false;
                    break;
                }
                if (!bl) continue;
                boolean bl2 = false;
                object = arrayList3.iterator();
                while (object.hasNext()) {
                    Float f34 = (Float)object.next();
                    if (!(Math.abs(f34.floatValue() - fArray[0]) < 0.3f)) continue;
                    bl2 = true;
                    break;
                }
                if (bl2) continue;
                arrayList3.add(Float.valueOf(fArray[0]));
            }
            if (arrayList3.isEmpty()) continue;
            Object object = new float[arrayList3.size()];
            for (int i = 0; i < ((Object)object).length; ++i) {
                object[i] = ((Float)arrayList3.get(i)).floatValue();
            }
            Arrays.sort((float[])object);
            model.surf[n] = (float[])object;
            model.h[n] = (float)object[((Object)object).length - 1];
        }
    }

    static void levels(Model model) {
        int[] nArray = new int[200];
        int n = 0;
        for (float[] fArray : model.surf) {
            if (fArray == null) continue;
            for (float f : fArray) {
                int n2 = (int)Math.floor((f + 10.0f) * 2.0f);
                if (n2 < 0 || n2 >= nArray.length) continue;
                int n3 = n2;
                nArray[n3] = nArray[n3] + 1;
                ++n;
            }
        }
        Object object = new ArrayList();
        float[] fArray = null;
        for (int i = 0; i < nArray.length; ++i) {
            if ((float)nArray[i] < Math.max(20.0f, (float)n * 0.04f)) continue;
            float f = (float)i / 2.0f - 10.0f;
            float f2 = f + 0.5f;
            if (fArray != null && f - fArray[1] < 0.6f) {
                fArray[1] = f2;
                fArray[2] = fArray[2] + (f + 0.25f) * (float)nArray[i];
                fArray[3] = fArray[3] + (float)nArray[i];
                continue;
            }
            fArray = new float[]{f, f2, (f + 0.25f) * (float)nArray[i], nArray[i]};
            object.add(fArray);
        }
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            float[] fArray2 = (float[])iterator.next();
            fArray2[2] = fArray2[2] / fArray2[3];
        }
        model.levels = (float[][])object.toArray((T[])new float[object.size()][]);
    }

    static void candidates(Model model) {
        for (int i = 0; i < model.nx; ++i) {
            for (int j = 0; j < model.nz; ++j) {
                float[] fArray = model.surf[i * model.nz + j];
                if (fArray == null) continue;
                float f = model.x0 + ((float)i + 0.5f) * model.cell;
                float f2 = model.z0 + ((float)j + 0.5f) * model.cell;
                if (f < model.x0 + 1.5f || f > model.x1 - 1.5f || f2 < model.z0 + 3.0f || f2 > model.z1 - 3.0f) continue;
                for (float f3 : fArray) {
                    int n = model.levelOf(f3);
                    if (n < 0) continue;
                    boolean bl = true;
                    for (int i2 = 0; i2 < 8 && bl; ++i2) {
                        float f4 = model.ground(f + 1.5f * (float)Math.cos((double)i2 * 0.785), f2 + 1.5f * (float)Math.sin((double)i2 * 0.785), f3);
                        bl = !Float.isNaN(f4) && Math.abs(f4 - f3) < 0.6f;
                    }
                    if (!bl) continue;
                    model.cand.add(new float[]{f, f3, f2, n});
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static Deck deck(int n) {
        Map<Integer, Deck> map2 = decks;
        synchronized (map2) {
            return decks.get(n);
        }
    }

    public static int idOf(String string) {
        if (string == null || !string.startsWith("pirate_deck_")) {
            return -1;
        }
        try {
            return Integer.parseInt(string.substring(12));
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public static int state(int n) {
        Deck deck = PirateDecks.deck(n);
        if (deck == null) {
            return 0;
        }
        if (deck.state != 4 && System.nanoTime() - deck.recvNs > 30000000000L) {
            deck.state = 4;
            PirateDecks.log("deck " + n + ": no frame for 30 s, gone");
        }
        return deck.state;
    }

    public static float[] centre(int n) {
        Deck deck = PirateDecks.deck(n);
        if (deck == null) {
            return null;
        }
        float[] fArray = deck.pose();
        Model model = PirateDecks.model(deck);
        float[] fArray2 = PirateDecks.toWorld(fArray[0], fArray[2], fArray[3], (model.x0 + model.x1) / 2.0f, (model.z0 + model.z1) / 2.0f);
        return new float[]{fArray2[0], fArray[1] + model.mainDeck, fArray2[1]};
    }

    public static synchronized float[] spot(int n, int n2) {
        float[] fArray;
        float f;
        float f2;
        float f3;
        Deck deck = PirateDecks.deck(n);
        if (deck == null) {
            return null;
        }
        Model model = PirateDecks.model(deck);
        float[] fArray2 = deck.pose();
        if (n2 < 0) {
            f3 = deck.helmX;
            f2 = deck.helmZ;
            f = model.ground(f3, f2, deck.helmY);
            if (Float.isNaN(f)) {
                f = model.hAt(f3, f2);
            }
            if (Float.isNaN(f)) {
                f = deck.helmY;
            }
        } else {
            float[] fArray3;
            if (deck.spots.isEmpty()) {
                deck.spots.addAll(PirateDecks.spread(model, deck, n));
            }
            if (deck.spots.isEmpty()) {
                float[] fArray4 = new float[3];
                fArray4[0] = (model.x0 + model.x1) / 2.0f;
                fArray4[1] = model.mainDeck;
                fArray3 = fArray4;
                fArray4[2] = (model.z0 + model.z1) / 2.0f;
            } else {
                fArray3 = deck.spots.get(n2 % deck.spots.size());
            }
            fArray = fArray3;
            f3 = fArray[0];
            f = fArray[1];
            f2 = fArray[2];
        }
        fArray = PirateDecks.toWorld(fArray2[0], fArray2[2], fArray2[3], f3, f2);
        return new float[]{fArray[0], fArray2[1] + f + 0.05f, fArray[1]};
    }

    static long mix(long l) {
        l += -7046029254386353131L;
        l = (l ^ l >>> 30) * -4658895280553007687L;
        l = (l ^ l >>> 27) * -7723592293110705685L;
        return l ^ l >>> 31;
    }

    static List<float[]> spread(Model model, Deck deck, int n) {
        ArrayList<float[]> arrayList = new ArrayList<float[]>(model.cand);
        Collections.shuffle(arrayList, new Random(PirateDecks.mix(1048L * (long)(n + 1))));
        ArrayList<float[]> arrayList2 = new ArrayList<float[]>();
        for (float[] fArray : arrayList) {
            if (Math.hypot(fArray[0] - deck.helmX, fArray[2] - deck.helmZ) < 3.0 && Math.abs(fArray[1] - deck.helmY) < 2.5f) continue;
            boolean bl = true;
            for (float[] fArray2 : arrayList2) {
                if (!(Math.abs(fArray2[1] - fArray[1]) < 1.5f) || !(Math.hypot(fArray2[0] - fArray[0], fArray2[2] - fArray[2]) < 2.5)) continue;
                bl = false;
                break;
            }
            if (bl) {
                arrayList2.add(fArray);
            }
            if (arrayList2.size() < 64) continue;
            break;
        }
        return arrayList2;
    }

    public static int[] perLevel(int n, int n2) {
        Deck deck = PirateDecks.deck(n);
        if (deck == null) {
            return new int[0];
        }
        Model model = PirateDecks.model(deck);
        int[] nArray = new int[model.levels.length];
        for (int i = 0; i < n2; ++i) {
            int n3;
            float[] fArray;
            float[] fArray2 = PirateDecks.spot(n, i);
            if (PirateDecks.deckAt(fArray2[0], fArray2[1], fArray2[2], fArray = new float[3]) != deck || (n3 = model.levelOf(fArray[1])) < 0) continue;
            int n4 = n3;
            nArray[n4] = nArray[n4] + 1;
        }
        return nArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static Deck deckAt(float f, float f2, float f3, float[] fArray) {
        Map<Integer, Deck> map2 = decks;
        synchronized (map2) {
            for (Deck deck : decks.values()) {
                float[] fArray2;
                float[] fArray3;
                float[] fArray4;
                if (deck.state == 4 || deck.frames == 0) continue;
                Model model = PirateDecks.model(deck);
                if (Float.isNaN(deck.cx)) {
                    fArray4 = deck.pose();
                } else {
                    float[] fArray5 = new float[4];
                    fArray5[0] = deck.cx;
                    fArray5[1] = deck.cy;
                    fArray5[2] = deck.cz;
                    fArray4 = fArray5;
                    fArray5[3] = deck.cyaw;
                }
                if (f2 < (fArray3 = fArray4)[1] - 8.0f || f2 > fArray3[1] + 30.0f || (fArray2 = PirateDecks.toLocal(fArray3[0], fArray3[2], fArray3[3], f, f3))[0] < model.x0 - 0.5f || fArray2[0] > model.x1 + 0.5f || fArray2[1] < model.z0 - 0.5f || fArray2[1] > model.z1 + 0.5f) continue;
                if (fArray != null) {
                    fArray[0] = fArray2[0];
                    fArray[1] = f2 - fArray3[1];
                    fArray[2] = fArray2[1];
                }
                return deck;
            }
        }
        return null;
    }

    static float[] step(int n, float f, float f2, float f3, float f4, float f5) {
        float[] fArray;
        float[] fArray2 = new float[3];
        Deck deck = PirateDecks.deckAt(f, f2, f3, fArray2);
        if (deck == null) {
            return null;
        }
        if (deck.state == 1 && n != 0 && n == deck.captainType) {
            ++pinned;
            return REFUSE;
        }
        Model model = PirateDecks.model(deck);
        if (Float.isNaN(deck.cx)) {
            fArray = deck.pose();
        } else {
            float[] fArray3 = new float[4];
            fArray3[0] = deck.cx;
            fArray3[1] = deck.cy;
            fArray3[2] = deck.cz;
            fArray = fArray3;
            fArray3[3] = deck.cyaw;
        }
        float[] fArray4 = fArray;
        float[] fArray5 = PirateDecks.toLocal(fArray4[0], fArray4[2], fArray4[3], f4, f5);
        float f6 = model.ground(fArray5[0], fArray5[1], fArray2[1]);
        if (Float.isNaN(f6)) {
            ++refusedEdge;
            return REFUSE;
        }
        return new float[]{f4, fArray4[1] + f6, f5};
    }

    static synchronized NavMesh mesh(String string) {
        Deck deck;
        block11: {
            int n = PirateDecks.idOf(string);
            deck = PirateDecks.deck(n);
            if (deck == null) {
                return null;
            }
            float[] fArray = deck.pose();
            if (deck.mesh != null && Math.abs(fArray[0] - deck.mx) < 0.5f && Math.abs(fArray[2] - deck.mz) < 0.5f && Math.abs(fArray[3] - deck.myaw) < 0.017f) {
                return deck.mesh;
            }
            Model model = PirateDecks.model(deck);
            float f = 2.0f;
            int n2 = Math.max(2, (int)((model.x1 - model.x0 - 2.0f) / f));
            int n3 = Math.max(2, (int)((model.z1 - model.z0 - 4.0f) / f));
            float f2 = model.x0 + 1.0f;
            float f3 = model.z0 + 2.0f;
            int n4 = Math.max(1, model.levels.length);
            int n5 = (n2 + 1) * (n3 + 1);
            float[] fArray2 = new float[3 * n5 * n4];
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            for (int i = 0; i < n4; ++i) {
                int n6;
                int n7;
                int n8;
                float f4 = model.levels.length == 0 ? model.mainDeck : model.levels[i][2];
                for (n8 = 0; n8 <= n2; ++n8) {
                    for (n7 = 0; n7 <= n3; ++n7) {
                        float[] fArray3 = PirateDecks.toWorld(fArray[0], fArray[2], fArray[3], f2 + (float)n8 * f, f3 + (float)n7 * f);
                        n6 = 3 * (i * n5 + n8 * (n3 + 1) + n7);
                        fArray2[n6] = fArray3[0];
                        fArray2[n6 + 1] = fArray[1] + f4;
                        fArray2[n6 + 2] = fArray3[1];
                    }
                }
                for (n8 = 0; n8 < n2; ++n8) {
                    for (n7 = 0; n7 < n3; ++n7) {
                        float f5 = model.ground(f2 + ((float)n8 + 0.5f) * f, f3 + ((float)n7 + 0.5f) * f, f4);
                        if (Float.isNaN(f5) || model.levels.length > 0 && model.levelOf(f5) != i) continue;
                        n6 = i * n5 + n8 * (n3 + 1) + n7;
                        int n9 = i * n5 + (n8 + 1) * (n3 + 1) + n7;
                        int n10 = i * n5 + (n8 + 1) * (n3 + 1) + n7 + 1;
                        int n11 = i * n5 + n8 * (n3 + 1) + n7 + 1;
                        arrayList.add(n6);
                        arrayList.add(n9);
                        arrayList.add(n10);
                        arrayList.add(n6);
                        arrayList.add(n10);
                        arrayList.add(n11);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return deck.mesh;
            }
            int[] nArray = new int[arrayList.size()];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = (Integer)arrayList.get(i);
            }
            try {
                NmFile nmFile = NmFile.build(fArray2, nArray);
                deck.mesh = NavMesh.fromBytes(string, nmFile.bytes());
                deck.mx = fArray[0];
                deck.mz = fArray[2];
                deck.myaw = fArray[3];
                ++meshBuilds;
            }
            catch (Throwable throwable) {
                if (logged++ >= 20) break block11;
                PirateDecks.log("deck " + n + " navmesh build failed: " + throwable);
            }
        }
        return deck.mesh;
    }

    public static void moveSensors(SFGUID sFGUID, float f, float f2, float f3) {
        NativeServices nativeServices = NativeServices.instance();
        if (nativeServices != null && nativeServices.sensors != null) {
            nativeServices.sensors.moveSensorsOf(sFGUID, f, f2, f3);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static List<float[]> carryPlan() {
        ArrayList<float[]> arrayList = new ArrayList<float[]>();
        Map<Integer, Deck> map2 = decks;
        synchronized (map2) {
            Iterator<Deck> iterator = decks.values().iterator();
            while (iterator.hasNext()) {
                Deck deck = iterator.next();
                if (deck.state == 4) {
                    if (System.nanoTime() - deck.recvNs <= 120000000000L) continue;
                    iterator.remove();
                    continue;
                }
                if (deck.frames == 0) continue;
                Model model = PirateDecks.model(deck);
                float[] fArray = deck.pose();
                if (Float.isNaN(deck.cx)) {
                    deck.cx = fArray[0];
                    deck.cy = fArray[1];
                    deck.cz = fArray[2];
                    deck.cyaw = fArray[3];
                }
                float f = model.hAt(deck.helmX, deck.helmZ);
                arrayList.add(new float[]{deck.id, deck.cx, deck.cy, deck.cz, deck.cyaw, fArray[0], fArray[1], fArray[2], fArray[3], model.x0, model.x1, model.z0, model.z1, deck.captainType, deck.state == 1 ? 1.0f : 0.0f, deck.helmX, Float.isNaN(f) ? deck.helmY : f, deck.helmZ});
                deck.cx = fArray[0];
                deck.cy = fArray[1];
                deck.cz = fArray[2];
                deck.cyaw = fArray[3];
            }
        }
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String report() {
        StringBuilder stringBuilder = new StringBuilder("pirate decks: decks=" + decks.size() + " frames=" + framesIn + " carried=" + carried + " pinned=" + pinned + " edgeRefusals=" + refusedEdge + " meshBuilds=" + meshBuilds);
        Map<Integer, Deck> map2 = decks;
        synchronized (map2) {
            for (Deck deck : decks.values()) {
                stringBuilder.append(" | #").append(deck.id).append(" state ").append(deck.state).append(" at ").append(PirateDecks.f(deck.x)).append(",").append(PirateDecks.f(deck.z));
            }
        }
        return stringBuilder.toString();
    }

    static String f(float f) {
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    static void log(String string) {
        NativeServices.log("pirates: " + string);
    }

    public static void main(String[] stringArray) {
        String[] stringArray2;
        String[] stringArray3;
        if (stringArray.length > 0) {
            stringArray3 = stringArray;
        } else {
            String[] stringArray4 = new String[4];
            stringArray4[0] = "r_Warship_01";
            stringArray4[1] = "r_Warship_02";
            stringArray4[2] = "r_Warship_03";
            stringArray3 = stringArray4;
            stringArray4[3] = "r_Warship_04";
        }
        for (String string : stringArray2 = stringArray3) {
            Model model = PirateDecks.modelOf(string);
            System.out.println(model);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = model.nz - 1; i >= 0; i -= 3) {
                stringBuilder.setLength(0);
                for (int j = 0; j < model.nx; ++j) {
                    float f = model.h[j * model.nz + i];
                    stringBuilder.append((char)(Float.isNaN(f) ? 32 : (f < model.mainDeck - 1.5f ? 95 : (f > model.mainDeck + 1.5f ? 94 : 61))));
                }
                System.out.println("  " + stringBuilder);
            }
        }
    }

    static {
        REFUSE = new float[0];
    }

    public static final class Deck {
        final int id;
        int state;
        int res;
        int captainType;
        String resName;
        Model model;
        float x;
        float y;
        float z;
        float yaw;
        float vx;
        float vz;
        float yawRate;
        float helmX;
        float helmY;
        float helmZ;
        long recvNs;
        float cx = Float.NaN;
        float cy;
        float cz;
        float cyaw;
        float mx = Float.NaN;
        float mz;
        float myaw;
        NavMesh mesh;
        int frames;
        final List<float[]> spots = new ArrayList<float[]>();

        Deck(int n) {
            this.id = n;
        }

        float[] pose() {
            float f = Math.max(0.0f, Math.min(1.0f, (float)(System.nanoTime() - this.recvNs) / 1.0E9f));
            if (this.state != 1) {
                f = 0.0f;
            }
            return new float[]{this.x + this.vx * f, this.y, this.z + this.vz * f, this.yaw + this.yawRate * f};
        }
    }

    public static final class Model {
        String res;
        String model;
        float x0;
        float x1;
        float z0;
        float z1;
        float cell = 1.0f;
        int nx;
        int nz;
        float[][] surf;
        float[] h;
        float mainDeck;
        float hullMinY;
        float hullMaxY;
        float[][] levels = new float[0][];
        final List<float[]> cand = new ArrayList<float[]>();

        float hAt(float f, float f2) {
            int n = (int)Math.floor((f - this.x0) / this.cell);
            int n2 = (int)Math.floor((f2 - this.z0) / this.cell);
            if (n < 0 || n2 < 0 || n >= this.nx || n2 >= this.nz) {
                return Float.NaN;
            }
            return this.h[n * this.nz + n2];
        }

        float ground(float f, float f2, float f3) {
            int n = (int)Math.floor((f - this.x0) / this.cell);
            int n2 = (int)Math.floor((f2 - this.z0) / this.cell);
            if (n < 0 || n2 < 0 || n >= this.nx || n2 >= this.nz) {
                return Float.NaN;
            }
            float[] fArray = this.surf[n * this.nz + n2];
            if (fArray == null) {
                return Float.NaN;
            }
            float f4 = Float.NaN;
            float f5 = 1.0E9f;
            for (float f6 : fArray) {
                float f7;
                if (f6 > f3 + 1.3f || f6 < f3 - 1.6f || !((f7 = Math.abs(f6 - f3)) < f5)) continue;
                f5 = f7;
                f4 = f6;
            }
            return f4;
        }

        int levelOf(float f) {
            for (int i = 0; i < this.levels.length; ++i) {
                if (!(f >= this.levels[i][0] - 0.3f) || !(f <= this.levels[i][1] + 0.3f)) continue;
                return i;
            }
            return -1;
        }

        public String toString() {
            int n = 0;
            for (float f : this.h) {
                if (Float.isNaN(f)) continue;
                ++n;
            }
            Object object = new StringBuilder(String.format(Locale.ROOT, "%s (%s) %.0fx%.0f m, top-deck cells %d/%d, main deck %.2f m, hull y %.1f..%.1f, %d deck level(s):", this.res, this.model, Float.valueOf(this.x1 - this.x0), Float.valueOf(this.z1 - this.z0), n, this.h.length, Float.valueOf(this.mainDeck), Float.valueOf(this.hullMinY), Float.valueOf(this.hullMaxY), this.levels.length));
            for (int i = 0; i < this.levels.length; ++i) {
                ((StringBuilder)object).append(String.format(Locale.ROOT, " [%d] y %.1f (%.1f..%.1f) %d cells", i, Float.valueOf(this.levels[i][2]), Float.valueOf(this.levels[i][0]), Float.valueOf(this.levels[i][1]), (int)this.levels[i][3]));
            }
            ((StringBuilder)object).append(", spawn candidates ").append(this.cand.size());
            return ((StringBuilder)object).toString();
        }
    }
}

