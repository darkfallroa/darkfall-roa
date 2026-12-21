// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class boj
extends cgf {
    private bnl lje = null;
    private bov lpd = null;
    private SFGUID lpe = null;
    private String lpf = null;
    private boolean lpg = false;
    private SFGUID lph = null;
    private bnv lpi = null;
    private double lpj = 0.0;
    private int lpk = -1;
    private int lpl = 0;
    private int lpm = 0;
    private fgo lpn = null;
    private eon lpo = null;
    private static final int lpp = 1;
    private static final int lpq = 2;
    private int lpr = 0;
    private double lps = -1.7976931348623157E308;
    public static final int lpt = 0;
    public static final int lpu = 1;
    public static final int lpv = 2;

    private void biv() {
        if (this.lph != null && this.lpg) {
            this.lpd.aar(this.lph, false);
        }
        this.lpd.epr();
        this.lpd.lwg = false;
        this.lpn = null;
        this.lpo = null;
        this.lpe = null;
        this.lpf = null;
        this.lpk = -1;
        this.lpl = 0;
        this.lpj = 0.0;
        this.lpr = 0;
        this.lpi = null;
        this.lph = null;
        this.lpg = false;
        this.lpm = 0;
        this.aio(false);
    }

    public boj(bnl bnl2, bov bov2) {
        this.lje = bnl2;
        this.lpd = bov2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lpe != null) {
            assert (this.lpr != 0);
            if (this.lpr == 5) {
                if (this.lpj + bov.lwm < this.MessageDelegator.fcs().TotalTime) {
                    this.lpr = 6;
                    this.lpj += bov.lwm;
                    nmc nmc2 = new nmc(this.lpo.dxa());
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_ATTACKER, nmc2);
                    this.aio(true);
                }
            } else {
                assert (this.lpr == 6);
                if (this.lpj + bov.lwn < this.MessageDelegator.fcs().TotalTime) {
                    this.ain(false);
                    this.eke();
                    this.biv();
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19969: {
                this.aaa((fgo)sFMessageBase);
                break;
            }
            case 17416: {
                if (rov.aat((eon)sFMessageBase)) {
                    return;
                }
                this.aaa((eon)sFMessageBase);
                break;
            }
            case 19972: {
                this.aaa((ffz)sFMessageBase);
                break;
            }
            case 19976: {
                this.aaa((fgn)sFMessageBase);
                break;
            }
            case 19974: {
                this.aaa((ffq)sFMessageBase);
                break;
            }
            case 18697: {
                this.aaa((ewd)sFMessageBase);
                break;
            }
            case 19973: {
                this.aaa((ffh)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(gxy gxy2) {
        switch (gxy2.lpc()) {
            case 17415: {
                if (this.lpn == null) break;
                this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR, false);
                this.biv();
                return;
            }
            default: {
                super.receiveMessage(gxy2);
            }
        }
    }

    public boolean ejz() {
        return this.lpe != null;
    }

    private void aaa(fgo fgo2) {
        assert (fgo2.eyp() != null);
        assert (fgo2.ehs() != null);
        if (this.lpd.lwg) {
            this.aaa(fgo2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED, false);
            return;
        }
        if (this.lpe != null || this.lje.efq().ejz()) {
            this.aaa(fgo2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING, false);
            return;
        }
        if (fgo2.eyp() == null || fgo2.ehs() == null) {
            this.aaa(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR, false);
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lje.akt(fgo2.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.aaa(fgo2, sFClanConquestOperationsResult, false);
            return;
        }
        this.lpi = this.lje.aks(fgo2.eyp());
        assert (this.lpi != null);
        this.lpd.lwg = true;
        this.lpn = fgo2;
        eom eom2 = (eom)this.MessageDelegator.aap(17415, this.getGUID(), fgo2.ehs());
        eom2.avf(true);
        eom2.blt(17415);
        this.MessageDelegator.abd(eom2);
    }

    private void aaa(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult, boolean bl) {
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.getGUID(), fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.awr(bl);
        fgp2.cmv(this.lpm);
        fgp2.ago(this.lps + bov.lwo - this.MessageDelegator.fcs().TotalTime);
        this.MessageDelegator.abd(fgp2);
    }

    private void aaa(eon eon2) {
        if (this.lpn == null) {
            assert (false);
            return;
        }
        if (!eon2.kqb()) {
            assert (false);
            this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR, false);
            this.biv();
            return;
        }
        assert (eon2.bod() != null);
        if (eon2.auz() == null) {
            if (this.lps + bov.lwo < this.MessageDelegator.fcs().TotalTime) {
                this.amo(eon2.bod());
            } else {
                this.aaa(this.lpn, SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER, false);
                this.biv();
            }
            return;
        }
        if (!this.lje.efe().aob(eon2.auz())) {
            this.aaa(this.lpn, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR, false);
            this.biv();
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lje.akt(this.lpn.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.aaa(this.lpn, sFClanConquestOperationsResult, false);
            return;
        }
        int n = this.lje.eey().eic();
        this.lpm = eon2.dxg() * 10;
        if (this.lpm < 20000) {
            this.lpm = 20000;
        }
        if (n < 1) {
            if (!this.lje.aca(SFResourceConstants.ukv, this.lpm)) {
                this.aaa(this.lpn, SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, false);
                this.biv();
                return;
            }
            this.lpd.awm(this.lpm);
        }
        this.lpg = n < 1;
        bnv bnv2 = this.lje.aks(this.lpn.eyp());
        assert (bnv2 != null);
        this.lje.efe().aoe(eon2.auz());
        this.lpk = eon2.dxg();
        this.lpj = this.MessageDelegator.fcs().TotalTime;
        this.lpo = eon2;
        ffx ffx2 = (ffx)this.MessageDelegator.aap(19971, this.getGUID(), eon2.auz());
        ffx2.bgz(eon2.bod());
        ffx2.bgy(this.lje.getGUID());
        ffx2.auz(this.lje.awc());
        ffx2.adb(this.lpj);
        ffx2.bha(this.lpn.eyp());
        ffx2.ava(bnv2.avw());
        ffx2.avb(bnv2.avy());
        ffx2.cml(bnv2.egp().ordinal());
        ffx2.abk(this.lje.efr());
        ffx2.blt(19971);
        SFVector3[] sFVector3Array = new SFVector3[this.lje.eey().eic()];
        String[] stringArray = new String[this.lje.eey().eic()];
        int[] nArray = new int[this.lje.eey().eic()];
        int n2 = 0;
        for (bof bof2 : this.lje.eey().eif()) {
            sFVector3Array[n2] = bof2.dxc();
            stringArray[n2] = bof2.dxa();
            nArray[n2] = (int)bof2.ehw();
            ++n2;
        }
        ffx2.aah(stringArray);
        ffx2.aab(sFVector3Array);
        ffx2.abx(nArray);
        ffx2.awn(!this.lpg);
        ffx2.cmm(this.lpm);
        this.MessageDelegator.abd(ffx2);
    }

    private void amo(SFGUID sFGUID) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(true);
        ewc2.ahp(this.lje.getGUID());
        ewc2.acy(this.lje.awc());
        ewc2.blt(1);
        ewc2.avf(true);
        ewc2.ahy(false);
        this.MessageDelegator.abd(ewc2);
    }

    protected void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(false);
        ewc2.ahp(sFGUID2);
        ewc2.acy(string2);
        ewc2.blt(2);
        ewc2.avf(true);
        ewc2.ahy(false);
        this.MessageDelegator.abd(ewc2);
        this.aaa(SFCityType.ClanCity.ordinal(), 2, sFGUID, string, true);
    }

    private void aaa(int n, int n2, SFGUID sFGUID, String string, boolean bl) {
        gtf gtf2 = (gtf)this.MessageDelegator.aap(3601, this.getGUID(), net.bpgk);
        gtf2.ahev = this.lje.getGUID();
        gtf2.ahew = this.lje.awc();
        gtf2.ldq = this.lje.efr();
        gtf2.eer = sFGUID;
        gtf2.ahx = string;
        gtf2.ajvb = n2;
        gtf2.ObjectType = n;
        gtf2.ajvc = bl;
        this.MessageDelegator.abd(gtf2);
    }

    private void aaa(ewd ewd2) {
        if (ewd2.hqo() == 1) {
            if (ewd2.kqb()) {
                this.aaa(this.lpn, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL, true);
                this.lps = this.MessageDelegator.fcs().TotalTime;
                this.biv();
                this.aaa(SFCityType.ClanCity.ordinal(), 1, ewd2.bod(), ewd2.dxa(), false);
            } else {
                this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR, false);
                this.biv();
            }
        } else assert (ewd2.kqb());
    }

    private void aaa(fgn fgn2) {
        if (this.lpe == null) {
            return;
        }
        if (!this.lpg) {
            assert (false);
            return;
        }
        fgt fgt2 = (fgt)this.MessageDelegator.aap(19977, this.getGUID(), this.lpe);
        this.MessageDelegator.abd(fgt2);
        this.lpd.aar(this.lph, false);
        this.lpr = 6;
        this.lpj += bov.lwm;
        this.lph = null;
        assert (this.lpi != null);
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        nmc nmc4 = new nmc(this.lpi.egp().toString());
        nmc nmc5 = new nmc(this.lpi.egt());
        switch (fgn2.kxj()) {
            case 2: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_KILLED, nmc4, nmc5, nmc3);
                break;
            }
            case 1: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LEFT_CLAN, nmc4, nmc5, nmc2);
                break;
            }
            case 3: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LOGGED_OUT, nmc4, nmc5);
                break;
            }
            default: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LOST, nmc4, nmc5);
            }
        }
        gtj gtj2 = (gtj)this.MessageDelegator.aap(3603, this.getGUID(), net.bpgk);
        gtj2.ldq = this.lje.efr();
        gtj2.agoz = fgn2.kxj();
        gtj2.ahev = this.lje.getGUID();
        this.MessageDelegator.abd(gtj2);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OTHER_CLAN_NOT_VULNERABLE, nmc3);
        if (!this.lje.eey().eex()) {
            this.aik(1);
            this.ekb();
            this.ain(false);
            this.biv();
        } else {
            this.aio(true);
        }
    }

    private void aaa(ffz ffz2) {
        if (!ffz2.kqb()) {
            if (this.lpg) {
                this.lje.acc(SFResourceConstants.ukv, this.lpm);
            }
            switch (ffz2.kyl()) {
                case 2: 
                case 3: {
                    this.aaa(this.lpn, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE, false);
                    break;
                }
                case 1: {
                    this.aaa(this.lpn, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR, false);
                    break;
                }
                case 4: {
                    fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.getGUID(), this.lpn.aej());
                    this.MessageDelegator.aab(this.lpn, fgp2);
                    fgp2.cmu(SFClanConquestOperationsResult.OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE.ordinal());
                    fgp2.awr(false);
                    fgp2.ago(ffz2.kym());
                    this.MessageDelegator.abd(fgp2);
                    break;
                }
                default: {
                    this.aaa(this.lpn, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE, false);
                }
            }
            this.biv();
            this.lje.efe().eru();
            return;
        }
        this.lpe = ffz2.auz();
        this.lpf = ffz2.awc();
        assert (this.lpe != null);
        assert (this.lpf != null);
        this.lph = this.lpn.eyp();
        assert (this.lph != null);
        if (this.lpg) {
            this.lpd.aar(this.lph, true);
        }
        this.lje.efe().eru();
        this.ain(true);
        this.lpr = 5;
        this.eka();
        boolean bl = !this.lpg;
        this.aaa(this.lpn, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL, bl);
        this.aio(true);
    }

    private void aaa(ffh ffh2) {
        assert (this.lje.akw(ffh2.bod()));
        if (this.lpe == null) {
            return;
        }
        this.lpl += ffh2.dxg();
        this.aaa(ffh2.bod(), ffh2.dxa(), this.lpe, this.lpf);
        nmc nmc2 = new nmc(ffh2.dxa());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_LOST, nmc2);
        if (this.lpl < this.lpk) {
            fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), net.bper);
            fgc2.ahgs = 3;
            fgc2.lsd = this.lpl;
            this.lje.aam(fgc2);
            return;
        }
        this.aik(2);
        if (this.lpg) {
            this.avw(2);
        }
        this.ekb();
        this.ain(false);
        this.biv();
    }

    private void aaa(ffq ffq2) {
        if (this.lpe != null) {
            if (ffq2.agoz == 5) {
                this.ekd();
            } else {
                this.ekc();
                if (this.lpg) {
                    this.lje.acc(SFResourceConstants.ukv, this.lpm);
                }
            }
        }
        this.ain(false);
        if (this.lpg) {
            this.avw(ffq2.agoz);
        }
        this.biv();
    }

    protected void avw(int n) {
        if (this.lpi == null) {
            return;
        }
        ffq ffq2 = (ffq)this.MessageDelegator.aap(19974, this.getGUID(), this.lpi.ego());
        ffq2.agoz = n;
        this.MessageDelegator.abd(ffq2);
    }

    protected void aik(int n) {
        ffq ffq2 = (ffq)this.MessageDelegator.aap(19974, this.getGUID(), this.lpe);
        ffq2.agoz = n;
        this.MessageDelegator.abd(ffq2);
    }

    protected void eka() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(bov.lwm / 3600.0);
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = new nmc(this.lpo.dxa());
        if (this.lpg) {
            assert (this.lpi != null);
            nmc nmc6 = new nmc(this.lpi.egp().toString());
            nmc nmc7 = new nmc(this.lpi.egt());
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_START_CHALLENGE_RABBIT, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_START_CHALLENGE_NON_RABBIT, nmc2, nmc3, nmc4, nmc5);
        }
        this.avx(Filters$ChallengeStatusFilters.Active.ordinal());
    }

    private void avx(int n) {
        gtb gtb2 = (gtb)this.MessageDelegator.aap(3600, this.getGUID(), net.bpgk);
        gtb2.ajul = this.lpi.ego();
        gtb2.dqz = this.lpi.avw();
        gtb2.dra = this.lpi.avy();
        gtb2.ahev = this.lje.getGUID();
        gtb2.ahew = this.lje.awc();
        gtb2.lof = this.lpe;
        gtb2.log = this.lpf;
        gtb2.lms = this.lpo.bod();
        gtb2.gql = this.lpo.dxa();
        gtb2.abra = n;
        gtb2.ldq = this.lje.efr();
        this.MessageDelegator.abd(gtb2);
        if (n != Filters$ChallengeStatusFilters.Active.ordinal()) {
            this.lje.efs();
        }
    }

    private void ekb() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER, nmc2, nmc3);
        }
        this.avx(Filters$ChallengeStatusFilters.Lost.ordinal());
    }

    private void ekc() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_ATTACKER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, nmc2, nmc3);
        }
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.Won.ordinal());
    }

    private void ekd() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_ATTACKER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, nmc2, nmc3);
        }
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_GLOBAL, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.PeaceTreaty.ordinal());
    }

    private void eke() {
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (this.lpg) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_ATTACKER_RABBIT, nmc2, nmc3, nmc4);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, nmc2, nmc3);
        }
        this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_GLOBAL, nmc2, nmc3);
        if (this.lpg) {
            this.avw(4);
        }
        this.avx(Filters$ChallengeStatusFilters.TimeOut.ordinal());
    }

    private void ain(boolean bl) {
        for (SFGUID sFGUID : this.lje.eey().eie()) {
            this.lpd.aap(sFGUID, bl);
        }
    }

    public void aky(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        if (this.lpg) {
            return;
        }
        if (this.lje.eey().eic() > 1) {
            return;
        }
        this.aik(6);
        this.ekb();
        this.ain(false);
        this.biv();
    }

    public void aaa(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lph != null && this.lpg) {
            this.lpd.aaa(this.lph, bnv2, bnv2.bla());
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void aab(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lph != null && this.lpg) {
            this.lpd.aaa(this.lph, bnv2, false);
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, false);
        }
    }

    public void aae(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (this.lph != null && this.lpg) {
            this.lpd.aaa(this.lph, bnv2, true);
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void amn(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        if (!this.lpe.equals(sFGUID)) {
            return;
        }
        this.aik(5);
        if (this.lpg) {
            this.avw(5);
        }
        this.ekd();
        this.ain(false);
        this.biv();
    }

    public void ehj() {
    }

    private void aio(boolean bl) {
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), net.bper);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.ahgt = this.lpg;
        fgc2.lsd = this.lpl;
        if (this.lpg && this.lpi != null) {
            fgc2.pfk = this.lpi.avw();
            fgc2.pfl = this.lpi.avy();
        }
        if (this.lpo != null) {
            fgc2.pfh = this.lpo.dxa();
            fgc2.pfi = this.lpo.dxc();
            fgc2.pfj = this.lpo.dxg();
        } else {
            if (bl) assert (false);
            fgc2.pfh = null;
            fgc2.pfi = null;
            fgc2.pfj = 0;
        }
        fgc2.pfe = true;
        fgc2.lpj = this.lpj;
        fgc2.pff = this.lpr == 5 ? bov.lwm : bov.lwn;
        this.lje.aam(fgc2);
    }

    private void aaa(bnv bnv2, boolean bl) {
        SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lje.getGUID(), sFGUID);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.lsd = this.lpl;
        fgc2.ahgt = this.lpg;
        if (this.lpg && this.lpi != null) {
            fgc2.pfk = this.lpi.avw();
            fgc2.pfl = this.lpi.avy();
        }
        if (this.lpo != null) {
            fgc2.pfh = this.lpo.dxa();
            fgc2.pfi = this.lpo.dxc();
            fgc2.pfj = this.lpo.dxg();
        } else {
            if (bl) assert (false);
            fgc2.pfh = null;
            fgc2.pfi = null;
            fgc2.pfj = 0;
        }
        fgc2.pfe = true;
        fgc2.lpj = this.lpj;
        fgc2.pff = this.lpr == 5 ? bov.lwm : bov.lwn;
        this.MessageDelegator.abd(fgc2);
    }
}

