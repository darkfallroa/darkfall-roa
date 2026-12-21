// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.proxy;

import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.Roa64SpawnMarkers;
import dfhost.world.SpawnGenerator;
import dfhost.world.WorldEditStore;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public final class Roa64WorldEditMarkers {
    public static final int PORTAL_PROXY = 1990;
    public static final int PORTAL_CATEGORY = 20201;
    private final File file;
    private final File resources;
    private final DocumentBuilder xml;
    private final Map<String, Roa64SpawnMarkers.Monster> monsters = new HashMap<String, Roa64SpawnMarkers.Monster>();
    private Properties source;
    private Map<String, Marker> snapshot = Collections.emptyMap();

    public Roa64WorldEditMarkers(File file, File file2) throws Exception {
        this.file = file;
        this.resources = new File(file2, "xml-files/server/resource");
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        documentBuilderFactory.setXIncludeAware(false);
        documentBuilderFactory.setExpandEntityReferences(false);
        this.xml = documentBuilderFactory.newDocumentBuilder();
    }

    public boolean refresh() throws Exception {
        String string;
        Object object;
        String[] stringArray;
        if (!this.file.isFile()) {
            if (this.source != null) {
                throw new IOException("World edit file unavailable; retaining markers");
            }
            return false;
        }
        WorldEditStore worldEditStore = new WorldEditStore(this.file);
        worldEditStore.load();
        if (worldEditStore.data.equals(this.source)) {
            return false;
        }
        TreeMap<String, Marker> treeMap = new TreeMap<String, Marker>();
        HashSet<Long> hashSet = new HashSet<Long>();
        for (String string2 : worldEditStore.ids("spawn")) {
            stringArray = new SpawnGenerator(worldEditStore.data.getProperty("spawn." + string2));
            object = this.monsters.get(stringArray.resource);
            if (object == null) {
                object = Roa64SpawnMarkers.monster(this.xml, this.resources, stringArray.resource);
                if (this.monsters.size() >= 1024) {
                    this.monsters.clear();
                }
                this.monsters.put(stringArray.resource, (Roa64SpawnMarkers.Monster)object);
            }
            string = "spawn." + string2;
            long l = Roa64WorldEditMarkers.markerGuid(string);
            String string3 = ((Roa64SpawnMarkers.Monster)object).name + (stringArray.enabled ? "" : " [Paused]");
            int n = Roa64SpawnMarkers.category(((Roa64SpawnMarkers.Monster)object).health, ((Roa64SpawnMarkers.Monster)object).boss, stringArray.position[1]);
            byte[][] byArrayArray = new byte[2][];
            for (int i = 0; i < 2; ++i) {
                byArrayArray[i] = Roa64SpawnMarkers.encode(l, stringArray.position[0], stringArray.position[1], stringArray.position[2], Math.max(1.0f, stringArray.radius), stringArray.count, string3, new String[]{((Roa64SpawnMarkers.Monster)object).name}, new int[]{100}, n, i);
            }
            Roa64WorldEditMarkers.add(treeMap, hashSet, new Marker(string, l, 1982, byArrayArray[0], byArrayArray[1]));
        }
        for (String string2 : worldEditStore.ids("portal")) {
            stringArray = worldEditStore.data.getProperty("portal." + string2).split("\\|", -1);
            if (stringArray.length != 2 && stringArray.length != 3) {
                throw new IOException("Invalid saved portal " + string2);
            }
            object = WorldEditStore.coordinates(stringArray[0]);
            WorldEditStore.coordinates(stringArray[1]);
            string = WorldEditStore.label(stringArray.length == 3 ? stringArray[2] : string2);
            String string4 = "portal." + string2;
            long l = Roa64WorldEditMarkers.markerGuid(string4);
            Roa64WorldEditMarkers.add(treeMap, hashSet, new Marker(string4, l, 1990, Roa64WorldEditMarkers.portal(l, (float[])object, string, 0), Roa64WorldEditMarkers.portal(l, (float[])object, string, 1)));
        }
        if (treeMap.size() > 512) {
            throw new IOException("World edit marker limit exceeded");
        }
        this.snapshot = Collections.unmodifiableMap(treeMap);
        this.source = worldEditStore.data;
        return true;
    }

    private static void add(Map<String, Marker> map2, Set<Long> set, Marker marker) throws IOException {
        if (!set.add(marker.guid)) {
            throw new IOException("World edit marker identity collision");
        }
        map2.put(marker.key, marker);
    }

    public Map<String, Marker> snapshot() {
        return this.snapshot;
    }

    static long markerGuid(String string) throws Exception {
        byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string.getBytes(StandardCharsets.UTF_8));
        long l = 0L;
        for (int i = 0; i < 6; ++i) {
            l = l << 8 | (long)byArray[i] & 0xFFL;
        }
        return Guid.make(101, 0x8000000 | (int)(l >>> 20 & 0x7FFFFFFL), (int)l);
    }

    static byte[] portal(long l, float[] fArray, String string, int n) throws Exception {
        ProxyCodec.Sink sink = new ProxyCodec.Sink(192);
        ProxyCodec.writeString(sink, "");
        sink.u8(0);
        ProxyCodec.writeString(sink, string);
        sink.u16(240);
        sink.u64(l);
        sink.i32(n);
        sink.i32(0);
        sink.u16(278);
        for (float f : fArray) {
            sink.i32(Float.floatToRawIntBits(f));
        }
        sink.i32(20201);
        return sink.toByteArray();
    }

    public static final class Marker {
        public final String key;
        public final long guid;
        public final int proxy;
        public final byte[] upsert;
        public final byte[] remove;

        Marker(String string, long l, int n, byte[] byArray, byte[] byArray2) {
            this.key = string;
            this.guid = l;
            this.proxy = n;
            this.upsert = byArray;
            this.remove = byArray2;
        }

        boolean same(Marker marker) {
            return marker != null && this.proxy == marker.proxy && Arrays.equals(this.upsert, marker.upsert);
        }
    }

    public static final class Delivery {
        private final Map<String, Marker> sent = new TreeMap<String, Marker>();
        private long epoch = Long.MIN_VALUE;

        public List<Change> pending(Map<String, Marker> map2, long l, int n) {
            if (n < 1 || n > 32) {
                throw new IllegalArgumentException("Marker batch must be 1-32");
            }
            if (this.epoch != l) {
                this.sent.clear();
                this.epoch = l;
            }
            ArrayList<Change> arrayList = new ArrayList<Change>();
            for (Marker marker : this.sent.values()) {
                if (map2.containsKey(marker.key)) continue;
                arrayList.add(new Change(marker, true));
                if (arrayList.size() != n) continue;
                return arrayList;
            }
            for (Marker marker : map2.values()) {
                if (marker.same(this.sent.get(marker.key))) continue;
                arrayList.add(new Change(marker, false));
                if (arrayList.size() != n) continue;
                return arrayList;
            }
            return arrayList;
        }

        public void acknowledge(List<Change> list) {
            for (Change change : list) {
                if (change.remove) {
                    this.sent.remove(change.marker.key);
                    continue;
                }
                this.sent.put(change.marker.key, change.marker);
            }
        }
    }

    public static final class Change {
        public final Marker marker;
        public final boolean remove;

        Change(Marker marker, boolean bl) {
            this.marker = marker;
            this.remove = bl;
        }

        public byte[] payload() {
            return this.remove ? this.marker.remove : this.marker.upsert;
        }
    }
}

