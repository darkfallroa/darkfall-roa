// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;

public class rnn {
    public static final boolean copn = false;
    public static final int copo = 5;
    public static final int copp = 1;
    public static final int copq = 10;
    private static int copr = -1;
    private static int cops = -1;

    private rnn() {
    }

    public static int xfz() {
        if (copr <= 0) {
            copr = SFResourceConstants.apv("r_papyrus");
        }
        return copr;
    }

    public static int xga() {
        if (cops <= 0) {
            cops = SFResourceConstants.apv("r_Ink");
        }
        return cops;
    }

    public static boolean fdu(int n) {
        return n > 0 && (n == rnn.xfz() || n == rnn.xga());
    }

    public static int bxl(boolean bl) {
        return 5 * SFSkillConstants.bxo(bl);
    }

    public static int bxm(boolean bl) {
        return 1 * SFSkillConstants.bxo(bl);
    }

    private static int[] xgb() {
        return new int[]{SFSkillConstants.wgw, SFSkillConstants.wgv, SFSkillConstants.wcl, SFSkillConstants.wci, SFSkillConstants.wcs, SFSkillConstants.wcq, SFSkillConstants.wfv, SFSkillConstants.wgp, SFSkillConstants.wdu};
    }

    public static boolean fdv(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.uml);
    }

    public static int aaa(int n, int n2, String string, agi agi2) {
        if (n <= 0 || n2 <= 0 || rnn.fdv(n2)) {
            return 0;
        }
        boolean bl = false;
        for (int n3 : rnn.xgb()) {
            if (n3 != n) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return 0;
        }
        if (n == SFSkillConstants.wdu) {
            if (agi2 == null || !SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uja)) {
                return 0;
            }
            return Math.max(0, dhc.aae(agi2));
        }
        Object object = string == null ? "" : string.toLowerCase();
        if (!(n != SFSkillConstants.wfv || SFResourceConstants.bqt(n2) && ((String)object).startsWith("bloodcraft"))) {
            return 0;
        }
        if (!(n != SFSkillConstants.wgp || SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ujb) && !SFResourceConstants.bqt(n2) && ((String)object).startsWith("shadecraft"))) {
            return 0;
        }
        if (dhc.aeb(n, n2) == null) {
            return 0;
        }
        return Math.max(0, dhc.aec(n, n2));
    }

    public static List aaa(int n, String string, agi agi2) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        if (n <= 0 || rnn.fdv(n)) {
            return arrayList;
        }
        for (int n2 : rnn.xgb()) {
            if (rnn.aaa(n2, n, string, agi2) <= 0) continue;
            arrayList.add(n2);
        }
        return arrayList;
    }
}

