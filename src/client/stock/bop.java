// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bop
extends cgf {
    private bnl lje = null;
    private bou ltt = null;
    private int lnp = 0;
    private double lnr = 0.0;
    private double lnu = 0.0;
    private double lnv = 0.0;
    private SFClanConquestConfig$SFClanConquestChallengePhase lnt = SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE;
    private SFGUID lms = null;
    private String gql = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private float lse = 0.0f;
    private float lsf = 0.0f;
    private SFCityType kvk = SFCityType.Unknown;
    private int loj = 0;
    private int lok = 0;
    private int lol = 0;
    private int lom = 0;
    private int lsd = 0;
    private int ltu = 0;
    private int ltv = 0;
    private int ltw = 0;
    private int ltx = 0;
    private boolean lon = false;
    private boolean lqj = false;
    private boolean los = true;
    private boolean lty = false;
    private boolean ltz = false;
    private boolean lop = false;
    private boolean lua = false;
    private boolean lub = false;
    private Map luc = null;
    private Set lud = null;
    private boq[] lue = null;
    private float luf = 0.0f;
    private int lug = 0;
    private int luh = 0;
    private int lui = -1;
    private double luj = 0.0;
    private boolean luk = false;
    private flz lul = null;
    private Set lum = null;
    private Set lpb = null;
    private double lun = 0.0;

    public bop(bnl bnl2, bou bou2) {
        this.lje = bnl2;
        this.ltt = bou2;
        this.luc = ner.rzk();
        this.lud = ner.rzl();
    }

    public int eii() {
        return this.lnp;
    }

    public void avi(int n) {
        this.lnp = n;
    }

    public double eij() {
        return this.lnr;
    }

    public SFClanConquestConfig$SFClanConquestChallengePhase eik() {
        return this.lnt;
    }

    public double eog() {
        return this.lnu;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public String dxa() {
        return this.gql;
    }

    public void aad(bof bof2) {
        this.lms = bof2.bod();
        this.gql = bof2.dxa();
        this.gqn = bof2.dxc();
        this.gqo = bof2.dxb();
        this.loj = (int)bof2.ehu();
        this.kvk = bof2.dxi();
    }

    public boolean eix() {
        return this.luk;
    }

    public bon ejb() {
        return this.ejw();
    }

    public boq amy(SFGUID sFGUID) {
        return sFGUID == null ? null : (boq)this.luc.get(sFGUID);
    }

    private boq amz(SFGUID sFGUID) {
        for (boq boq2 : this.luc.values()) {
            if (!boq2.eoy().equals(sFGUID)) continue;
            return boq2;
        }
        return null;
    }

    public void aaa(boq boq2) {
        assert (boq2 != null);
        assert (boq2.auz() != null);
        this.aiv(true);
        if (!this.luc.isEmpty()) {
            this.aaa(1, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Active, 0);
        }
        this.luc.put(boq2.auz(), boq2);
        this.ajt(boq2.awc());
    }

    public int eoh() {
        return this.luc.size();
    }

    public int eoi() {
        return this.lud == null ? 0 : this.lud.size();
    }

    public boolean ana(SFGUID sFGUID) {
        for (nhz nhz2 : this.lud) {
            if (!((SFGUID)nhz2.bszv).equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public int eoj() {
        int n = this.ltu;
        for (boq boq2 : this.luc.values()) {
            n += boq2.eil();
        }
        return n;
    }

    public int eok() {
        int n = 0;
        for (boq boq2 : this.luc.values()) {
            n += boq2.epf();
        }
        return n;
    }

    public int eit() {
        return this.lol;
    }

    public int eiu() {
        return this.lok;
    }

    public int eol() {
        return this.lom;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20006: {
                this.aaa((fhb)sFMessageBase);
                break;
            }
            case 19987: {
                this.aaa((fhg)sFMessageBase);
                break;
            }
            case 19986: {
                this.aaa((fha)sFMessageBase);
                break;
            }
            case 19985: {
                this.aaa((ffj)sFMessageBase);
                break;
            }
            case 19999: {
                this.aaa((ffr)sFMessageBase);
                break;
            }
            case 18697: {
                this.aaa((ewd)sFMessageBase);
                break;
            }
            case 12550: {
                this.aaa((flz)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 20001: {
                this.aab((ffu)sFMessageBase);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "receiveMessage", "Unhandled message recieved! Message = " + sFMessageBase.toString());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(mbt mbt2) {
        bof bof2;
        assert (mbt2 != null);
        assert (mbt2.bjcd == 1);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "restoreFromPersistence", "Restoring challenge from persistence... Challenge ID = " + mbt2.lnp + ", Challenged City = " + String.valueOf(mbt2.lms) + ", Defender Clan GUID = " + String.valueOf(mbt2.lof));
        this.lnp = mbt2.lnp;
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(mbt2.bjce);
        this.lnu = mbt2.lnu;
        this.lnv = mbt2.lnv;
        this.lms = mbt2.lms;
        this.lsd = mbt2.lsd;
        this.ltw = mbt2.ahhq;
        this.lom = mbt2.lom;
        if (mbt2.bjcf != null && mbt2.bjcg != null && mbt2.bjcf.length == mbt2.bjcg.length) {
            for (int i = 0; i < mbt2.bjcf.length; ++i) {
                this.lud.add(new nhz(mbt2.bjcf[i], mbt2.bjcg[i]));
            }
        }
        if ((bof2 = this.lje.eey().alz(this.lms)) == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "restoreFromPersistence", "Restored city cannot be located! CityGUID = " + String.valueOf(this.lms));
            assert (false);
            this.ltt.aab(this);
            return;
        }
        this.gql = bof2.dxa();
        this.gqn = bof2.dxc();
        this.kvk = bof2.dxi();
        this.gqo = bof2.dxb();
        this.loj = (int)bof2.ehu();
        this.lnr = this.MessageDelegator.fcs().TotalTime + this.lnu - (this.lnt.length() + this.lnv);
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.lnr -= SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length();
        }
        this.lon = true;
    }

    public mbt ejc() {
        mbt mbt2 = new mbt();
        mbt2.bjcd = 1;
        mbt2.lnp = this.lnp;
        mbt2.bjce = this.lnt.ordinal();
        mbt2.lnu = this.lnu;
        mbt2.lnv = this.lnv;
        mbt2.lms = this.lms;
        mbt2.lof = this.lje.getGUID();
        mbt2.lsd = this.lsd;
        mbt2.ahhq = this.luc.size();
        mbt2.bjcf = new SFGUID[this.lud.size()];
        mbt2.bjcg = new String[this.lud.size()];
        mbt2.lom = this.lom;
        int n = 0;
        for (nhz nhz2 : this.lud) {
            mbt2.bjcf[n] = (SFGUID)nhz2.bszv;
            mbt2.bjcg[n] = (String)nhz2.bszw;
            ++n;
        }
        return mbt2;
    }

    public boolean eom() {
        if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE) {
            return false;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Starting new defence challenge for " + this.gql + "...");
        if (this.luc.isEmpty()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "start", "Cannot start defence challenge, as no attackers have been set!");
            return false;
        }
        this.lnr = this.MessageDelegator.fcs().TotalTime;
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE;
        this.lnu = this.lnt.length();
        if (this.los != this.lnt.isDefenderAllowedToBuild()) {
            this.ltt.aam(this.lms, this.lnt.isDefenderAllowedToBuild());
            this.los = this.lnt.isDefenderAllowedToBuild();
        }
        if (this.lty != this.lnt.shouldDefenderCityIgnoreMaintenance()) {
            this.ltt.aan(this.lms, this.lnt.shouldDefenderCityIgnoreMaintenance());
            this.lty = this.lnt.shouldDefenderCityIgnoreMaintenance();
        }
        this.aiu(true);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "start", "Challenge started!");
        this.aaa(0, Filters$ChallengeStatusFilters_Newest.Active);
        for (boq boq2 : this.luc.values()) {
            this.aaa(1, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Active, 0);
        }
        return true;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.lnt.isActivePhase()) {
            return;
        }
        if (this.ltz) {
            return;
        }
        this.lnu -= sFGameTime.FrameTime;
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE && this.lnu < SFClanConquestConfig.emd() && !this.lub) {
            this.eor();
            this.avv(1);
            this.lub = true;
        }
        if (this.lop && !this.lqj && this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.ltt.aal(this.lms, true);
            this.avv(0);
            this.lqj = true;
        }
        if (this.lnu <= 0.0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Current phase ended, in the defence challenge for " + this.gql + ", progressing to next phase!");
            if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE) {
                if (this.luc.isEmpty()) {
                    this.awi(5);
                    return;
                }
                this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO;
                this.lnu = this.lnt.length();
                this.luj -= SFClanConquestConfig.emk();
                if (this.los != this.lnt.isDefenderAllowedToBuild()) {
                    this.ltt.aam(this.lms, this.lnt.isDefenderAllowedToBuild());
                    this.los = this.lnt.isDefenderAllowedToBuild();
                }
                if (this.lop && !this.lqj) {
                    this.ltt.aal(this.lms, true);
                    this.lqj = true;
                }
                this.ekm();
                this.avv(0);
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Progressing to phase-two in the defence challenge for " + this.gql);
            } else if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
                this.ejg();
            }
        } else if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO && this.luj + SFClanConquestConfig.emk() < sFGameTime.TotalTime) {
            this.eou();
        }
        this.lun -= sFGameTime.FrameTime;
        if (this.lun <= 0.0) {
            this.lun = SFClanConquestConfig.emn();
            this.aiv(false);
            this.aai(null);
        }
    }

    public void aaa(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerOnlineStatusChange", "Player on-line status change notification received for player " + String.valueOf(bnv2));
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, false);
        }
    }

    public void aab(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerLeftClan", "Clan member left clan notification received for player " + String.valueOf(bnv2));
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, true, false);
        }
    }

    public void aae(bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPlayerJoinedClan", "Clan member joined clan notification received for player " + String.valueOf(bnv2));
        if (bnv2.bla()) {
            SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, false);
        }
    }

    public void amn(SFGUID sFGUID) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Peace-treaty notification received, we are now at peace with " + String.valueOf(sFGUID));
        boq boq2 = (boq)this.luc.remove(sFGUID);
        if (boq2 == null) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Clan not an attacker in this challenge!");
            return;
        }
        this.lud.add(new nhz(sFGUID, boq2.awc()));
        this.anb(boq2.eoy());
        this.ltu += boq2.eil() - boq2.eoz();
        this.aaa(boq2, -3);
        this.eov();
        if (this.luc.isEmpty()) {
            if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE || SFClanConquestConfig.enp()) {
                this.awi(5);
            } else {
                this.eos();
            }
        }
    }

    public void ehj() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyClanEmpty", "Clan disbanded notification received!");
        this.avs(1);
    }

    public void akx(SFGUID sFGUID) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyCityWon", "City won notification received!... City GUID = " + String.valueOf(sFGUID));
        bof bof2 = this.lje.eey().alz(sFGUID);
        if (bof2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "notifyCityWon", "Cannot find city information for the won city!!!");
            return;
        }
        boolean bl = false;
        for (boq boq2 : this.luc.values()) {
            bl |= boq2.ajw(bof2.dxa());
        }
        if (bl && this.lnt.isActivePhase()) {
            this.lsd += (int)bof2.ehu();
            this.avv(3);
            if (SFClanConquestConfig.enq().isPowerPointsBased() && this.lsd >= this.loj) {
                this.awi(6);
            }
        }
    }

    public void eon() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyBindStoneDead", "Bind-stone dead notification received!");
        this.avs(2);
    }

    public void ejf() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifyChallengeAborted", "Abort notification received!");
        this.eji();
    }

    public boolean aaa(double d, bnv bnv2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "notifiyTimerAlterationRequested", "Timer Alteration Request Received... Alteration = " + d);
        if (bnv2 == null) {
            if (this.lnu < 10.0) {
                return false;
            }
            double d2 = this.lnu + d;
            if (d2 < 5.0) {
                d2 = 5.0;
            }
            this.lnu = d2;
        } else {
            if (this.lnu < d) {
                return false;
            }
            this.lnu += d;
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CLAN_EXTENSION_SHARD_ACTIVATED_DEFENDER, bnv2.egq(), bnv2.egw(), new nmc(this.gql), new nmc(SFClanConquestConfig.adg(d)), new nmc(SFClanConquestConfig.adg(this.lnu)));
        }
        this.aai(bnv2);
        this.eov();
        return true;
    }

    public boolean aah(int n, boolean bl) {
        if (bl) {
            if (this.lpb != null && this.lpb.contains(n)) {
                return false;
            }
            if (this.lpb == null) {
                this.lpb = ner.rzl();
            }
            this.lpb.add(n);
            SFGUID sFGUID = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID, false, true);
        } else {
            if (this.lpb == null || !this.lpb.contains(n)) {
                return false;
            }
            this.lpb.remove(n);
            SFGUID sFGUID = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(4, sFGUID, true, true);
        }
        return true;
    }

    private void ail(boolean bl) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "endChallenge", "Performing challenge-end operations!");
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED;
        this.ltt.aam(this.lms, true);
        this.los = true;
        this.ltt.aan(this.lms, false);
        this.lty = false;
        if (this.lqj) {
            this.ltt.aal(this.lms, false);
            this.lqj = false;
        }
        this.aiu(false);
        if (!bl) {
            this.eou();
        }
        this.avv(bl ? 4 : 0);
        if (this.lje == null || this.lje.efo() == null) {
            return;
        }
        if (!this.luc.isEmpty()) {
            for (SFGUID sFGUID : this.luc.keySet()) {
                if (this.ltt.amq(sFGUID)) continue;
                this.lje.efe().aoc(sFGUID);
            }
        }
    }

    private void awi(int n) {
        float f;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeWon", "Challenge Won!... Reason = " + n);
        this.ltt.aao(this.lms, this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE);
        this.ail(true);
        this.luh = this.ltu;
        for (Iterator iterator : this.luc.values()) {
            this.luh += ((boq)((Object)iterator)).eil() - ((boq)((Object)iterator)).eoz();
        }
        float f2 = f = n == 3 ? SFClanConquestConfig.emy() : 1.0f;
        if (f > 0.0f) {
            this.lje.acc(SFResourceConstants.ukv, (int)((float)this.luh * f));
        }
        this.awj(n);
        if (!this.luc.isEmpty()) {
            for (boq boq2 : this.luc.values()) {
                this.aaa(4, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Lost, 0);
            }
        }
        this.aaa(6, Filters$ChallengeStatusFilters_Newest.Won);
        if (!this.luc.isEmpty()) {
            for (boq boq2 : this.luc.values()) {
                this.aaz(this.GUID, n);
            }
        }
    }

    private void avs(int n) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeLost", "Challenge lost!... Reason = " + n);
        this.eou();
        this.lui = n;
    }

    private void aaa(int n, boq boq2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeLost", "Challenge lost!... Reason = " + n + ", Winner = " + String.valueOf(boq2));
        this.ail(true);
        this.aaz(boq2.eoy(), n);
        this.aab(boq2);
        this.aaa(6, n == 1 ? Filters$ChallengeStatusFilters_Newest.ClanDisbanded : Filters$ChallengeStatusFilters_Newest.Lost);
        this.aad(boq2.auz(), boq2.awc(), n == 1);
        this.ltz = true;
        this.aaa(boq2.auz(), boq2.awc(), boq2.eox(), this.kvk);
    }

    private void ejg() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeTimedOut", "Challenge timed-out!");
        if (SFClanConquestConfig.enm()) {
            this.awi(3);
        } else {
            this.ejh();
        }
    }

    private void ejh() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeDraw", "Challenge drawn!");
        this.ltt.aao(this.lms, true);
        this.ail(false);
        this.ejt();
        this.aaa(6, Filters$ChallengeStatusFilters_Newest.Drew);
    }

    private void eji() {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleChallengeAbort", "Challenge aborted!");
        this.ail(true);
        if (!this.luc.isEmpty()) {
            for (boq boq2 : this.luc.values()) {
                this.aaa(4, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Aborted, 0);
            }
        }
        this.aaz(this.GUID, 7);
        this.ejv();
        this.aaa(6, Filters$ChallengeStatusFilters_Newest.Aborted);
    }

    private void eoo() {
        int n = 0;
        this.lue = new boq[this.luc.size()];
        this.luh = this.ltu;
        this.luf = 0.0f;
        for (boq boq2 : this.luc.values()) {
            this.luh += boq2.eil() - boq2.eoz();
            this.luf += (float)boq2.getScore();
            this.lue[n++] = boq2;
        }
        int n2 = this.lue.length - 1;
        boolean bl = false;
        while (!bl) {
            bl = true;
            for (int i = 0; i < n2; ++i) {
                if (this.lue[i].getScore() >= this.lue[i + 1].getScore()) continue;
                boq boq3 = this.lue[i];
                this.lue[i] = this.lue[i + 1];
                this.lue[i + 1] = boq3;
                bl = false;
            }
            --n2;
        }
    }

    private boq eop() {
        if (this.lue == null || this.lue.length == 0) {
            return null;
        }
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        while (n3 < this.lue.length && this.lue[n3].getScore() >= n2) {
            n2 = this.lue[n3].getScore();
            n = n3++;
        }
        this.lug = 0;
        if (n > 0) {
            this.lug = (int)(niu.six().siy() * (float)n);
        }
        if (this.lug < 0) {
            this.lug = 0;
        } else if (this.lug >= this.lue.length) {
            this.lug = this.lue.length - 1;
        }
        return this.lue[this.lug];
    }

    private int aaa(boq boq2, boolean bl) {
        if (SFClanConquestConfig.enb().isWinnerTakesAll()) {
            return bl ? this.luh : 0;
        }
        if (SFClanConquestConfig.enb().isEvenSplit()) {
            int n = this.lue.length;
            if (!SFClanConquestConfig.enb().doesCityWinnerGetAShare() && n > 1) {
                return bl ? 0 : this.luh / --n;
            }
            return this.luh / n;
        }
        if (SFClanConquestConfig.enb().isSlidingScale()) {
            if (!SFClanConquestConfig.enb().doesCityWinnerGetAShare() && this.lue.length > 1) {
                float f = this.luf - (float)this.lue[this.lug].getScore();
                return bl ? 0 : (int)((float)this.luh * ((float)boq2.getScore() / f));
            }
            return (int)((float)this.luh * ((float)boq2.getScore() / this.luf));
        }
        if (SFClanConquestConfig.enb() == SFClanConquestConfig$SFClanConquestWagerDivision.THE_BIG_GEORGE_SPLIT) {
            if (this.lue.length == 1) {
                return this.luh;
            }
            SFClanConquestConfig$SFClanConquestWagerDivision sFClanConquestConfig$SFClanConquestWagerDivision = SFClanConquestConfig.enb();
            int n = 0;
            n += bl ? (int)((float)this.luh * sFClanConquestConfig$SFClanConquestWagerDivision.getCityWinnerPercentage()) : 0;
            n += bl ? 0 : (int)((float)this.luh * sFClanConquestConfig$SFClanConquestWagerDivision.getAllWinnersPercentage() / (float)(this.luc.size() - 1));
            return n += (int)((float)this.luh * sFClanConquestConfig$SFClanConquestWagerDivision.getAllDamagersPercentage() * ((float)boq2.getScore() / this.luf));
        }
        return 0;
    }

    private void ajt(String string) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(this.lje.awc());
        nmc nmc4 = new nmc(this.gql);
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE) {
            nmc nmc5 = new nmc(SFClanConquestConfig.adg(SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length()));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED_NEW_DEFENDER, nmc2, nmc4, nmc5);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED_JOINED_DEFENDER, nmc2, nmc4);
        }
    }

    private void aaw(String string, String string2) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(string2);
        nmc nmc4 = new nmc(this.gql);
        this.lje.aad(this.lub ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACED_VULNERABLE_DEFENDER : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACED_DEFENDER, nmc2, nmc3, nmc4);
    }

    private void aai(String string, int n) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(Integer.toString(n));
        nmc nmc4 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_PLACEMENT_END_DEFENDER_COUNTS, nmc2, nmc3, nmc4);
    }

    private void aju(String string) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(this.gql);
        int n = this.eok();
        nmc nmc4 = new nmc(Integer.toString(n));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGE_STONE_LOST_DEFENDER_COUNTS, nmc2, nmc3, nmc4);
    }

    private void eoq() {
        int n = this.ltt.ace(this.lok, this.lom) - (this.lom - this.lol);
        if (n > 0) {
            nmc nmc2 = new nmc(Integer.toString(this.lol));
            nmc nmc3 = new nmc(this.gql);
            nmc nmc4 = new nmc(Integer.toString(n));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_INITIAL_MESSAGE_COUNTS, nmc2, nmc3, nmc4);
        }
    }

    private void ejq() {
        nmc nmc2 = new nmc(this.gql);
        int n = this.ltt.ace(this.lok, this.lom) - (this.lom - this.lol);
        if (n > 0) {
            nmc nmc3 = new nmc(Integer.toString(n));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_NOT_ENOUGH_COUNTS, nmc2, nmc3);
        } else {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lop ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_MORE_THAN_ENOUGH : SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_WALLS_DESTROYED_ENOUGH;
            this.lop = true;
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2);
        }
    }

    private void eor() {
        nmc nmc2 = new nmc(this.gql);
        for (boq boq2 : this.luc.values()) {
            int n = boq2.epf();
            int n2 = boq2.epb();
            nmc nmc3 = new nmc(Integer.toString(n2));
            nmc nmc4 = new nmc(boq2.awc());
            nmc nmc5 = new nmc(Integer.toString(n));
            if (SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable() && n2 > 0) {
                if (n == 0) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_CITIES_VULNERABLE_DEFENDER_COUNTS, nmc3, nmc4);
                    continue;
                }
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_SIEGE_STONES_AND_CITIES_VULNERABLE_DEFENDER_COUNTS, nmc5, nmc4, nmc2, nmc3);
                continue;
            }
            if (n <= 0) continue;
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_SIEGE_STONES_VULNERABLE_DEFENDER_COUNTS, nmc5, nmc4, nmc2);
        }
    }

    private void ekm() {
        nmc nmc2 = new nmc(this.gql);
        if (this.lqj) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_VULNERABLE_DEFENDER, nmc2);
        } else {
            int n = this.ltt.ace(this.lok, this.lom) - (this.lom - this.lol);
            nmc nmc3 = new nmc(Integer.toString(n));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_CITY_VULNERABLE_WALLS_STANDING_DEFENDER_COUNTS, nmc2, nmc3);
        }
    }

    private void aaa(boq boq2, int n) {
        nmc nmc2 = new nmc(boq2.awc());
        nmc nmc3 = new nmc(this.gql);
        nmc nmc4 = new nmc(this.lje.awc());
        switch (n) {
            case -1: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NOT_ENOUGH_SIEGE_STONES_PLACED_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NOT_ENOUGH_SIEGE_STONES_PLACED_GLOBAL, nmc2, nmc3);
                break;
            }
            case -2: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_CLAN_DISBANDED_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_CLAN_DISBANDED_GLOBAL, nmc2, nmc3);
                break;
            }
            case -3: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_PEACE_TREATY_NEGOTIATED_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_PEACE_TREATY_NEGOTIATED_GLOBAL, nmc2, nmc4, nmc3);
                break;
            }
            case -4: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_CITIES_REMAINING_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_CITIES_REMAINING_GLOBAL, nmc2, nmc3);
                break;
            }
            case -5: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_SIEGE_STONES_REMAINING_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_NO_SIEGE_STONES_REMAINING_GLOBAL, nmc2, nmc3);
                break;
            }
            case -6: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_ABORTED_BY_ADMIN_CLAN, nmc2, nmc3);
                break;
            }
            case -8: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_CLAN_SIZE_TOO_LOW_DEFENDER, nmc2, nmc3);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_ATTACKER_CLAN_SIZE_TOO_LOW_GLOBAL, nmc2, nmc3);
            }
        }
    }

    private void awj(int n) {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(this.lje.awc());
        nmc nmc4 = new nmc(Integer.toString(this.luh));
        switch (n) {
            case 5: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_NO_MORE_ATTACKERS_DEFENDER, nmc2, nmc4);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_NO_MORE_ATTACKERS_GLOBAL, nmc3, nmc2);
                break;
            }
            case 3: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DEFENDER_WIN_DEFENDER, nmc2, nmc4);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DEFENDER_WIN_GLOBAL, nmc2, nmc3);
                break;
            }
            case 6: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_ENOUGH_POWER_POINTS_GATHERED_DEFENDER, nmc2);
                this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_ENOUGH_POWER_POINTS_GATHERED_GLOBAL, nmc3, nmc2);
            }
        }
    }

    private void eos() {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(this.lje.awc());
        nmc nmc4 = new nmc(SFClanConquestConfig.adg(this.lnu));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_NO_MORE_ATTACKERS_BUT_WAITING_FOR_TIME_OUT_DEFENDER, nmc2, nmc4);
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_NO_MORE_ATTACKERS_BUT_WAITING_FOR_TIME_OUT_GLOBAL, nmc3, nmc2, nmc4);
    }

    private void aac(String string, int n, int n2) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(this.gql);
        nmc nmc4 = new nmc(Integer.toString(n));
        nmc nmc5 = new nmc(Integer.toString(n2));
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_WAGER_CUT_RECEIVED_FOR_DESTROYING_SIEGE_STONE_DEFENDER, nmc2, nmc3, nmc5, nmc4);
    }

    private void aab(boq boq2) {
        nmc nmc2 = new nmc(boq2.awc());
        nmc nmc3 = new nmc(this.gql);
        nmc nmc4 = new nmc(this.lje.awc());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CITY_LOST_DEFENDER, nmc3, nmc2);
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CITY_LOST_GLOBAL, nmc4, nmc3, nmc2);
    }

    private void ejt() {
        nmc nmc2 = new nmc(this.gql);
        nmc nmc3 = new nmc(this.lje.awc());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DRAW_DEFENDER, nmc2);
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_FOR_DEFENDER_CHALLENGE_TIMED_OUT_DRAW_GLOBAL, nmc2, nmc3);
    }

    private void ejv() {
        nmc nmc2 = new nmc(this.gql);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_END_ABORTED_BY_ADMIN_CITY, nmc2);
    }

    private bon ejw() {
        Object object2;
        bon bon2 = new bon();
        bon2.avy(this.lnp);
        bon2.ajs(this.lje.awc());
        bon2.awa(this.lsd);
        bon2.setType(1);
        bon2.avz(this.lnt.ordinal());
        bon2.ade(this.MessageDelegator.fcs().TotalTime - (this.lnt.length() - this.lnu));
        bon2.add(this.lnt.length() + this.lnv);
        bon2.aev(this.gql);
        bon2.abs(this.gqn);
        bon2.afy(this.lse);
        bon2.afz(this.lsf);
        bon2.aaa(this.kvk);
        bon2.avn(this.lol);
        bon2.awb(this.lom - this.ltt.ace(this.lok, this.lom));
        int n = 0;
        int n2 = 0;
        for (Object object2 : this.luc.values()) {
            n += ((boq)object2).epb();
            n2 += ((boq)object2).epf();
        }
        String[] stringArray = new String[this.luc.size()];
        object2 = new float[this.luc.size()];
        String[] stringArray2 = new String[n];
        SFVector3[] sFVector3Array = new SFVector3[n];
        int[] nArray = new int[n];
        int[] nArray2 = new int[n2];
        SFVector3[] sFVector3Array2 = new SFVector3[n2];
        String[] stringArray3 = new String[n2];
        int[] nArray3 = new int[n2];
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (boq boq2 : this.luc.values()) {
            stringArray[n3] = boq2.awc();
            object2[n3] = (float)boq2.getScore();
            for (int i = 0; i < boq2.epb(); ++i) {
                stringArray2[n4] = boq2.epc()[i];
                sFVector3Array[n4] = boq2.epd()[i];
                nArray[n4] = boq2.epe()[i];
                ++n4;
            }
            for (Object object3 : boq2.eph()) {
                nArray2[n5] = ((bor)object3).getResourceType();
                sFVector3Array2[n5] = ((bor)object3).getPosition();
                stringArray3[n5] = ((bor)object3).getName();
                nArray3[n5] = n3;
                ++n5;
            }
            ++n3;
        }
        bon2.aag(stringArray);
        bon2.aaa((float[])object2);
        bon2.aah(stringArray2);
        bon2.aab(sFVector3Array);
        bon2.aat(nArray);
        bon2.aau(nArray2);
        bon2.aac(sFVector3Array2);
        bon2.aai(stringArray3);
        bon2.aav(nArray3);
        String[] stringArray4 = new String[this.lud.size()];
        int n6 = 0;
        for (Object object3 : this.lud) {
            stringArray4[n6++] = (String)((nhz)object3).bszw;
        }
        bon2.aaj(stringArray4);
        boolean bl = this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO || this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE && this.lnu <= SFClanConquestConfig.emd();
        bon2.ait(SFClanConquestConfig.enq().attackersCitiesBecomeVulnerable() && bl);
        boolean bl2 = SFClanConquestConfig.enx() ? bl && this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE : bl;
        bon2.air(bl2);
        return bon2;
    }

    private void aiu(boolean bl) {
        assert (this.lms != null);
        ffi ffi2 = (ffi)this.MessageDelegator.aap(19984, this.GUID, this.lms);
        ffi2.ahde = bl;
        ffi2.ahdd = SFResourceConstants.uxz;
        ffi2.acom = true;
        this.MessageDelegator.abd(ffi2);
    }

    private void eot() {
        for (boq boq2 : this.luc.values()) {
            ffk ffk2 = (ffk)this.MessageDelegator.aap(19980, this.GUID, boq2.eoy());
            ffk2.ahdg = this.lok;
            ffk2.ahdh = this.lol;
            ffk2.acom = true;
            this.MessageDelegator.abd(ffk2);
        }
    }

    private void amv(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityResetMessage", "Sending city reset message to " + String.valueOf(sFGUID));
        exc exc2 = (exc)this.MessageDelegator.aap(18724, this.GUID, sFGUID);
        exc2.acom = true;
        exc2.esz = this.lje.getGUID();
        this.MessageDelegator.abd(exc2);
    }

    private void aaz(SFGUID sFGUID, int n) {
        if (n < 0) {
            return;
        }
        for (boq boq2 : this.luc.values()) {
            boolean bl = boq2.eoy().equals(sFGUID);
            int n2 = n == 7 ? 0 : this.aaa(boq2, bl);
            ffr ffr2 = (ffr)this.MessageDelegator.aap(19999, this.GUID, boq2.eoy());
            ffr2.cmh(n);
            ffr2.awm(bl);
            ffr2.cmi(n2);
            ffr2.acom = true;
            this.MessageDelegator.abd(ffr2);
            if (!sFGUID.equals(this.GUID)) {
                this.aaa(5, boq2, n == 1 ? Filters$ChallengeStatusFilters_Newest.ClanDisbanded : Filters$ChallengeStatusFilters_Newest.Lost, bl ? Filters$ChallengeStatusFilters_Newest.WonCity : Filters$ChallengeStatusFilters_Newest.Won, n2);
            }
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestChallengeEndedMessage", "Sent challenge ended message to attacker's (" + boq2.awc() + ") attack challenge!... Reason = " + n);
        }
    }

    private void anb(SFGUID sFGUID) {
        assert (sFGUID != null);
        ffr ffr2 = (ffr)this.MessageDelegator.aap(19999, this.GUID, sFGUID);
        ffr2.cmh(4);
        ffr2.awm(false);
        ffr2.cmi(0);
        ffr2.acom = true;
        this.MessageDelegator.abd(ffr2);
    }

    private void aad(SFGUID sFGUID, String string, boolean bl) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.GUID, this.lms);
        ewc2.avz(bl);
        ewc2.awa(true);
        ewc2.ahy(false);
        ewc2.ahp(sFGUID);
        ewc2.acy(string);
        ewc2.acom = true;
        this.MessageDelegator.abd(ewc2);
    }

    private void anc(SFGUID sFGUID) {
        ++this.ltv;
        ffl ffl2 = (ffl)this.MessageDelegator.aap(19994, this.GUID, sFGUID);
        ffl2.cme(1);
        ffl2.als(this.lms);
        ffl2.acom = true;
        this.MessageDelegator.abd(ffl2);
    }

    private void eou() {
        fly fly2 = (fly)this.MessageDelegator.aap(12549, this.GUID, this.lms);
        fly2.awu(this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED);
        fly2.arp(SFClanConquestConfig.enr());
        fly2.acom = true;
        this.MessageDelegator.abd(fly2);
        this.luk = true;
    }

    private void aiv(boolean bl) {
        boq boq2 = this.eop();
        if (this.isActive()) {
            for (boq boq3 : this.luc.values()) {
                fhm fhm2 = (fhm)this.MessageDelegator.aap(20005, this.GUID, boq3.eoy());
                fhm2.cmz(this.luc.size() + (bl ? 1 : 0));
                fhm2.cna(boq3.getScore());
                fhm2.cnb(boq2 == null ? 0 : boq2.getScore());
                fhm2.avh(boq2 == null ? null : boq2.awc());
                fhm2.arn(this.lse);
                fhm2.aro(this.lsf);
                this.MessageDelegator.abd(fhm2);
            }
        }
    }

    private void aaa(SFGUID sFGUID, int n, String string) {
        fgh fgh2 = (fgh)this.MessageDelegator.aap(20007, this.GUID, sFGUID);
        fgh2.cms(n);
        fgh2.ave(string);
        this.MessageDelegator.abd(fgh2);
    }

    private void aba(SFGUID sFGUID, int n) {
        fhn fhn2 = (fhn)this.MessageDelegator.aap(20008, this.GUID, sFGUID);
        fhn2.awk(n);
        this.MessageDelegator.abd(fhn2);
    }

    private void aaa(int n, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        gte gte2 = (gte)this.MessageDelegator.aap(3605, this.GUID, net.bpgk);
        this.aaa(n, gte2, filters$ChallengeStatusFilters_Newest);
        this.MessageDelegator.abd(gte2);
    }

    private void aaa(int n, gte gte2, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        gte2.ckf(n);
        gte2.avj(this.lnp);
        gte2.amk(this.lje.getGUID());
        gte2.ajr(this.lje.awc());
        gte2.bgz(this.lms);
        gte2.awj(this.gql);
        gte2.aab(this.lul == null ? null : this.lul.lbp());
        gte2.aac(this.lul == null ? null : this.lul.lbo());
        gte2.aab(filters$ChallengeStatusFilters_Newest);
    }

    private void aaa(int n, boq boq2, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest2, int n2) {
        gte gte2 = (gte)this.MessageDelegator.aap(3605, this.GUID, net.bpgk);
        this.aaa(n, gte2, filters$ChallengeStatusFilters_Newest);
        gte2.aaa(this.aaa(boq2, filters$ChallengeStatusFilters_Newest2, n2));
        this.MessageDelegator.abd(gte2);
    }

    private gtc aaa(boq boq2, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest, int n) {
        gtc gtc2 = new gtc();
        gtc2.cmo(boq2.eox());
        gtc2.bgu(boq2.auz());
        gtc2.awe(boq2.awc());
        gtc2.biw(boq2.eim());
        gtc2.awf(boq2.ein() + " " + boq2.eio());
        gtc2.avr(boq2.eja());
        gtc2.avk(boq2.eil());
        gtc2.cmi(n);
        gtc2.aaa(filters$ChallengeStatusFilters_Newest);
        return gtc2;
    }

    private void aaa(int n, boq boq2, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest2, int n2, bor bor2, SFGUID sFGUID, String string, int n3) {
        gtd gtd2 = new gtd();
        gtd2.ctq(bor2.getResourceType());
        gtd2.ahm(bor2.getPosition());
        gtd2.awg(bor2.getName());
        gtd2.bix(bor2.epi());
        gtd2.awh(bor2.epj());
        gtd2.biy(sFGUID);
        gtd2.awi(string);
        gtd2.ctr(n3);
        gte gte2 = (gte)this.MessageDelegator.aap(3605, this.GUID, net.bpgk);
        this.aaa(n, gte2, filters$ChallengeStatusFilters_Newest);
        gte2.aaa(this.aaa(boq2, filters$ChallengeStatusFilters_Newest2, n2));
        gte2.aaa(gtd2);
        this.MessageDelegator.abd(gte2);
    }

    private void aaa(SFGUID sFGUID, String string, int n, SFCityType sFCityType) {
        gtf gtf2 = (gtf)this.MessageDelegator.aap(3601, this.GUID, net.bpgk);
        gtf2.ahev = sFGUID;
        gtf2.ahew = string;
        gtf2.ldq = n;
        gtf2.eer = this.lms;
        gtf2.ahx = this.gql;
        gtf2.ajvb = Filters$CityHamletStatusFilters.TakenOver.ordinal();
        gtf2.ObjectType = sFCityType.ordinal();
        gtf2.ajvc = true;
        this.MessageDelegator.abd(gtf2);
    }

    public void eov() {
        this.avv(0);
    }

    private void avv(int n) {
        if (this.luk) {
            if (this.lum == null) {
                this.lum = ner.rzl();
            }
            this.lum.add(new nlc(n, null, Boolean.FALSE));
        } else {
            fgd fgd2 = (fgd)this.MessageDelegator.aap(20000, this.GUID, net.bper);
            fgd2.chy(n);
            fgd2.aac(this.ejw());
            fgd2.acom = true;
            this.lje.aam(fgd2);
            if (this.lpb != null && !this.lpb.isEmpty()) {
                for (Integer n2 : this.lpb) {
                    SFGUID sFGUID = new SFGUID(n2, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
                    fgd fgd3 = (fgd)fgd2.clone();
                    fgd3.bfa(sFGUID);
                    fgd3.awp(true);
                    fgd3.bhb(this.lje.getGUID());
                    fgd3.avd(this.lje.awc());
                    this.MessageDelegator.abd(fgd3);
                }
            }
        }
    }

    private void aaa(int n, SFGUID sFGUID, boolean bl, boolean bl2) {
        if (this.luk) {
            if (this.lum == null) {
                this.lum = ner.rzl();
            }
            this.lum.add(new nlc(n, sFGUID, bl));
        } else {
            bon bon2 = this.ejw();
            if (bl) {
                bon2.avz(SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED.ordinal());
            }
            fgd fgd2 = (fgd)this.MessageDelegator.aap(20000, this.GUID, sFGUID);
            fgd2.chy(n);
            fgd2.aac(bon2);
            fgd2.acom = true;
            if (bl2) {
                fgd2.awp(true);
                fgd2.bhb(this.lje.getGUID());
                fgd2.avd(this.lje.awc());
            }
            this.MessageDelegator.abd(fgd2);
        }
    }

    private void aab(fhj fhj2) {
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.GUID, fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.ahko = true;
        fhk2.ahkp = false;
        this.MessageDelegator.abd(fhk2);
    }

    private void aaa(fhj fhj2, double d) {
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.GUID, fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.ahko = true;
        fhk2.ahkp = true;
        fhk2.ahkq = d;
        fhk2.ahkr = this.lnu;
        this.MessageDelegator.abd(fhk2);
    }

    private void aai(bnv bnv2) {
        double d = this.MessageDelegator.fcs().TotalTime;
        for (boq boq2 : this.luc.values()) {
            fgb fgb2 = (fgb)this.MessageDelegator.aap(20017, this.GUID, boq2.eoy());
            fgb2.agm(this.lnu);
            fgb2.agn(d);
            fgb2.avc(bnv2 == null ? null : bnv2.egp().getAccessLevelName() + " " + bnv2.egt());
            this.MessageDelegator.abd(fgb2);
        }
    }

    private void aaa(ffu ffu2) {
        ffw ffw2 = (ffw)this.MessageDelegator.aap(20002, this.GUID, ffu2.aej());
        this.MessageDelegator.aab(ffu2, ffw2);
        ffw2.acy(this.lje.awc());
        ffw2.avi(this.lnp);
        ffw2.aev(this.gql);
        ffw2.abs(this.gqn);
        ffw2.abo(this.gqo);
        ffw2.avm(this.loj);
        ffw2.aaa(this.kvk);
        this.MessageDelegator.abd(ffw2);
    }

    private void eow() {
        for (boq boq2 : this.luc.values()) {
            ffs ffs2 = (ffs)this.MessageDelegator.aap(20003, this.GUID, boq2.eoy());
            ffs2.avq(this.luc.size());
            this.MessageDelegator.abd(ffs2);
        }
    }

    public void aai(int n, SFGUID sFGUID) {
        if (this.lje.akm(sFGUID)) {
            SFGUID sFGUID2 = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
            this.aaa(0, sFGUID2, false, false);
            return;
        }
        if (this.lpb != null && !this.lpb.isEmpty()) {
            for (Integer n2 : this.lpb) {
                if (n2 != n) continue;
                SFGUID sFGUID3 = new SFGUID(n, net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
                this.aaa(0, sFGUID3, false, true);
                break;
            }
        }
    }

    private void aaa(fhb fhb2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneNotificationMessage", "Siege-stone notification message received from " + String.valueOf(fhb2.aej()));
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneNotificationMessage", "Challenge is not in an active phase!");
            return;
        }
        boq boq2 = this.amz(fhb2.aej());
        if (boq2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneNotificationMessage", "No matching attacker found for received siege-stone notification message!... Message = " + fhb2.toString());
            return;
        }
        bor bor2 = boq2.aab(fhb2);
        this.aaa(2, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Active, 0, bor2, null, null, 0);
        this.aaw(boq2.awc(), SFResourceConstants.brt(fhb2.kzr()));
        this.avv(2);
    }

    private void aaa(fhg fhg2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneRegisterMessage", "Siege-stone register message received from " + String.valueOf(fhg2.aej()));
        if (!this.lnt.isActivePhase() && !this.lon) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneRegisterMessage", "Challenge is not in an active phase or restoring from persistence!");
            return;
        }
        boq boq2 = this.amz(fhg2.aej());
        if (boq2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneRegisterMessage", "No matching attacker found for received siege-stone register message!... Message = " + fhg2.toString());
            return;
        }
        boq2.aaa(fhg2);
        if (this.lon) {
            this.ltx -= fhg2.ahkd.length;
            if (this.ltx <= 0 && this.ltw <= 0) {
                this.ltt.aam(this.lms, this.lnt.isDefenderAllowedToBuild());
                this.eow();
                this.aiu(true);
                this.lon = false;
                this.ltt.aaa(this);
            }
        } else {
            this.aai(boq2.awc(), boq2.epf());
            this.avv(2);
        }
    }

    private void aaa(fha fha2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneDeadMessage", "Siege-stone dead message received from " + String.valueOf(fha2.aej()));
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneDeadMessage", "Challenge is not in an active phase!");
            return;
        }
        boq boq2 = this.amz(fha2.aej());
        if (boq2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneDeadMessage", "No matching attacker found for received siege-stone dead message!... Message = " + fha2.toString());
            return;
        }
        int n = 0;
        SFGUID sFGUID = this.lje.getGUID();
        String string = this.lje.awc();
        if (SFClanConquestConfig.emz() > 0.0f) {
            int n2 = (int)((float)boq2.eil() * SFClanConquestConfig.emz() + 0.5f);
            int n3 = (int)((float)n2 / (float)boq2.epg() + 0.5f);
            if (boq2.eil() - boq2.eoz() > n3) {
                if (n3 > 0) {
                    if (fha2.ahjj == null) {
                        boq2.awk(boq2.eoz() + n3);
                        this.lje.acc(SFResourceConstants.ukv, n3);
                        n = n3;
                        sFGUID = this.lje.getGUID();
                        string = this.lje.awc();
                        this.aac(boq2.awc(), boq2.eil(), n3);
                    } else {
                        int n4;
                        int n5 = 0;
                        for (n4 = 0; n4 < fha2.ahjj.length; ++n4) {
                            if (fha2.ahjj[n4].getGUID().equals(this.lje.getGUID())) {
                                ++n5;
                                continue;
                            }
                            boq boq3 = (boq)this.luc.get(fha2.ahjj[n4].getGUID());
                            if (boq3 == null || boq3.auz().equals(boq2.auz())) continue;
                            ++n5;
                        }
                        if (n5 > 0) {
                            n4 = 0;
                            int n6 = 0;
                            int n7 = -1;
                            int n8 = 0;
                            bsu[] bsuArray = new bsu[n5];
                            for (int i = 0; i < fha2.ahjj.length; ++i) {
                                if (fha2.ahjj[i].getGUID().equals(this.lje.getGUID())) {
                                    n7 = n4;
                                    bsuArray[n4++] = fha2.ahjj[i];
                                    continue;
                                }
                                boq boq4 = (boq)this.luc.get(fha2.ahjj[i].getGUID());
                                if (boq4 == null || boq4.auz().equals(boq2.auz())) continue;
                                bsuArray[n4++] = fha2.ahjj[i];
                            }
                            float f = bsuArray[0].eyh();
                            int n9 = 1;
                            while (n9 < bsuArray.length && bsuArray[n9].eyh() >= f) {
                                n6 = n9++;
                            }
                            if (n6 > 0) {
                                n9 = -1;
                                for (int i = 0; i < bsuArray.length; ++i) {
                                    if (!bsuArray[i].eyi()) continue;
                                    n9 = i;
                                    break;
                                }
                                n8 = n9 >= 0 ? n9 : (int)(niu.six().siy() * (float)n6);
                            }
                            if (n8 == n7) {
                                boq2.awk(boq2.eoz() + n3);
                                this.lje.acc(SFResourceConstants.ukv, n3);
                                n = n3;
                                sFGUID = this.lje.getGUID();
                                string = this.lje.awc();
                                this.aac(boq2.awc(), boq2.eil(), n3);
                            } else {
                                if (n8 < 0) {
                                    n8 = 0;
                                } else if (n8 >= bsuArray.length) {
                                    n8 = bsuArray.length - 1;
                                }
                                n = n3;
                                sFGUID = ((boq)this.luc.get(bsuArray[n8].getGUID())).auz();
                                string = ((boq)this.luc.get(bsuArray[n8].getGUID())).awc();
                                boq2.awk(boq2.eoz() + n3);
                                this.aaa(((boq)this.luc.get(bsuArray[n8].getGUID())).eoy(), n3, boq2.awc());
                            }
                        } else if (SFClanConquestConfig.end()) {
                            boq2.awk(boq2.eoz() + n3);
                        }
                    }
                    this.aba(boq2.eoy(), n3);
                }
            } else {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStoneDeadMessage", "Wager already lost, not enough wager remains to pay out for siege-stone destruction... Attackers MUST have built more stones after the fist payout!!!");
            }
        }
        bor bor2 = boq2.aab(fha2);
        this.aaa(3, boq2, Filters$ChallengeStatusFilters_Newest.Active, Filters$ChallengeStatusFilters_Newest.Active, 0, bor2, sFGUID, string, n);
        this.aju(boq2.awc());
        this.avv(2);
    }

    private void aaa(ffj ffj2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureDestructionSensorResponseMessage", "City-structure destruction sensor response message received from " + String.valueOf(ffj2.aej()));
        if (!this.lnt.isActivePhase()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureDestructionSensorResponseMessage", "Challenge is not in an active phase!");
            return;
        }
        this.lok = ffj2.ahdg;
        this.lol = ffj2.ahdh;
        if (this.lol > this.lom) {
            this.lom = this.lol;
        }
        if (this.lok > 0) {
            this.eot();
            if (this.lua) {
                this.ejq();
            } else {
                this.lop = this.ltt.ace(this.lok, this.lom) - (this.lom - this.lol) <= 0;
                this.eoq();
                this.lua = true;
            }
            this.avv(3);
        } else {
            this.lop = true;
        }
    }

    private void aaa(ewd ewd2) {
        if (!ewd2.kqb()) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleCityTakeOverResponseMessage", "WTF!!!... Something has gone VERY wrong, the challenge has been lost, but the city take-over has failed!!!!!!!!");
            assert (false);
        }
    }

    private void aaa(ffr ffr2) {
        if (!ffr2.kxm()) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Message received from an invalid sender!");
            assert (false);
            return;
        }
        switch (ffr2.kxj()) {
            case -8: 
            case -6: 
            case -5: 
            case -4: 
            case -3: 
            case -2: 
            case -1: {
                boq boq2 = this.amz(ffr2.aej());
                if (boq2 == null) {
                    SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Message received from attacker that is not in the active challenge!!!");
                    assert (false);
                    return;
                }
                this.luc.remove(boq2.auz());
                this.lud.add(new nhz(boq2.auz(), boq2.awc()));
                Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest = Filters$ChallengeStatusFilters_Newest.Lost;
                switch (ffr2.kxj()) {
                    case -2: {
                        filters$ChallengeStatusFilters_Newest = Filters$ChallengeStatusFilters_Newest.ClanDisbanded;
                        break;
                    }
                    case -3: {
                        filters$ChallengeStatusFilters_Newest = Filters$ChallengeStatusFilters_Newest.PeaceTreaty;
                        break;
                    }
                    case -6: {
                        filters$ChallengeStatusFilters_Newest = Filters$ChallengeStatusFilters_Newest.Aborted;
                    }
                }
                this.aaa(4, boq2, Filters$ChallengeStatusFilters_Newest.Active, filters$ChallengeStatusFilters_Newest, 0);
                if (!this.ltt.amq(boq2.auz())) {
                    this.lje.efe().aoc(boq2.auz());
                }
                if (ffr2.kxj() != -6) {
                    this.ltu += boq2.eil() - boq2.eoz();
                }
                this.aaa(boq2, ffr2.kxj());
                this.eov();
                this.aiv(false);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Unhandled reason received!!!... Reason = " + ffr2.kxj());
                assert (false);
                return;
            }
        }
        if (this.luc.isEmpty()) {
            if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE || SFClanConquestConfig.enp()) {
                this.awi(5);
            } else {
                this.eos();
            }
        }
    }

    private void aaa(flz flz2) {
        this.luj = this.MessageDelegator.fcs().TotalTime;
        this.luk = false;
        this.lul = flz2;
        this.lse = flz2.cto();
        this.lsf = flz2.lbn();
        for (bsu bsu2 : flz2.lbp()) {
            boq boq2 = (boq)this.luc.get(bsu2.getGUID());
            if (boq2 == null) continue;
            boq2.alx((int)(bsu2.eyh() * (float)SFClanConquestConfig.ens() + (float)(bsu2.eyi() ? SFClanConquestConfig.enu() : 0)));
        }
        this.eoo();
        if (this.lui >= 0 && !this.ltz) {
            boq boq3 = this.eop();
            if (boq3 == null) {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleChallengeLost", "WTF!!!... Challenge lost, but no winner can be found!!!... Figuring Out What To Do...");
                if (this.lui == 1) {
                    SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleChallengeLost", "FFS!!!... Owner clan has disbanded, aborting challenge is not enough!!!... Resetting City to Neutral First!!!");
                    this.amv(this.lms);
                    this.eji();
                } else {
                    SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleChallengeList", "Owner clan still exists, aborting challenge!");
                    this.eji();
                }
                return;
            }
            this.aaa(this.lui, boq3);
        } else {
            this.aiv(false);
            if (this.lum == null || this.lum.isEmpty()) {
                this.eov();
            }
        }
        if (this.lum != null && !this.lum.isEmpty()) {
            for (nlc nlc2 : this.lum) {
                if (nlc2.bszw == null) {
                    this.avv((Integer)nlc2.bszv);
                    continue;
                }
                this.aaa((Integer)nlc2.bszv, (SFGUID)nlc2.bszw, (Boolean)nlc2.bszx, this.lpb == null ? false : this.lpb.contains(((SFGUID)nlc2.bszw).getNodeID()));
            }
            this.lum.clear();
        }
    }

    private void aaa(ffl ffl2) {
        boq boq2 = this.amz(ffl2.aej());
        if (boq2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeEndedMessage", "Message received from attacker that is not in the active challenge!!!");
            assert (false);
            return;
        }
        this.luc.remove(boq2.auz());
        this.lud.add(new nhz(boq2.auz(), boq2.awc()));
        if (!this.ltt.amq(boq2.auz())) {
            this.lje.efe().aoc(boq2.auz());
        }
        if (this.luc.isEmpty()) {
            if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE || SFClanConquestConfig.enp()) {
                this.awi(5);
            } else {
                this.eos();
            }
        }
    }

    private void aaa(ffn ffn2) {
        --this.ltv;
        if (this.ltv <= 0) {
            this.luc.clear();
            this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 12549: 
            case 18696: 
            case 19984: {
                if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED) {
                    this.eji();
                    break;
                }
                this.luk = false;
                if (this.lum != null && !this.lum.isEmpty()) {
                    this.lum.clear();
                }
                this.avv(4);
                break;
            }
            case 19980: {
                boq boq2 = this.amz(gxy2.akcl);
                if (boq2 == null) break;
                if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO && this.lnu < 5.0) {
                    return;
                }
                this.luc.remove(boq2.auz());
                this.lud.add(new nhz(boq2.auz(), boq2.awc()));
                if (!this.ltt.amq(boq2.auz())) {
                    this.lje.efe().aoc(boq2.auz());
                }
                if (!this.luc.isEmpty()) break;
                if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE || SFClanConquestConfig.enp()) {
                    this.eji();
                    break;
                }
                this.eos();
                break;
            }
            case 20000: {
                break;
            }
            case 19999: {
                if (this.lnt != SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED) {
                    this.ail(true);
                    this.luk = false;
                    if (this.lum != null && !this.lum.isEmpty()) {
                        this.lum.clear();
                    }
                    this.ejv();
                    break;
                }
                if (this.lum == null || this.lum.isEmpty()) break;
                for (nlc nlc2 : this.lum) {
                    if (nlc2.bszw == null) {
                        this.avv(4);
                        continue;
                    }
                    this.aaa(4, (SFGUID)nlc2.bszw, true, this.lpb == null ? false : this.lpb.contains(((SFGUID)nlc2.bszw).getNodeID()));
                }
                this.lum.clear();
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private void aaa(fhj fhj2) {
        if (this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.aab(fhj2);
            return;
        }
        boolean bl = false;
        switch (fhj2.ahkl) {
            case 2: {
                double d = this.lnu;
                this.lnu += fhj2.ahkm;
                this.lnv += fhj2.ahkm;
                this.aaa(fhj2, d);
                bl = true;
                break;
            }
            case 3: {
                double d = this.lnu + SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.length();
                double d2 = fhj2.ahkn - 600.0;
                double d3 = fhj2.ahkn + 600.0 + 1800.0;
                d2 = nhd.aae(d2, 0.0, Double.MAX_VALUE);
                if (fhj2.ahkn > 1800.0) {
                    this.aab(fhj2);
                    break;
                }
                if (this.lnu < 60.0) {
                    this.aab(fhj2);
                    break;
                }
                if (d < d2) {
                    this.aab(fhj2);
                    break;
                }
                if (this.lnu - SFClanConquestConfig.emd() > d3) {
                    this.aab(fhj2);
                    break;
                }
                double d4 = d3 + 1800.0;
                double d5 = this.lnu;
                this.lnu += d4;
                this.lnv += d4;
                this.aaa(fhj2, d5);
                bl = true;
                break;
            }
            case 1: {
                if (!(this.lnu <= fhj2.ahkn)) break;
                double d = this.lnu;
                this.lnu += fhj2.ahkm;
                this.lnv += fhj2.ahkm;
                this.aaa(fhj2, d);
                bl = true;
            }
        }
        if (bl) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new nmc(fhj2.fnw));
            this.avv(0);
        }
    }

    private void aab(ffu ffu2) {
        boq boq2 = new boq(ffu2);
        this.luc.put(boq2.auz(), boq2);
        this.aaa(ffu2);
        --this.ltw;
        this.ltx += boq2.epf();
        if (this.ltw <= 0 && this.ltx <= 0) {
            this.ltt.aam(this.lms, this.lnt.isDefenderAllowedToBuild());
            this.ltt.aan(this.lms, this.lnt.shouldDefenderCityIgnoreMaintenance());
            this.eow();
            this.aiu(true);
            this.lon = false;
            this.ltt.aaa(this);
            this.avv(0);
        }
    }

    @Override
    public String toString() {
        String string = "GUID = " + String.valueOf(this.GUID) + ", ID = " + this.lnp;
        String string2 = "Clan = " + this.lje.awc() + " " + String.valueOf(this.lje.getGUID());
        String string3 = "CurrentPhase = " + String.valueOf((Object)this.lnt) + ", Active = " + this.lnt.isActivePhase() + ", Start-Time = " + this.lnr + ", Phase-Timer = " + this.lnu;
        String string4 = "Attackers = " + this.luc.size() + " { ";
        for (boq boq2 : this.luc.values()) {
            string4 = string4 + " ( " + boq2.toString() + " ) ";
        }
        string4 = string4 + " }";
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2 + " : " + string3 + " : " + string4;
    }
}

