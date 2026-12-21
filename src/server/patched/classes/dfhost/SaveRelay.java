// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost;

import dfhost.HostBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class SaveRelay {
    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.saveRelay", "true"));
    private static final int INTERVAL = Integer.getInteger("dfhost.saveAllSeconds", 0);
    private static final int POLL_TICKS = 25;
    private static final double START_TIMEOUT_S = 30.0;
    private static final double RUN_TIMEOUT_S = 300.0;
    private static File requestFile;
    private static File doneFile;
    private static boolean armed;
    private static boolean broken;
    private static Field ktC;
    private static int ticks;
    private static volatile boolean saveRunning;
    private static String token;
    private static boolean triggered;
    private static boolean started;
    private static double savedInterval;
    private static double requestAt;
    private static double startAt;
    private static String lastResult;
    private static int requests;
    private static int ok;
    private static int failed;
    private static int periodic;

    private SaveRelay() {
    }

    private static double now() {
        return (double)System.nanoTime() / 1.0E9;
    }

    private static void arm() throws Exception {
        armed = true;
        File file = new File(HostBridge.LOG_FILE);
        File file2 = file.getAbsoluteFile().getParentFile();
        String string = file.getName().endsWith(".log") ? file.getName().substring(0, file.getName().length() - 4) : file.getName();
        requestFile = new File(file2, string + ".saveall.request");
        doneFile = new File(file2, string + ".saveall.done");
        ktC = Class.forName("kit").getField("ktC");
        if (INTERVAL >= 30) {
            double d = ktC.getDouble(null);
            ktC.setDouble(null, INTERVAL);
            HostBridge.hostLog("saverelay: periodic save-all interval " + d + " s -> " + INTERVAL + " s (dfhost.saveAllSeconds)");
        }
        HostBridge.hostLog("saverelay: armed - request file " + requestFile + " (interval now " + ktC.getDouble(null) + " s)");
    }

    public static void drain(int n) {
        DfDiscordChat.tick(n);
        if (!ENABLED || broken || n != 10) {
            return;
        }
        try {
            if (!armed) {
                SaveRelay.arm();
            }
            if (triggered && !started && ktC.getDouble(null) == 0.0 && SaveRelay.now() - requestAt > 30.0) {
                SaveRelay.restoreInterval();
                SaveRelay.finish("FAILED", "save did not start within 30 s (gld persistence not ready?)");
            }
            if (started && SaveRelay.now() - startAt > 300.0) {
                SaveRelay.finish("FAILED", "save did not finish within 300 s");
            }
            if (++ticks % 25 != 0) {
                return;
            }
            if (token == null && requestFile.isFile()) {
                token = SaveRelay.readToken();
                ++requests;
                requestAt = SaveRelay.now();
                started = false;
                triggered = false;
                HostBridge.hostLog("saverelay: save-all requested (token " + token + ")" + (saveRunning ? " - waiting for the running save to end" : ""));
            }
            if (token != null && !triggered && !saveRunning) {
                savedInterval = ktC.getDouble(null);
                ktC.setDouble(null, 0.0);
                triggered = true;
                requestAt = SaveRelay.now();
            }
        }
        catch (Throwable throwable) {
            broken = true;
            HostBridge.hostLog("saverelay: disabled after " + throwable);
            try {
                SaveRelay.restoreInterval();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static void onLog(String string, String string2) {
        if (!armed || string2 == null || !"SFGLDPersistenceManager".equals(string)) {
            return;
        }
        if (string2.startsWith("checkPeriodicSaveTimer: Starting periodic save")) {
            saveRunning = true;
            if (triggered && !started) {
                SaveRelay.restoreInterval();
                started = true;
                startAt = SaveRelay.now();
                HostBridge.hostLog("saverelay: save-all started (token " + token + ")");
            } else {
                ++periodic;
            }
        } else if (string2.startsWith("handlePersistenceManagerSaveAllRequest(): Periodic save completed")) {
            saveRunning = false;
            if (started) {
                SaveRelay.finish("OK", null);
            }
        } else if (string2.startsWith("handlePersistenceManagerSaveAllRequest(): Periodic save failed")) {
            if (string2.indexOf("Save already in progress") >= 0) {
                saveRunning = true;
                if (triggered && !started) {
                    SaveRelay.restoreInterval();
                    triggered = false;
                }
                return;
            }
            saveRunning = false;
            if (started) {
                SaveRelay.finish("FAILED", string2.substring(string2.indexOf(58, 45) + 1).trim());
            }
        }
    }

    private static void restoreInterval() {
        try {
            if (savedInterval > 0.0 && ktC.getDouble(null) == 0.0) {
                ktC.setDouble(null, savedInterval);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void finish(String string, String string2) {
        String string3 = "token=" + token + " result=" + string + (string2 != null ? " reason=" + string2.replace('\n', ' ') : "") + " at=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + " seconds=" + String.format("%.1f", SaveRelay.now() - requestAt);
        if ("OK".equals(string)) {
            ++ok;
        } else {
            ++failed;
        }
        lastResult = string3;
        HostBridge.hostLog("saverelay: save-all " + string + " " + string3);
        try {
            File file = new File(doneFile.getPath() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ((OutputStream)fileOutputStream).write((string3 + "\n").getBytes("UTF-8"));
            }
            finally {
                ((OutputStream)fileOutputStream).close();
            }
            if (doneFile.exists()) {
                doneFile.delete();
            }
            if (!file.renameTo(doneFile)) {
                HostBridge.hostLog("saverelay: could not write " + doneFile);
            }
            if (!requestFile.delete() && requestFile.exists()) {
                HostBridge.hostLog("saverelay: could not delete " + requestFile);
            }
        }
        catch (Exception exception) {
            HostBridge.hostLog("saverelay: done file: " + exception);
        }
        token = null;
        started = false;
        triggered = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static String readToken() {
        String string;
        FileInputStream fileInputStream = new FileInputStream(requestFile);
        try {
            byte[] byArray = new byte[200];
            int n = ((InputStream)fileInputStream).read(byArray);
            String string2 = n > 0 ? new String(byArray, 0, n, "UTF-8").trim() : "";
            string2 = string2.replaceAll("[^A-Za-z0-9_.:-]", "");
            string = string2.length() > 0 ? string2 : "none";
        }
        catch (Throwable throwable) {
            try {
                ((InputStream)fileInputStream).close();
                throw throwable;
            }
            catch (Exception exception) {
                return "none";
            }
        }
        ((InputStream)fileInputStream).close();
        return string;
    }

    public static String report() {
        return "saverelay: requests=" + requests + " ok=" + ok + " failed=" + failed + " periodicSeen=" + periodic + (lastResult != null ? " last: " + lastResult : "");
    }

    static {
        armed = false;
        broken = false;
        ticks = 0;
        saveRunning = false;
        token = null;
        triggered = false;
        started = false;
        savedInterval = -1.0;
        requestAt = 0.0;
        startAt = 0.0;
        lastResult = null;
        requests = 0;
        ok = 0;
        failed = 0;
        periodic = 0;
    }
}

