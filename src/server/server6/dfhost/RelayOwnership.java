package dfhost;

import spenefett.util.SFGUID;







public final class RelayOwnership {
    private RelayOwnership() { }

    private static java.lang.reflect.Method deny, denyChatLine, denyGuids, report;
    private static boolean missing = false;

    private static boolean resolve() {
        if (deny != null) return true;
        if (missing) return false;
        try {
            Class<?> c = Class.forName("DfOwnership");
            deny = c.getMethod("deny", Object.class, String.class);
            denyChatLine = c.getMethod("denyChatLine", Object.class, String.class);
            denyGuids = c.getMethod("denyGuids", SFGUID.class, SFGUID.class, String.class);
            report = c.getMethod("report");
            return true;
        } catch (Throwable e) {
            missing = true;
            HostBridge.hostLog("ownership: DfOwnership not available (" + e + ") - relays run requests unchecked");
            return false;
        }
    }


    public static String denied(Object message, int mode, String what) {
        if (!resolve()) return null;
        try {
            return (String) (mode == 10 ? denyChatLine : deny).invoke(null, message, what);
        } catch (Throwable e) {
            Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
            return what + ": DENIED (ownership check failed: " + c + ")";
        }
    }


    public static String denied(SFGUID src, SFGUID dst, String what) {
        if (!resolve()) return null;
        try {
            return (String) denyGuids.invoke(null, src, dst, what);
        } catch (Throwable e) {
            Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
            return what + ": DENIED (ownership check failed: " + c + ")";
        }
    }

    public static String report() {
        if (!resolve()) return "ownership: not installed";
        try {
            return String.valueOf(report.invoke(null));
        } catch (Throwable e) {
            return "ownership: " + e;
        }
    }
}
