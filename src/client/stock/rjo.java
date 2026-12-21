// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class rjo {
    public static final int cnew = 0x4D000000;
    private static final int cnex = 0xFFFFFF;
    private static final Set cney = new HashSet();
    private static String cnez = null;
    private final aiq cnfa;
    private rjq cnfb = null;
    private Boolean cnfc = null;
    private int Sequence = 0;
    private int cnfd = -1;
    private int cnfe = -1;
    private int cnff = -1;
    private int cnfg = 0;
    private String cnfh = null;

    public rjo(aiq aiq2) {
        this.cnfa = aiq2;
    }

    public static boolean exs(int n) {
        return (n & 0xFF000000) == 0x4D000000;
    }

    public static String abt(int n, int n2, int n3) {
        return "SELECT race_alliance, points FROM faction_war_score_period WHERE game_id=" + n2 + " AND world_id=" + n3 + " AND period_type=3 AND period_key=0 AND character_id=" + n;
    }

    public static rjp aaa(String[][] stringArray, SFRaceAlliance sFRaceAlliance, rjr rjr2, Set set2, String string, String string2) {
        rjp rjp2 = new rjp();
        long l = 0L;
        int n = sFRaceAlliance == null ? -1 : sFRaceAlliance.ordinal();
        for (String[] stringArray2 : stringArray) {
            int n2 = Math.max(0, rjo.acu(rjo.aae(stringArray2, 1), 0));
            l += (long)n2;
            if (rjo.acu(rjo.aae(stringArray2, 0), -2) != n) continue;
            rjp2.agqi = n2;
        }
        rjp2.cnfi = rjr2.aeq(l);
        if (!rjr2.isValid()) {
            return rjp2;
        }
        rjp2.ckpl = rjr2.exu(rjp2.agqi);
        for (int i = 1; i <= rjp2.ckpl; ++i) {
            String string3 = rjr2.aaa(sFRaceAlliance, i);
            if (string3 == null) continue;
            rjp2.cnfj = i;
            rjp2.cnfk = string3;
            if (set2 != null && set2.contains(string3.toLowerCase(Locale.ROOT))) continue;
            rjp2.cnfl.add(string3);
        }
        rjp2.cnfo = rjr2.ckm(string);
        rjp2.cnfp = rjr2.ckm(string2);
        rjp2.cnfm = rjp2.cnfo != null && rjp2.cnfo != sFRaceAlliance;
        rjp2.cnfn = rjp2.cnfp != null && rjp2.cnfp != sFRaceAlliance;
        return rjp2;
    }

    public static boolean aab(SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        return sFFactionWarScoreConfig != null && sFFactionWarScoreConfig.isEnabled() && rjr.aac(sFFactionWarScoreConfig).isValid();
    }

    public void aej(long l) {
        if (this.cnfb != null) {
            this.cnfb.aep(l);
        }
    }

    public void adf(long l) {
        try {
            if (nju.cjmg) {
                return;
            }
            if (!this.cnfa.awu()) {
                return;
            }
            SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
            if (this.cnfc == null) {
                this.cnfc = rjo.aab(sFFactionWarScoreConfig);
                if (sFFactionWarScoreConfig.isEnabled() && !this.cnfc.booleanValue()) {
                    rjo.ckl(rjr.aac(sFFactionWarScoreConfig).wug());
                }
            }
            if (!this.cnfc.booleanValue()) {
                return;
            }
            eaz eaz2 = this.cnfa.azk();
            if (eaz2 == null || !eaz2.dme()) {
                return;
            }
            if (this.cnfb == null) {
                this.cnfb = new rjq((long)sFFactionWarScoreConfig.getRankCheckIntervalSeconds() * 1000L);
            }
            if (!this.cnfb.aem(l)) {
                return;
            }
            this.cnfb.aen(l);
            this.Sequence = this.Sequence + 1 & 0xFFFFFF;
            this.cnfd = 0x4D000000 | this.Sequence;
            mam mam2 = (mam)this.cnfa.getMessageDelegator().aaq(259, this.cnfa.getGUID(), ebq.abdb);
            mam2.blg("Darkfall_Read");
            mam2.dmf(this.cnfd);
            mam2.blh(rjo.abt(this.cnfa.getGUID().getObjectSpaceGUID(), SFDarkfallConfig.abkw, SFDarkfallConfig.abkx));
            this.cnfa.getMessageDelegator().aab(mam2);
        }
        catch (RuntimeException runtimeException) {
            this.aab("tick", runtimeException);
        }
    }

    public void acn(man man2) {
        try {
            noo noo2;
            if (man2.qqw() == this.cnfe) {
                this.aco(man2);
                return;
            }
            if (man2.qqw() != this.cnfd) {
                return;
            }
            this.cnfd = -1;
            long l = System.currentTimeMillis();
            if (this.cnfb != null) {
                this.cnfb.aeo(l);
            }
            if ((noo2 = man2.qrc()) == null || noo2.lrj() != 0) {
                nhv.aav(5, "SFFactionWarRankKeeper", "rank check failed for character " + this.cnfa.getGUID().getObjectSpaceGUID() + (String)(noo2 == null ? "" : ": error " + noo2.lrj()));
                return;
            }
            rjr rjr2 = rjr.aac(SFGamelogicInfo.yrm());
            if (!rjr2.isValid()) {
                rjo.ckl(rjr2.wug());
                return;
            }
            eaz eaz2 = this.cnfa.azk();
            SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(this.cnfa.axu());
            rjp rjp2 = rjo.aaa(rjo.aay(noo2), sFRaceAlliance, rjr2, eaz2.xri(), eaz2.chi(this.cnfa.awd()), eaz2.chi(this.cnfa.awq()));
            riv.aaa(this.cnfa, 4689, rjp2.ckpl);
            this.cnff = rjp2.cnfi;
            this.wue();
            if (rjp2.cnfm) {
                this.cnfa.agd(0);
                this.aao(rjp2.cnfo);
            }
            if (rjp2.cnfn) {
                this.cnfa.agg(0);
                this.aao(rjp2.cnfp);
            }
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            for (String string : rjp2.cnfl) {
                int n = eaz2.atg(string);
                if (n <= 0) {
                    if (!cney.add(string)) continue;
                    nhv.aav(5, "SFFactionWarRankKeeper", "rank title \"" + string + "\" is not in player_titles (migration 20261003_faction_war_rank_titles not applied?)");
                    continue;
                }
                arrayList.add(n);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Object object = new int[arrayList.size()];
            for (int i = 0; i < ((Object)object).length; ++i) {
                object[i] = (Integer)arrayList.get(i);
            }
            if (eaz2.aeh((int[])object)) {
                this.cnfg = rjp2.cnfj;
                this.cnfh = rjp2.cnfl.contains(rjp2.cnfk) ? rjp2.cnfk : null;
            }
        }
        catch (RuntimeException runtimeException) {
            this.aab("handleQueryResult", runtimeException);
        }
    }

    public static int acw(int n, String string) {
        if (string == null) {
            return -1;
        }
        int n2 = rjo.acu(string, Integer.MIN_VALUE);
        if (n2 == Integer.MIN_VALUE) {
            return -1;
        }
        return Math.max(0, n - n2);
    }

    private void wue() {
        this.Sequence = this.Sequence + 1 & 0xFFFFFF;
        this.cnfe = 0x4D000000 | this.Sequence;
        mam mam2 = (mam)this.cnfa.getMessageDelegator().aaq(259, this.cnfa.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.dmf(this.cnfe);
        mam2.blh(rjl.abs(SFDarkfallConfig.abkw, SFDarkfallConfig.abkx, this.cnfa.getGUID().getObjectSpaceGUID()));
        this.cnfa.getMessageDelegator().aab(mam2);
    }

    private void aco(man man2) {
        this.cnfe = -1;
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0 || noo2.sql() == null || noo2.sql().length == 0) {
            nhv.aav(5, "SFFactionWarRankKeeper", "faction point balance read failed for character " + this.cnfa.getGUID().getObjectSpaceGUID() + (String)(noo2 == null ? "" : ": error " + noo2.lrj()) + " (migration 20261003_faction_war_points_purchase applied?)");
            return;
        }
        noj[] nojArray = noo2.sql()[0].sqn();
        int n = rjo.acw(this.cnff, nojArray == null || nojArray.length == 0 || nojArray[0] == null ? null : nojArray[0].toString());
        if (this.cnff >= 0 && n >= 0) {
            riv.aaa(this.cnfa, 4688, n);
        }
    }

    public void ext(int n) {
        int n2 = riv.aab(this.cnfa, 4688, 0);
        riv.aaa(this.cnfa, 4688, Math.max(0, n2 - n));
    }

    public void aek(long l) {
        this.aej(l);
    }

    public void adt(int[] nArray) {
        try {
            if (this.cnfh != null) {
                SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(this.cnfa.axu());
                this.cnfa.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_WAR_RANK_REACHED, new nly(this.cnfh), sFRaceAlliance.getDisplayUtterance());
            }
        }
        catch (RuntimeException runtimeException) {
            this.aab("onRankTitlesGranted", runtimeException);
        }
        finally {
            this.cnfg = 0;
            this.cnfh = null;
        }
    }

    public void wuf() {
        this.cnfg = 0;
        this.cnfh = null;
    }

    public boolean ckk(String string) {
        try {
            rjr rjr2 = rjr.aac(SFGamelogicInfo.yrm());
            SFRaceAlliance sFRaceAlliance = rjr2.ckm(string);
            if (sFRaceAlliance == null) {
                return false;
            }
            if (sFRaceAlliance == SFRaceAlliance.getRaceAllianceFromRaceType(this.cnfa.axu())) {
                return false;
            }
            this.aao(sFRaceAlliance);
            return true;
        }
        catch (RuntimeException runtimeException) {
            this.aab("refuseWearing", runtimeException);
            return false;
        }
    }

    private void aao(SFRaceAlliance sFRaceAlliance) {
        this.cnfa.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_WAR_RANK_TITLE_WRONG_ALLIANCE, sFRaceAlliance.getDisplayUtterance());
    }

    private static String[][] aay(noo noo2) {
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            return new String[0][];
        }
        String[][] stringArray = new String[nopArray.length][];
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            stringArray[i] = new String[nojArray.length];
            for (int j = 0; j < nojArray.length; ++j) {
                stringArray[i][j] = nojArray[j] == null ? "" : nojArray[j].toString();
            }
        }
        return stringArray;
    }

    private static void ckl(String string) {
        if (string != null && !string.equals(cnez)) {
            cnez = string;
            nhv.aav(5, "SFFactionWarRankKeeper", "faction war ranks are off: " + string);
        }
    }

    private void aab(String string, RuntimeException runtimeException) {
        nhv.aav(5, "SFFactionWarRankKeeper", string + "() failed: " + String.valueOf(runtimeException));
        nhv.aad("SFFactionWarRankKeeper", runtimeException);
    }

    private static String aae(String[] stringArray, int n) {
        if (stringArray == null || n < 0 || n >= stringArray.length || stringArray[n] == null) {
            return "";
        }
        return stringArray[n];
    }

    private static int acu(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (RuntimeException runtimeException) {
            try {
                double d = Double.parseDouble(string.trim());
                return d >= 2.147483647E9 ? Integer.MAX_VALUE : (d <= -2.147483648E9 ? Integer.MIN_VALUE : (int)d);
            }
            catch (RuntimeException runtimeException2) {
                return n;
            }
        }
    }
}

