















import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public final class DfPartyInfo {
    private static java.lang.reflect.Field membersField;

    private DfPartyInfo() {
    }


    public static Object partyKey(Object pso) {
        return partyGuid(pso);
    }


    public static SFGUID partyGuid(Object pso) {
        if (!(pso instanceof jis)) return null;
        gmc pm = ((jis) pso).bRx();
        if (pm == null || !pm.bfI()) return null;
        jfz st = pm.bfH();
        return st == null ? null : st.GUID;
    }


    public static int partySize(Object pso) {
        if (partyGuid(pso) == null) return 0;
        return ((jis) pso).bRx().bfH().eqK;
    }





    public static List members(Object pso) {
        List out = new ArrayList();
        SFGUID g = partyGuid(pso);
        if (g == null) return out;
        try {
            kof o = ((jis) pso).getMessageDelegator().aKm().bkz().br(g);
            if (!(o instanceof hys)) return out;
            if (membersField == null) {
                java.lang.reflect.Field f = hys.class.getDeclaredField("dEJ");
                f.setAccessible(true);
                membersField = f;
            }
            Map m = (Map) membersField.get(o);
            List rows = new ArrayList(m.values());
            java.util.Collections.sort(rows, new java.util.Comparator() {
                public int compare(Object a, Object b) { return ((jcc) a).TZ - ((jcc) b).TZ; }
            });
            for (int i = 0; i < rows.size(); i++) out.add(((jcc) rows.get(i)).YO());
        } catch (Throwable e) {
            dkh.c(5, "DfPartyInfo", "members(): " + e);
        }
        return out;
    }

    private static final Map promoted = new java.util.HashMap();


    public static SFGUID leader(Object pso) {
        SFGUID g = partyGuid(pso);
        if (g == null) return null;
        List m = members(pso);
        if (m.isEmpty()) return null;
        SFGUID p = (SFGUID) promoted.get(g);
        return p != null && m.contains(p) ? p : (SFGUID) m.get(0);
    }


    public static boolean isLeader(Object pso) {
        SFGUID l = leader(pso);
        return l != null && pso instanceof jis && l.equals(((jis) pso).getGUID());
    }

    static void setLeader(SFGUID party, SFGUID memberPso) {
        promoted.put(party, memberPso);
    }


    static void forgetEnded(java.util.Set live) {
        promoted.keySet().retainAll(live);
    }


    public static boolean sameParty(Object a, Object b) {
        SFGUID x = partyGuid(a), y = partyGuid(b);
        return x != null && x.equals(y);
    }
}
