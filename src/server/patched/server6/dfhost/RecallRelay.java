package dfhost;

import java.util.ArrayList;
import java.util.List;

import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;














public final class RecallRelay {
    private RecallRelay() { }

    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.recall", "true"));
    private static final List<Object> requests = new ArrayList<Object>();
    private static final List<Object> actions = new ArrayList<Object>();
    private static int recallSkill = 0, houseSkill = 0;
    private static java.lang.reflect.Method handle, action, tick, report, isCode, forward, interrupt;
    private static boolean broken = false;
    private static int taken = 0;

    private static void resolve() throws Exception {
        if (handle != null) return;
        Class<?> arc = Class.forName("arc");
        recallSkill = arc.getField("aQB").getInt(null);
        houseSkill = arc.getField("aQE").getInt(null);
        Class<?> r = Class.forName("DfRecall");
        handle = r.getMethod("handle", Object.class);
        interrupt = r.getMethod("interrupt", Object.class);
        forward = r.getMethod("forward", Object.class);
        isCode = r.getMethod("isRequestCode", int.class);
        action = r.getMethod("action", Object.class);
        tick = r.getMethod("tick");
        report = r.getMethod("report");
    }

    private static Object field(Object o, String name) throws Exception {
        for (Class<?> k = o.getClass(); k != null; k = k.getSuperclass()) {
            try { java.lang.reflect.Field f = k.getDeclaredField(name); f.setAccessible(true); return f.get(o); } catch (NoSuchFieldException ignored) { }
        }
        throw new NoSuchFieldException(name);
    }


    public static boolean offer(Object o, int runMode, int ownNode) {
        if (CityRightsRelay.offer(o, runMode)) return true;
        if (chatCmdOffer(o, runMode)) return true;
        if (fallRescueOffer(o, runMode)) return true;
        if (mapShareOffer(o, runMode)) return true;
        if (voiceOffer(o, runMode)) return true;
        if (!ENABLED || broken || (runMode != 9 && runMode != 10) || !(o instanceof SFMessageBase)) return false;
        String cls = o.getClass().getName();
        boolean nativeStop = "roa64".equals(System.getProperty("dfhost.clientProfile")) && (cls.equals("aow") || cls.equals("kas"));
        if (!cls.equals("cmt") && !cls.equals("cgs") && !nativeStop) return false;
        SFGUID from = ((SFMessageBase) o).cC();
        if (from == null || from.getNodeID() < 1024) return false;
        try {
            if (cls.equals("cmt")) {
                Object text = field(o, "dNk");
                if (!(text instanceof String) || !((String) text).trim().toLowerCase().startsWith("!recall")) return false;
                synchronized (requests) { requests.add(o); taken++; }
                return true;
            }
            if (runMode != 9) return false;
            resolve();
            int skill = ((Number) field(o, "SkillType")).intValue();
            if (nativeStop) {
                if (skill != recallSkill && skill != houseSkill && skill != 1073538612) return false;
                synchronized (requests) { requests.add(o); taken++; }
                return true;
            }
            if (Boolean.TRUE.equals(isCode.invoke(null, Integer.valueOf(skill)))) {
                synchronized (requests) { requests.add(o); taken++; }
                return true;
            }
            synchronized (requests) { actions.add(o); }
            return false;
        } catch (Throwable e) {
            broken = true;
            HostBridge.hostLog("recall: disabled after " + e);
            return false;
        }
    }


    public static void drain(int mode) {
        CityRightsRelay.drain(mode);
        chatCmdDrain(mode);
        fallRescueDrain(mode);
        mapShareDrain(mode);
        voiceDrain(mode);
        if (!ENABLED || broken) return;
        Object[] req, act;
        synchronized (requests) {
            req = requests.isEmpty() ? null : requests.toArray();
            act = actions.isEmpty() ? null : actions.toArray();
            requests.clear();
            actions.clear();
        }
        try {
            resolve();
            if (act != null) for (Object o : act) action.invoke(null, o);
            if (req != null) for (Object o : req) {
                String name = o.getClass().getName();
                java.lang.reflect.Method method = mode == 10 ? forward : name.equals("aow") || name.equals("kas") ? interrupt : handle;
                HostBridge.hostLog(String.valueOf(method.invoke(null, o)));
            }
            if (mode == 9) tick.invoke(null);
        } catch (Throwable e) {
            Throwable c = e instanceof java.lang.reflect.InvocationTargetException && e.getCause() != null ? e.getCause() : e;
            broken = true;
            HostBridge.hostLog("recall: FAILED, recalls disabled until the next restart: " + c);
            java.io.StringWriter sw = new java.io.StringWriter();
            c.printStackTrace(new java.io.PrintWriter(sw));
            HostBridge.hostLog(sw.toString());
        }
    }

    public static String report() {
        return recallReport() + " | " + RelayOwnership.report() + " | " + CityRightsRelay.report() + " | " + fallRescueReport() + " | " + chatCmdReport() + " | " + mapShareReport() + " | " + voiceReport();
    }


    private static boolean voiceOffer(Object o, int runMode) {
        try { return VoiceRelay.offer(o, runMode); } catch (Throwable t) { return false; }
    }

    private static void voiceDrain(int mode) {
        try { VoiceRelay.drain(mode); } catch (Throwable t) { }
    }

    private static String voiceReport() {
        try { return VoiceRelay.report(); } catch (Throwable t) { return "voice: not installed"; }
    }


    private static boolean mapShareOffer(Object o, int runMode) {
        try { return MapShareRelay.offer(o, runMode); } catch (Throwable t) { return false; }
    }

    private static void mapShareDrain(int mode) {
        try { MapShareRelay.drain(mode); } catch (Throwable t) { }
    }

    private static String mapShareReport() {
        try { return MapShareRelay.report(); } catch (Throwable t) { return "mapshare: not installed"; }
    }

    private static String recallReport() {
        try {
            if (handle == null) return "recall: requests=" + taken;
            return "recall: requests=" + taken + " | " + report.invoke(null);
        } catch (Throwable e) {
            return "recall: " + e;
        }
    }


    private static boolean chatCmdOffer(Object o, int runMode) {
        try { return ChatCommandRelay.offer(o, runMode); } catch (Throwable t) { return false; }
    }

    private static void chatCmdDrain(int mode) {
        try { ChatCommandRelay.drain(mode); } catch (Throwable t) { }
    }

    private static String chatCmdReport() {
        try { return ChatCommandRelay.report(); } catch (Throwable t) { return "chatcmd: not installed"; }
    }


    private static boolean fallRescueOffer(Object o, int runMode) {
        try { return FallRescueRelay.offer(o, runMode); } catch (Throwable t) { return false; }
    }

    private static void fallRescueDrain(int mode) {
        try { FallRescueRelay.drain(mode); } catch (Throwable t) { }
    }

    private static String fallRescueReport() {
        try { return FallRescueRelay.report(); } catch (Throwable t) { return "fallrescue: not installed"; }
    }
}
