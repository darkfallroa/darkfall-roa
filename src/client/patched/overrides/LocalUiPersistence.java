// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.xml.parsers.DocumentBuilderFactory;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public final class LocalUiPersistence {
    private static long nextSave = System.nanoTime() / 1000000L + 5000L;
    private static volatile boolean dirty = true;
    private static boolean saving;
    private static volatile Thread writerThread;
    private static final Map<Path, byte[]> pending;
    private static boolean draining;
    private static final ExecutorService writer;
    private static int errors;
    private static SFGuiManagerDarkfall clockOwner;
    private static final ndk clockListener;

    private static void attachClock() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall == clockOwner || !sFGuiManagerDarkfall.pyb()) {
            return;
        }
        if (clockOwner != null && clockOwner.pyb()) {
            LocalUiPersistence.clockOwner.bcal.rym().aaa(false, (ndm)clockListener);
        }
        clockOwner = sFGuiManagerDarkfall;
        sFGuiManagerDarkfall.bcal.rym().aaa(true, (ndm)clockListener);
        System.out.println("Local UI: attached persistence/equipment retries to GUI clock");
    }

    private static Path root() throws IOException {
        LocalUiPersistence.attachClock();
        String string = System.getProperty("roa.profileId", System.getenv("ROA_LOCAL_PROFILE"));
        if (string == null || !string.matches("[A-Za-z0-9_-]{1,96}")) {
            throw new IOException("Invalid local character profile");
        }
        Path path = Paths.get(System.getProperty("user.home"), "local-roa", string).toAbsolutePath().normalize();
        Files.createDirectories(path, new FileAttribute[0]);
        return path;
    }

    static Path file(String string) throws IOException {
        Path path = LocalUiPersistence.root();
        Path path2 = Paths.get(string.replace('\\', '/'), new String[0]);
        path2 = (path2.isAbsolute() ? path2 : path.resolve(path2)).toAbsolutePath().normalize();
        if (!path2.startsWith(path) || path2.equals(path)) {
            throw new IOException("Configuration path outside local profile");
        }
        return path2;
    }

    public static String configPath() {
        try {
            return LocalUiPersistence.root().toString() + File.separator;
        }
        catch (IOException iOException) {
            throw new IllegalStateException(iOException);
        }
    }

    private static void validate(Path path, byte[] byArray) throws Exception {
        if (byArray.length > 0x1000000) {
            throw new IOException("Configuration exceeds size limit");
        }
        if (!path.toString().endsWith(".xml") && !path.toString().endsWith(".xml.bak")) {
            return;
        }
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        documentBuilderFactory.newDocumentBuilder().parse(new ByteArrayInputStream(byArray));
    }

    public static byte[] read(String string) {
        LocalUiPersistence.flush();
        try {
            Path path = LocalUiPersistence.file(string);
            for (Path path2 : new Path[]{path, path.resolveSibling(String.valueOf(path.getFileName()) + ".bak")}) {
                if (!Files.isRegularFile(path2, new LinkOption[0])) continue;
                try {
                    byte[] byArray = Files.readAllBytes(path2);
                    LocalUiPersistence.validate(path2, byArray);
                    return byArray;
                }
                catch (Exception exception) {
                    LocalUiPersistence.report("Invalid saved configuration " + String.valueOf(path2.getFileName()), exception);
                }
            }
        }
        catch (Exception exception) {
            LocalUiPersistence.report("Configuration read failed", exception);
        }
        return null;
    }

    public static boolean write(String string, boolean bl, byte[] byArray) {
        if (byArray == null) {
            return false;
        }
        if (false) {
            return true;
        }
        try {
            Path path = LocalUiPersistence.file(string);
            if (saving) {
                LocalUiPersistence.enqueue(path, byArray);
                return true;
            }
            LocalUiPersistence.flush();
            return LocalUiPersistence.writeNow(path, byArray);
        }
        catch (Exception exception) {
            LocalUiPersistence.report("Configuration save failed", exception);
            return false;
        }
    }

    private static boolean writeNow(Path path, byte[] byArray) {
        try {
            byte[] byArray2;
            byte[] byArray3 = byArray2 = Files.isRegularFile(path, new LinkOption[0]) ? Files.readAllBytes(path) : null;
            if (byArray2 != null && Arrays.equals(byArray2, byArray)) {
                return true;
            }
            LocalUiPersistence.validate(path, byArray);
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            Path path2 = path.resolveSibling(String.valueOf(path.getFileName()) + ".writing");
            try (FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());){
                fileOutputStream.write(byArray);
                fileOutputStream.getFD().sync();
            }
            if (Files.isRegularFile(path, new LinkOption[0])) {
                try {
                    LocalUiPersistence.validate(path, byArray2);
                    Files.copy(path, path.resolveSibling(String.valueOf(path.getFileName()) + ".bak"), StandardCopyOption.REPLACE_EXISTING);
                }
                catch (Exception exception) {
                    LocalUiPersistence.report("Preserving last valid backup", exception);
                }
            }
            try {
                Files.move(path2, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        }
        catch (Exception exception) {
            LocalUiPersistence.report("Configuration save failed", exception);
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void enqueue(Path path, byte[] byArray) {
        Map<Path, byte[]> map = pending;
        synchronized (map) {
            pending.put(path, (byte[])byArray.clone());
            if (draining) {
                return;
            }
            draining = true;
            writer.execute(LocalUiPersistence::drain);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void drain() {
        block3: while (true) {
            LinkedHashMap<Path, byte[]> linkedHashMap;
            Object object = pending;
            synchronized (object) {
                if (pending.isEmpty()) {
                    draining = false;
                    return;
                }
                linkedHashMap = new LinkedHashMap<Path, byte[]>(pending);
                pending.clear();
            }
            object = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!object.hasNext()) continue block3;
                Map.Entry entry = (Map.Entry)object.next();
                if (LocalUiPersistence.writeNow((Path)entry.getKey(), (byte[])entry.getValue())) continue;
                dirty = true;
            }
            break;
        }
    }

    public static void flush() {
        if (Thread.currentThread() == writerThread) {
            return;
        }
        try {
            writer.submit(() -> {}).get(10L, TimeUnit.SECONDS);
        }
        catch (Exception exception) {
            LocalUiPersistence.report("UI save flush failed", exception);
        }
    }

    static boolean beginSave(long l) {
        if (!dirty || l < nextSave) {
            return false;
        }
        dirty = false;
        nextSave = l + 10000L;
        return true;
    }

    public static void dirty() {
        dirty = true;
    }

    public static boolean exitIfCamp(int n, boolean bl) {
        if (n != lnj.bdvo) {
            return false;
        }
        if (!bl) {
            return true;
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        try {
            if (sFGuiManagerDarkfall != null) {
                sFGuiManagerDarkfall.vkd();
            }
        }
        catch (Throwable throwable) {
            LocalUiPersistence.report("Exit UI save failed", throwable);
        }
        LocalUiPersistence.flush();
        nsf.sum().shutdown();
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void tick() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aois == null || saving) {
            return;
        }
        LocalChatStyle.tick();
        jzh jzh2 = sFGuiManagerDarkfall.aois;
        if (jzh2 instanceof SFGuiDarkfall) {
            SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)jzh2;
            LocalChatStyle.tick(sFGuiDarkfall);
        }
        if (false) {
            return;
        }
        long l = System.nanoTime() / 1000000L;
        if (!LocalUiPersistence.beginSave(l)) {
            return;
        }
        saving = true;
        try {
            sFGuiManagerDarkfall.vkd();
        }
        catch (Throwable throwable) {
            LocalUiPersistence.report("UI autosave failed", throwable);
        }
        finally {
            saving = false;
        }
    }

    private static void report(String string, Throwable throwable) {
        if (errors++ < 8) {
            System.err.println("Local UI: " + string + ": " + String.valueOf(throwable));
        }
    }

    static {
        pending = new LinkedHashMap<Path, byte[]>();
        writer = Executors.newSingleThreadExecutor(runnable -> {
            Thread thread = new Thread(runnable, "Local UI save");
            thread.setDaemon(true);
            writerThread = thread;
            return thread;
        });
        Runtime.getRuntime().addShutdownHook(new Thread(LocalUiPersistence::flush, "Local UI save flush"));
        clockListener = LocalUiPersistence::tick;
    }
}

