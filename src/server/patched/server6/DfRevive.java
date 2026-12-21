





import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class DfRevive {
    private DfRevive() {
    }

    private static final Map<String, Object> PENDING = new HashMap<String, Object>();

    public static double deadlineSeconds() {
        try {
            double d = Double.parseDouble(System.getProperty("dfhost.revive.deadlineSeconds", "30"));
            return d >= 5.0 ? d : 5.0;
        } catch (Exception e) {
            return 30.0;
        }
    }


    public static float defaultSkill() {
        try { return Float.parseFloat(System.getProperty("dfhost.revive.defaultSkill", "50")); } catch (Exception e) { return 50f; }
    }

    private static String key(SFGUID g) {
        return g.getNodeID() + "," + g.getObjectSpaceGUID() + "," + g.getObjectGUID();
    }


    public static synchronized boolean claim(SFGUID target, Object fo) {
        String k = key(target);
        Object cur = PENDING.get(k);
        if (cur != null && cur != fo) return false;
        PENDING.put(k, fo);
        return true;
    }

    public static synchronized void release(SFGUID target, Object fo) {
        String k = key(target);
        if (PENDING.get(k) == fo) PENDING.remove(k);
    }

    public static synchronized int pendingCount() {
        return PENDING.size();
    }






    public static float skillLevel(epa fo, ayz r) {
        float lvl = 0f;
        if (r instanceof jfa) lvl = ((jfa) r).SkillLevel;
        if (lvl <= 0f) {
            try {
                SFGUID who = r.IW != null ? r.IW : r.SourceObjectGUID;
                Object o = who == null ? null : fo.MessageDelegator.br(who);
                if (o instanceof beo) {
                    kcf k = ((beo) o).aty();
                    lvl = k.Gx(arc.aSV);
                    float sub = 0f;
                    if (lvl <= 0f) {
                        int t = hsj.bvK().getType("s_Revive_1");
                        if (t > 0) sub = k.Gx(t);
                        lvl = sub;
                    }
                    dkh.c(3, "DfRevive", "reviver " + who + " s_Revive level " + k.Gx(arc.aSV) + ", s_Revive_1 level " + sub);
                }
            } catch (Throwable t) {
                dkh.c(3, "DfRevive", "skill level lookup failed: " + t);
            }
        }
        if (lvl <= 0f) {


            lvl = defaultSkill();
            dkh.c(3, "DfRevive", "reviver's s_Revive level not readable here - using dfhost.revive.defaultSkill " + lvl);
        }
        if (lvl < 1f) lvl = 1f;
        if (lvl > 100f) lvl = 100f;
        return lvl;
    }
}
