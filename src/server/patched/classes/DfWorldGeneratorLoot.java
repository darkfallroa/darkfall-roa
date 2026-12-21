// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.world.WorldEditStore;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ThreadLocalRandom;
import spenefett.util.SFGUID;

final class DfWorldGeneratorLoot {
    private static final Map<String, SFGUID> slots = new HashMap<String, SFGUID>();
    private static final Map<String, String> generators = new HashMap<String, String>();
    private static long registryStamp = -1L;
    private static long configStamp = -1L;
    private static Properties registry = new Properties();
    private static Properties config = new Properties();
    private static final long START = ManagementFactory.getRuntimeMXBean().getStartTime();
    private static boolean dirty;

    DfWorldGeneratorLoot() {
    }

    static void observe(String string, String string2, SFGUID sFGUID) {
        SFGUID sFGUID2 = slots.put(string, sFGUID);
        if (sFGUID.equals((Object)sFGUID2)) {
            return;
        }
        if (sFGUID2 != null) {
            generators.remove(sFGUID2.toString());
        }
        generators.put(sFGUID.toString(), string2);
        dirty = true;
    }

    static void retire(String string) {
        SFGUID sFGUID = slots.remove(string);
        if (sFGUID != null) {
            generators.remove(sFGUID.toString());
            dirty = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void flush() throws IOException {
        if (!dirty) {
            return;
        }
        Path path = DfWorldGeneratorLoot.registryPath();
        Path path2 = Files.createTempFile(path.getParent(), "world-loot-", ".tmp", new FileAttribute[0]);
        try {
            Properties properties = new Properties();
            properties.putAll(generators);
            properties.setProperty("started", Long.toString(START));
            try (OutputStream outputStream = Files.newOutputStream(path2, new OpenOption[0]);){
                properties.store(outputStream, "WorldBuilder generator controllers");
            }
            Files.move(path2, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            dirty = false;
        }
        finally {
            Files.deleteIfExists(path2);
        }
    }

    private static File state() {
        return new File(System.getProperty("dfhost.worldEdit.file"));
    }

    private static Path registryPath() {
        return DfWorldGeneratorLoot.state().toPath().resolveSibling("world_edit_loot_controllers.properties");
    }

    static String table(SFGUID sFGUID) {
        if (sFGUID == null || !"roa64".equals(System.getProperty("dfhost.clientProfile")) || System.getProperty("dfhost.worldEdit.file") == null) {
            return null;
        }
        try {
            Object object2;
            Object object3;
            File file = DfWorldGeneratorLoot.state();
            if (file.lastModified() != configStamp) {
                object3 = new WorldEditStore(file);
                ((WorldEditStore)object3).load();
                config = ((WorldEditStore)object3).data;
                configStamp = file.lastModified();
            }
            if (config.keySet().stream().noneMatch(object -> object.toString().startsWith("loot."))) {
                return null;
            }
            object3 = DfWorldGeneratorLoot.registryPath();
            long l = Files.getLastModifiedTime((Path)object3, new LinkOption[0]).toMillis();
            if (l != registryStamp) {
                object2 = new Properties();
                try (InputStream inputStream = Files.newInputStream((Path)object3, new OpenOption[0]);){
                    ((Properties)object2).load(inputStream);
                }
                registry = object2;
                registryStamp = l;
            }
            if (Long.parseLong(registry.getProperty("started", "0")) < START) {
                return null;
            }
            object2 = registry.getProperty(sFGUID.toString());
            return object2 == null ? null : config.getProperty("loot." + (String)object2);
        }
        catch (Exception exception) {
            return null;
        }
    }

    static void roll(String string, List<ft> list) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        for (String string2 : string.split(";")) {
            int n;
            String[] stringArray = string2.split("~", -1);
            if (stringArray.length != 4 || (n = hsj.bvJ().getType(stringArray[0])) <= 0 || lft.Km(n)) continue;
            try {
                int n2 = Integer.parseInt(stringArray[1]);
                int n3 = Integer.parseInt(stringArray[2]);
                double d = Double.parseDouble(stringArray[3]);
                if (n2 < 1 || n2 > n3 || !(d > 0.0) || !(d <= 100.0) || threadLocalRandom.nextDouble(100.0) >= d) continue;
                int n4 = (int)threadLocalRandom.nextLong(n2, (long)n3 + 1L);
                DfWorldGeneratorLoot.append(list, n, n4, lft.Kr(n));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
    }

    static void append(List<ft> list, int n, int n2, boolean bl) {
        int n3;
        int n4 = n3 = bl ? 1 : n2;
        if (n2 < 1 || n3 > 999 - list.size()) {
            return;
        }
        for (int i = 0; i < n3; ++i) {
            ft ft2 = new ft();
            ft2.ResourceType = n;
            ft2.jW = bl ? n2 : 1;
            ft2.jX = false;
            list.add(ft2);
        }
    }
}

