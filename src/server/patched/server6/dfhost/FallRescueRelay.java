package dfhost;

import java.util.ArrayList;
import java.util.List;

import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;









public final class FallRescueRelay {
    private FallRescueRelay() { }

    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.fallRescue", "true"));
    private static final List<Object> requests = new ArrayList<Object>();
    private static java.lang.reflect.Method handle, forward, tick, report, isCode;
    private static boolean broken = false;
    private static int taken = 0;

    private static void resolve() throws Exception {
        if (handle != null) return;
        Class<?> r = Class.forName("DfFallRescue");
        handle = r.getMethod("handle", Object.class);
        forward = r.getMethod("forward", Object.class);
        tick = r.getMethod("tick");
        report = r.getMethod("report");
        isCode = r.getMethod("isRequestCode", int.class);
    }

    private static Object field(Object o, String name) throws Exception {
        for (Class<?> k = o.getClass(); k != null; k = k.getSuperclass()) {
            try { java.lang.reflect.Field f = k.getDeclaredField(name); f.setAccessible(true); return f.get(o); } catch (NoSuchFieldException ignored) { }
        }
        throw new NoSuchFieldException(name);
    }


    public static boolean offer(Object o, int runMode) {
        if (!ENABLED || broken || (runMode != 9 && runMode != 10) || !(o instanceof SFMessageBase)) return false;
        String cls = o.getClass().getName();
        if (!(runMode == 10 && cls.equals("cmt")) && !(runMode == 9 && cls.equals("cgs"))) return false;
        SFGUID from = ((SFMessageBase) o).cC();
        if (from == null || from.getNodeID() < 1024) return false;
        try {
            if (cls.equals("cmt")) {
                Object text = field(o, "dNk");
                if (!(text instanceof String)) return false;
                String t = ((String) text).trim().toLowerCase();
                if (!t.equals("!unstuck") && !t.startsWith("!unstuck ") && !t.equals("!stuck")) return false;
            } else {
                resolve();
                int skill = ((Number) field(o, "SkillType")).intValue();
                if (!Boolean.TRUE.equals(isCode.invoke(null, Integer.valueOf(skill)))) return false;
            }
            synchronized (requests) { requests.add(o); taken++; }
            return true;
        } catch (Throwable e) {
            broken = true;
            HostBridge.hostLog("fallrescue: relay disabled after " + e);
            return false;
        }
    }


    public static void drain(int mode) {
        if (!ENABLED || broken || (mode != 9 && mode != 10)) return;
        Object[] req;
        synchronized (requests) {
            req = requests.isEmpty() ? null : requests.toArray();
            requests.clear();
        }
        if (req == null && mode != 9) return;
        try {
            resolve();
            if (req != null) for (Object o : req) {
                try {
                    HostBridge.hostLog(String.valueOf((mode == 10 ? forward : handle).invoke(null, o)));
                } catch (java.lang.reflect.InvocationTargetException e) {
                    HostBridge.hostLog("fallrescue: request failed: " + e.getCause());
                }
            }
            if (mode == 9) tick.invoke(null);
        } catch (Throwable e) {
            Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
            broken = true;
            HostBridge.hostLog("fallrescue: FAILED, fall rescue disabled until the next restart: " + c);
            java.io.StringWriter sw = new java.io.StringWriter();
            c.printStackTrace(new java.io.PrintWriter(sw));
            HostBridge.hostLog(sw.toString());
        }
    }

    public static String report() {
        try {
            if (handle == null) return "fallrescue: requests=" + taken + (broken ? " BROKEN" : "");
            return "fallrescue: requests=" + taken + (broken ? " BROKEN" : "") + " | " + report.invoke(null);
        } catch (Throwable e) {
            return "fallrescue: " + e;
        }
    }
}
