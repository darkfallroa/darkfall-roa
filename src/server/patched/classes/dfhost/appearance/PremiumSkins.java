// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.appearance;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public final class PremiumSkins {
    private static PremiumSkins singleton;
    private final Path root;
    private final Path catalog;
    private final Path selections;
    private volatile Map<Integer, Entry> entries = Collections.emptyMap();
    private volatile Map<Integer, Set<Integer>> active = Collections.emptyMap();
    private long catalogStamp = -1L;
    private long selectionStamp = -1L;
    private long version;

    public static synchronized PremiumSkins instance() {
        if (singleton == null) {
            String string = System.getProperty("dfhost.worldEdit.file");
            singleton = new PremiumSkins(string == null ? Paths.get("state", new String[0]) : Paths.get(string, new String[0]).toAbsolutePath().getParent());
        }
        return singleton;
    }

    public PremiumSkins(Path path) {
        this.root = path;
        this.catalog = path.resolve("quests/premium-skins.tsv");
        this.selections = path.resolve("premium-skins.properties");
    }

    public long version() {
        return this.version;
    }

    public Collection<Entry> entries() {
        return this.entries.values();
    }

    public Set<Integer> active(int n) {
        Set<Integer> set = this.active.get(n);
        return set == null ? Collections.emptySet() : set;
    }

    public synchronized boolean refresh() throws IOException {
        long l;
        long l2 = Files.exists(this.catalog, new LinkOption[0]) ? Files.getLastModifiedTime(this.catalog, new LinkOption[0]).toMillis() : 0L;
        long l3 = l = Files.exists(this.selections, new LinkOption[0]) ? Files.getLastModifiedTime(this.selections, new LinkOption[0]).toMillis() : 0L;
        if (l2 == this.catalogStamp && l == this.selectionStamp) {
            return false;
        }
        LinkedHashMap<Integer, Entry> linkedHashMap = new LinkedHashMap<Integer, Entry>();
        if (l2 != 0L) {
            for (String object2 : Files.readAllLines(this.catalog, StandardCharsets.UTF_8)) {
                if (object2.trim().isEmpty()) continue;
                String[] stringArray = object2.split("\t", -1);
                if (stringArray.length != 7 && stringArray.length != 8) {
                    throw new IOException("Invalid premium skin catalog row");
                }
                Entry entry = new Entry(stringArray);
                if (linkedHashMap.put(entry.id, entry) == null) continue;
                throw new IOException("Duplicate skin ID");
            }
        }
        Properties properties = new Properties();
        if (l != 0L) {
            try (InputStream inputStream = Files.newInputStream(this.selections, new OpenOption[0]);){
                properties.load(inputStream);
            }
        }
        HashMap hashMap = new HashMap();
        for (String string : properties.stringPropertyNames()) {
            int n = Integer.parseInt(string);
            if (n < 50000 || n >= 0x100000) {
                throw new IOException("Invalid skin character ID");
            }
            LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
            for (String string2 : properties.getProperty(string).split(",")) {
                int n2;
                if (string2.isEmpty() || !linkedHashMap.containsKey(n2 = Integer.parseInt(string2))) continue;
                linkedHashSet.add(n2);
            }
            hashMap.put(n, Collections.unmodifiableSet(linkedHashSet));
        }
        this.entries = Collections.unmodifiableMap(linkedHashMap);
        this.active = Collections.unmodifiableMap(hashMap);
        this.catalogStamp = l2;
        this.selectionStamp = l;
        ++this.version;
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void select(int n, int n2, boolean bl) throws IOException {
        Object object;
        Object object2;
        this.refresh();
        if (n < 50000 || n >= 0x100000) {
            throw new IllegalArgumentException("Invalid character");
        }
        Entry entry = this.entries.get(n2);
        if (entry == null) {
            throw new IllegalArgumentException("Skin is unavailable in this client build");
        }
        HashMap<Integer, Set<Integer>> hashMap = new HashMap<Integer, Set<Integer>>(this.active);
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>(this.active(n));
        if (bl) {
            object2 = linkedHashSet.iterator();
            while (object2.hasNext()) {
                object = this.entries.get(object2.next());
                if (object == null || Collections.disjoint(((Entry)object).types, entry.types)) continue;
                object2.remove();
            }
            linkedHashSet.add(n2);
        } else {
            linkedHashSet.remove(n2);
        }
        hashMap.put(n, Collections.unmodifiableSet(linkedHashSet));
        object2 = new Properties();
        for (Map.Entry object3 : hashMap.entrySet()) {
            StringBuilder stringBuilder = new StringBuilder();
            Iterator iterator = ((Set)object3.getValue()).iterator();
            while (iterator.hasNext()) {
                int n3 = (Integer)iterator.next();
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(',');
                }
                stringBuilder.append(n3);
            }
            ((Properties)object2).setProperty(String.valueOf(object3.getKey()), stringBuilder.toString());
        }
        Files.createDirectories(this.root, new FileAttribute[0]);
        object = Files.createTempFile(this.root, "skins-", ".tmp", new FileAttribute[0]);
        try {
            try (OutputStream outputStream = Files.newOutputStream((Path)object, new OpenOption[0]);){
                ((Properties)object2).store(outputStream, "Darkfall Roa item skin selections");
            }
            Files.move((Path)object, this.selections, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        }
        finally {
            Files.deleteIfExists((Path)object);
        }
        this.active = Collections.unmodifiableMap(hashMap);
        this.selectionStamp = Files.getLastModifiedTime(this.selections, new LinkOption[0]).toMillis();
        ++this.version;
    }

    public String model(int n, int n2) {
        for (int n3 : this.active(n)) {
            Entry entry = this.entries.get(n3);
            if (entry == null || !entry.types.contains(n2)) continue;
            return entry.model;
        }
        return "";
    }

    public static final class Entry {
        public final int id;
        public final String name;
        public final String resource;
        public final String tier;
        public final String model;
        public final String icon;
        public final String layer;
        public final Set<Integer> types;

        Entry(String[] stringArray) {
            this.id = Integer.parseInt(stringArray[0]);
            this.name = stringArray[1];
            this.resource = stringArray[2];
            this.tier = stringArray[3];
            this.model = stringArray[4];
            this.icon = stringArray[5];
            String string = stringArray.length > 7 ? stringArray[7] : (this.layer = this.resource.toLowerCase(Locale.ROOT).contains("shield") ? "LAYER_SHIELD" : "LAYER_WEAPON");
            if (this.id <= 0 || !this.model.matches("waw/[a-zA-Z0-9_ /().-]+\\.xml") && !this.model.matches("paperdoll:[1-9][0-9]{4,6}") && !this.model.matches("mount:[a-z0-9_]{1,70}") || this.model.contains("..")) {
                throw new IllegalArgumentException("Invalid skin model");
            }
            if (!this.layer.matches("LAYER_(WEAPON|SHIELD|HELMET|SHOULDERS|ELBOW|GLOVES|GIRDLE|GREAVES|SHOES|TORSO|ARMS|PANTSARMOR|ROBE|CAPE|FIGURINE)")) {
                throw new IllegalArgumentException("Invalid cosmetic layer");
            }
            if (this.layer.equals("LAYER_FIGURINE") != this.model.startsWith("mount:")) {
                throw new IllegalArgumentException("Mount skin layer/model mismatch");
            }
            if (!this.layer.matches("LAYER_(WEAPON|SHIELD|FIGURINE)") && !this.model.startsWith("paperdoll:")) {
                throw new IllegalArgumentException("Armor skins require a fitted paperdoll");
            }
            HashSet<Integer> hashSet = new HashSet<Integer>();
            for (String string2 : stringArray[6].split(",")) {
                hashSet.add(Integer.parseInt(string2));
            }
            this.types = Collections.unmodifiableSet(hashSet);
        }
    }
}

