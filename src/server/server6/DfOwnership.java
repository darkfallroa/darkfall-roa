
















import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class DfOwnership {
    public static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.ownership", "true"));
    static int checked = 0, denied = 0, logged = 0;

    private DfOwnership() {
    }


    public static int clientNodeOf(jis pso) {
        if (pso == null) return 0;
        int a = 0, b = 0;
        SFGUID sys = null;
        try {
            a = pso.uD();
        } catch (Throwable e) {

        }
        try {
            sys = pso.kP();
            b = sys == null ? 0 : sys.getNodeID();
        } catch (Throwable e) {

        }
        if (logged < 8) {
            logged++;
            log("client node of " + name(pso) + ": jis.uD() = " + a + ", jis.kP() = " + sys + (a >= 1024 && b >= 1024 && a != b ? " (DIFFERENT)" : ""));
        }
        return pickClientNode(a, b);
    }


    static int pickClientNode(int uD, int sysNode) {
        if (uD >= 1024) return uD;
        return sysNode >= 1024 ? sysNode : 0;
    }


    static boolean owns(int srcNode, int targetClientNode) {
        return srcNode >= 1024 && srcNode == targetClientNode;
    }


    static jis psoOf(SFGUID g) {
        if (g == null || jej.gcl == null) return null;
        kof o = jej.gcl.br(g);
        if (o instanceof jis) return (jis) o;
        if (o instanceof beo) return ((beo) o).Kw();
        return null;
    }






    public static String deny(Object message, String what) {
        if (!ENABLED) return null;
        checked++;
        if (!(message instanceof SFMessageBase)) return refuse(what, "not a message: " + message);
        SFMessageBase m = (SFMessageBase) message;
        return denyGuids(m.cC(), m.alC(), what, message);
    }


    public static String denyGuids(SFGUID src, SFGUID dst, String what) {
        if (!ENABLED) return null;
        checked++;
        return denyGuids(src, dst, what, null);
    }

    private static String denyGuids(SFGUID src, SFGUID dst, String what, Object message) {
        int sn = src == null ? 0 : src.getNodeID();
        jis pso = psoOf(dst);
        if (pso == null && message instanceof cmt) return denyChat(message, chatRecord((cmt) message), what);
        int cn = clientNodeOf(pso);
        if (owns(sn, cn)) return null;
        return refuse(what, "src=" + src + " (node " + sn + ") dst=" + dst + " (" + (pso == null ? "no player" : name(pso) + ", client node " + cn) + ")");
    }


    static Object chatRecord(cmt c) {
        java.util.Map clients = DfRecall.chatClients();
        return clients == null || c.cC() == null ? null : clients.get(bvd.i(bvd.cXO, c.cC().getNodeID()));
    }


    public static String denyChatLine(Object message, String what) {
        if (!ENABLED) return null;
        checked++;
        if (!(message instanceof cmt)) return refuse(what, "not a chat line: " + message);
        return denyChat(message, chatRecord((cmt) message), what);
    }


    public static String denyChat(Object message, Object record, String what) {
        if (!ENABLED) return null;
        if (!(message instanceof cmt)) return refuse(what, "not a chat line: " + message);
        cmt c = (cmt) message;
        int sn = c.cC() == null ? 0 : c.cC().getNodeID();
        if (!(record instanceof ffj)) return refuse(what, "src=" + c.cC() + ": no chat client record for node " + sn);
        ffj f = (ffj) record;
        int rn = f.HV != null ? f.HV.getNodeID() : f.cOJ != null ? f.cOJ.getNodeID() : 0;
        if (owns(sn, rn)) return null;
        return refuse(what, "src=" + c.cC() + " (node " + sn + ") but the chat client record is node " + rn + " (" + f.HV + ")");
    }

    private static String refuse(String what, String detail) {
        denied++;
        return what + ": DENIED (not owner) " + detail;
    }

    static String name(jis pso) {
        try {
            return pso.kQ() + " " + pso.getGUID();
        } catch (Throwable e) {
            return String.valueOf(pso);
        }
    }

    static void log(String s) {
        try {
            dfhost.HostBridge.hostLog("ownership: " + s);
        } catch (Throwable e) {

        }
    }

    public static String report() {
        return "ownership: checked=" + checked + " denied=" + denied + (ENABLED ? "" : " (OFF, -Ddfhost.ownership=false)");
    }
}
