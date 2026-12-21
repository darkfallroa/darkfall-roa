package dfhost;

import java.util.ArrayList;
import java.util.List;

import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;











public final class GmSpawnRelay {
    private GmSpawnRelay() { }

    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.gmSpawnRelay", "true"));
    private static final List<Object> pending = new ArrayList<Object>();
    private static int taken = 0, spawned = 0, failed = 0, refusedClient = 0;
    private static java.lang.reflect.Method worldTick;
    private static long worldErrorAfter;


    public static boolean offer(Object o, int runMode, int ownNode) {
        if (!ENABLED || runMode != 11 || o == null || !"cvq".equals(o.getClass().getName())) return false;
        SFGUID from = ((SFMessageBase) o).cC();
        if (from != null && from.getNodeID() == ownNode) return false;

        if (from == null || from.getNodeID() == 0 || from.getNodeID() >= 1024) {
            synchronized (pending) { refusedClient++; }
            if (refusedClient <= 20 || refusedClient % 100 == 0) HostBridge.hostLog("gm-spawn: REFUSED cvq from " + from + " to " + ((SFMessageBase) o).alC() + " (not a GameLogic node; #" + refusedClient + ")");
            return true;
        }
        synchronized (pending) { pending.add(o); taken++; }
        HostBridge.hostLog("gm-spawn: cvq from " + from + " to " + ((SFMessageBase) o).alC() + " queued for the game thread");
        return true;
    }


    public static void drain() {
        if (!ENABLED) return;
        if ("roa64".equals(System.getProperty("dfhost.clientProfile")) && System.currentTimeMillis() >= worldErrorAfter) {
            try {
                if (worldTick == null) worldTick = Class.forName("DfWorldSpawns").getMethod("tick");
                worldTick.invoke(null);
            } catch (Exception error) { worldErrorAfter=System.currentTimeMillis()+30000;HostBridge.hostLog("world-edit: AI update failed: "+error); }
        }
        Object[] batch;
        synchronized (pending) {
            if (pending.isEmpty()) return;
            batch = pending.toArray();
            pending.clear();
        }
        for (Object o : batch) {
            try {
                Object result = Class.forName("DfGmSpawn").getMethod("spawn", Object.class).invoke(null, o);
                String s = String.valueOf(result);
                if (s.startsWith("rejected") || s.startsWith("not a")) failed++; else spawned++;
                HostBridge.hostLog("gm-spawn: " + s);
            } catch (Throwable e) {
                failed++;
                Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
                HostBridge.hostLog("gm-spawn: FAILED for " + o + ": " + c);
            }
        }
    }

    public static String report() {
        return "gm-spawn: requests=" + taken + " spawnpoints=" + spawned + " rejected/failed=" + failed + " refused (client node)=" + refusedClient;
    }
}
