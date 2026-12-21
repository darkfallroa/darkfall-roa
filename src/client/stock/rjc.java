// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class rjc {
    private static final long cncv = 30000L;
    public static final String cncw = "faction_war_reason_kill";
    public static final String cncx = "faction_war_reason_assist";
    public static final int cncy = 0x4C000000;
    private static final long cncz = 10000L;
    private final aiq cnda;
    private final rjh cndb = new rjh();
    private final Map cndc = new HashMap();
    private rjf cndd = null;

    public rjc(aiq aiq2) {
        this.cnda = aiq2;
    }

    public void aaa(SFGUID sFGUID, boolean bl, SFVector3 sFVector3) {
        if (!SFGamelogicInfo.yrm().isEnabled()) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        try {
            this.aab(sFGUID, bl, sFVector3);
        }
        catch (RuntimeException runtimeException) {
            rjc.aab("notePendingKill", runtimeException);
        }
    }

    private void aab(SFGUID sFGUID, boolean bl, SFVector3 sFVector3) {
        long l = System.currentTimeMillis();
        this.aeh(l);
        rje rje2 = new rje();
        rje2.msa = bl;
        rje2.Position = sFVector3;
        rje2.cndg = l;
        this.cndc.put(sFGUID.getObjectSpaceGUID(), rje2);
    }

    public static boolean aab(SFAlignmentInteractionType sFAlignmentInteractionType) {
        return sFAlignmentInteractionType == SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_GANK || sFAlignmentInteractionType == SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_KILL;
    }

    public static void aaa(ekm ekm2, adi adi2) {
        if (!SFGamelogicInfo.yrm().isEnabled()) {
            return;
        }
        if (ekm2 == null || adi2 == null || adi2.adi() == null) {
            return;
        }
        if (!rjc.aab(adi2.adp())) {
            return;
        }
        try {
            SFObject sFObject = ekm2.kbw().kbs().aad(adi2.adi());
            if (!(sFObject instanceof aiq)) {
                return;
            }
            ((aiq)sFObject).uvy().aao(adi2);
        }
        catch (RuntimeException runtimeException) {
            rjc.aab("onKillContext", runtimeException);
        }
    }

    private static void aab(String string, RuntimeException runtimeException) {
        nhv.aav(5, "SFFactionWarKillScorer", string + "() failed, no score given: " + String.valueOf(runtimeException));
        nhv.aad("SFFactionWarKillScorer", runtimeException);
    }

    private void aao(adi adi2) {
        SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
        if (adi2.adj() == null) {
            return;
        }
        int n = adi2.adj().getObjectSpaceGUID();
        rje rje2 = (rje)this.cndc.remove(n);
        if (rje2 == null) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - rje2.cndg > 30000L) {
            return;
        }
        if (nju.cjmg) {
            return;
        }
        if (this.cnda.azx() != null && this.cnda.azx().isGM()) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = rjc.exo(adi2.adb());
        SFRaceAlliance sFRaceAlliance2 = rjc.exo(adi2.add());
        azk azk2 = adi2.aea();
        boolean bl = adi2.aec() || azk2 != null && azk2.vnn();
        int n2 = rjb.aaj(adi2.adf());
        if (!rjb.aaa(adi2.ada(), adi2.adz(), sFRaceAlliance, adi2.adc(), adi2.adx(), sFRaceAlliance2, adi2.ado(), adi2.adm(), bl, n2, sFFactionWarScoreConfig.isScoreKillsOnLawlessTiles())) {
            return;
        }
        int n3 = rje2.msa ? sFFactionWarScoreConfig.getAssistPoints() : sFFactionWarScoreConfig.getKillPoints();
        n3 = Math.round((float)n3 * rjb.abo(n2, sFFactionWarScoreConfig.getCapitalTileMultiplier()));
        int n4 = this.aaa(sFFactionWarScoreConfig).aad(n, n3, l);
        String string = rje2.Position == null ? null : SFDarkfallConfig.ajj(rje2.Position);
        rjd rjd2 = new rjd();
        rjd2.cnde = new rjx(this.cnda.getGUID().getObjectSpaceGUID(), this.cnda.awb(), sFRaceAlliance.ordinal(), rje2.msa ? 2 : 1, n4, n, null, string);
        rjd2.cndf = rje2.msa ? cncx : cncw;
        rjd2.Position = rje2.Position;
        if (n4 <= 0) {
            this.aaa(rjd2, 1.0f);
            return;
        }
        int n5 = this.cndb.aaa(rjd2, l);
        mam mam2 = (mam)this.cnda.getMessageDelegator().aaq(259, this.cnda.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.dmf(0x4C000000 | n5);
        mam2.blh(rjc.aaa(n, SFDarkfallConfig.abkw, SFDarkfallConfig.abkx, sFFactionWarScoreConfig.getVictimDecayWindowSeconds(), sFFactionWarScoreConfig.getVictimDecayExcludeRecentSeconds()));
        this.cnda.getMessageDelegator().aab(mam2);
    }

    public static String aaa(int n, int n2, int n3, int n4, int n5) {
        return "SELECT COUNT(*) FROM faction_war_score_event WHERE game_id=" + n2 + " AND world_id=" + n3 + " AND target_character_id=" + n + " AND event_type=1 AND points>0 AND event_time <= UTC_TIMESTAMP() - INTERVAL " + n5 + " SECOND AND event_time > UTC_TIMESTAMP() - INTERVAL " + n4 + " SECOND";
    }

    public static boolean exn(int n) {
        return (n & 0xFF000000) == 0x4C000000;
    }

    public void acl(man man2) {
        try {
            rjd rjd2 = (rjd)this.cndb.exp(man2.qqw());
            if (rjd2 == null) {
                return;
            }
            int n = 0;
            noo noo2 = man2.qrc();
            if (noo2 == null || noo2.lrj() != 0 || noo2.sql() == null || noo2.sql().length == 0) {
                nhv.aav(5, "SFFactionWarKillScorer", "victim death count failed for victim " + rjd2.cnde.abwe + ", scoring without victim decay");
            } else {
                n = Integer.parseInt(noo2.sql()[0].sqn()[0].toString().trim());
            }
            SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
            this.aaa(rjd2, rkd.aaa(n, sFFactionWarScoreConfig.getVictimDecay(), sFFactionWarScoreConfig.getVictimMaxScoredDeaths()));
        }
        catch (RuntimeException runtimeException) {
            rjc.aab("handleVictimQueryResult", runtimeException);
        }
    }

    public void aeg(long l) {
        if (this.cndb.size() == 0) {
            return;
        }
        try {
            for (rjd rjd2 : this.cndb.aai(l, 10000L)) {
                nhv.aav(5, "SFFactionWarKillScorer", "victim death count for victim " + rjd2.cnde.abwe + " did not answer, scoring without victim decay");
                this.aaa(rjd2, 1.0f);
            }
        }
        catch (RuntimeException runtimeException) {
            rjc.aab("sweepTimedOutQueries", runtimeException);
        }
    }

    private void aaa(rjd rjd2, float f) {
        rjx rjx2 = rjd2.cnde;
        int n = rkd.abu(rjx2.cngw, f);
        ArrayList<rjx> arrayList = new ArrayList<rjx>();
        arrayList.add(new rjx(rjx2.cngt, rjx2.cngu, rjx2.afmq, rjx2.cngv, n, rjx2.abwe, null, rjx2.cngy));
        rjw.aaa(this.cnda.getMessageDelegator(), this.cnda.getGUID(), arrayList, System.currentTimeMillis());
        if (n > 0) {
            this.cnda.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_WAR_SCORE, new nls(n), new nmc(rjd2.cndf));
            this.cnda.adi(rjd2.Position);
            this.cnda.uxq().aej(System.currentTimeMillis());
        }
    }

    private rjf aaa(SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        if (this.cndd == null) {
            this.cndd = new rjf(sFFactionWarScoreConfig.getRepeatVictimWindowSeconds(), sFFactionWarScoreConfig.getRepeatVictimDecay(), sFFactionWarScoreConfig.getRepeatVictimMaxScoredKills());
        }
        return this.cndd;
    }

    private static SFRaceAlliance exo(int n) {
        return SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar(n));
    }

    private void aeh(long l) {
        Iterator iterator = this.cndc.entrySet().iterator();
        while (iterator.hasNext()) {
            if (l - ((rje)iterator.next().getValue()).cndg <= 30000L) continue;
            iterator.remove();
        }
    }
}

