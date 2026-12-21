package dfhost;

import java.util.ArrayList;
import java.util.List;

import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;










public final class CityRightsRelay {
    private CityRightsRelay() { }

    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.cityRights", "true"));
    private static final List<Object> requests = new ArrayList<Object>();
    private static java.lang.reflect.Method handle, forward, report;
    private static boolean broken = false;
    private static int taken = 0;

    private static void resolve() throws Exception {
        if (handle != null) return;
        Class<?> r = Class.forName("DfCityRights");
        handle = r.getMethod("handle", Object.class);
        forward = r.getMethod("forward", Object.class);
        report = r.getMethod("report");
    }


    public static boolean offer(Object o, int runMode) {
        if (!ENABLED || broken || (runMode != 9 && runMode != 10) || !(o instanceof SFMessageBase)) return false;
        if (!o.getClass().getName().equals("cmt")) return false;
        SFGUID from = ((SFMessageBase) o).cC();
        if (from == null || from.getNodeID() < 1024) return false;
        try {
            java.lang.reflect.Field f = o.getClass().getDeclaredField("dNk");
            f.setAccessible(true);
            Object text = f.get(o);
            if (!(text instanceof String)) return false;
            String t = ((String) text).trim().toLowerCase();
            if (!(t.equals("!citybuild") || t.startsWith("!citybuild "))) return false;
            synchronized (requests) { requests.add(o); taken++; }
            return true;
        } catch (Throwable e) {
            broken = true;
            HostBridge.hostLog("cityrights: chat disabled after " + e);
            return false;
        }
    }


    public static void drain(int mode) {
        if (!ENABLED || broken) return;
        Object[] req;
        synchronized (requests) {
            if (requests.isEmpty()) return;
            req = requests.toArray();
            requests.clear();
        }
        for (Object o : req) {
            try {
                resolve();
                String own = RelayOwnership.denied(o, mode, "cityrights");
                HostBridge.hostLog(own != null ? own : String.valueOf((mode == 10 ? forward : handle).invoke(null, o)));
            } catch (Throwable e) {
                Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
                HostBridge.hostLog("cityrights: request failed: " + c);
            }
        }
    }

    public static String report() {
        try {
            if (handle == null) return "cityrights: chat=" + taken;
            return "cityrights: chat=" + taken + " | " + report.invoke(null);
        } catch (Throwable e) {
            return "cityrights: " + e;
        }
    }
}
