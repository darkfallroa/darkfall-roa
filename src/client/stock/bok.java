// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bok
extends cgf {
    protected final bnl lpx;
    protected final bov lpy;
    private double lps = -1.7976931348623157E308;
    private fgo lpn = null;
    private SFGUID lpz = null;
    private String lqa = null;
    private int lpk = -1;
    private SFVector3 lqb = null;
    private float lqc = 0.0f;
    private int lqd = 0;
    private int lqe = 0;
    private SFGUID lpe = null;
    private String lpf = null;
    private SFGUID lqf = null;
    private String lqg = null;
    private String lqh = null;
    private double lpj = 0.0;
    private int lpl = 0;
    private int lpm = 0;
    private boolean lqi = false;
    private boolean lqj = false;
    private boolean lqk = false;
    private boolean lql = false;
    private boolean lqm = false;
    private int lpr = 0;
    private int lob = 0;
    private SFGUID lqn = null;
    private boy lqo;
    private static final float lqp = 10.0f;
    private ghb ldv;
    private double lqq = -1.0;
    private static final double lqr = 30.0;
    private List lqs = ner.rzj();
    public static final int lqt = 0;
    public static final int lqu = 1;
    public static final int lqv = 2;

    public bok(bnl bnl2, bov bov2) {
        this.lpx = bnl2;
        this.lpy = bov2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.lqo = new boy(this);
        this.lqo.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lqo);
    }

    private void ekf() {
        this.lpy.epr();
        this.lpy.lwg = false;
        this.lpn = null;
        this.lpe = null;
        this.lpf = null;
        this.lpz = null;
        this.lqa = null;
        this.lpk = -1;
        this.lqb = null;
        this.lqc = 0.0f;
        this.lqd = 0;
        this.lqe = 0;
        this.lqf = null;
        this.lqg = null;
        this.lqh = null;
        this.lpl = 0;
        this.lpj = 0.0;
        this.lqk = false;
        this.lql = false;
        this.lpr = 0;
        this.lpm = 0;
        this.lob = 0;
        this.lqi = false;
        this.ekl();
    }

    private void biv() {
        this.lpy.epr();
        this.lpy.lwg = false;
        this.lpn = null;
        this.lpx.efe().aoc(this.lpe);
        this.lpe = null;
        this.lpf = null;
        this.lpz = null;
        this.lqa = null;
        this.lpk = -1;
        this.lqb = null;
        this.lqc = 0.0f;
        this.lqd = 0;
        this.lqe = 0;
        this.lqf = null;
        this.lqg = null;
        this.lqh = null;
        this.lpl = 0;
        this.lpj = 0.0;
        this.lqk = false;
        this.lql = false;
        this.lpr = 0;
        this.lpm = 0;
        this.lob = 0;
        this.lqi = false;
        this.aiq(true);
        this.aio(false);
        this.ekl();
        this.eko();
    }

    public boolean ejz() {
        return this.lpe != null;
    }

    public boolean amp(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.lpe != null && this.lpe.equals(sFGUID);
    }

    private boolean ekg() {
        if (this.lqi) {
            return true;
        }
        return this.ekh() > 0;
    }

    public int ekh() {
        return this.lqo.eqh();
    }

    public boolean acr(SFVector3 sFVector3) {
        if (this.eki()) {
            return false;
        }
        if (this.lqo.eqi().isEmpty()) {
            return true;
        }
        for (crp crp2 : this.lqo.eqi()) {
            if (crp2.gdz() == null || crp2.gdz().gav() == null) continue;
            SFVector3 sFVector32 = crp2.gdz().gav();
            sFVector32.subtract(sFVector3);
            float f = sFVector32.length();
            if (!(f < 10.0f)) continue;
            return false;
        }
        return true;
    }

    public boolean acs(SFVector3 sFVector3) {
        if (this.lqb == null) {
            assert (false);
            return true;
        }
        assert (this.lqc > 0.0f);
        SFVector3 sFVector32 = new SFVector3(this.lqb);
        sFVector32.subtract(sFVector3);
        float f = sFVector32.length();
        return (f -= this.lqc) < bov.lwx;
    }

    public boolean act(SFVector3 sFVector3) {
        if (this.lqb == null) {
            assert (false);
            return true;
        }
        assert (this.lqc > 0.0f);
        SFVector3 sFVector32 = new SFVector3(this.lqb);
        sFVector32.subtract(sFVector3);
        float f = sFVector32.length();
        return (f -= this.lqc) > bov.lwy;
    }

    public boolean eki() {
        return this.ekh() >= bov.lww;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.lqo.doTick(sFGameTime);
        if (this.lqm) {
            return;
        }
        if (!this.lqs.isEmpty() && this.lqo.eqh() == this.lqo.eqi().size()) {
            for (epg epg2 : this.lqs) {
                this.aac(epg2);
            }
            this.lqs.clear();
        }
        if (this.lpe != null) {
            this.lpy.adk(this.lpy.epv() - sFGameTime.FrameTime);
            assert (this.lpr != 0);
            if (this.lpr == 1) {
                if (this.lpy.epv() - 75600.0 < 0.0) {
                    if (!this.ekg()) {
                        this.aik(7);
                        this.ekb();
                        this.biv();
                        return;
                    }
                    this.lpr = 2;
                    this.aiq(bpa.awr(this.lpr));
                    this.lpx.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
                    this.aio(true);
                    this.eko();
                }
            } else if (this.lpr == 2) {
                if (this.lpy.epv() <= 0.0) {
                    this.lpj = this.MessageDelegator.fcs().TotalTime;
                    this.lpr = 3;
                    this.aiq(bpa.awr(this.lpr));
                    this.ain(true);
                    this.air(true);
                    this.ekm();
                    this.aio(true);
                    this.ekn();
                    this.lpy.awm(this.lpm + this.lob);
                    this.eko();
                }
            } else if (this.lpr == 3) {
                if (this.lpj + 3600.0 < this.MessageDelegator.fcs().TotalTime) {
                    if (this.ekj() < this.lqe) {
                        if (!this.lqk) {
                            int n = this.lqe - this.ekj();
                            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_NOT_ENOUGH_WALLS_DESTROYED_ATTACKER, new nmc(Integer.toString(n)), new nmc(this.lqa));
                            this.lqk = true;
                        }
                        double d = this.lpj + 3600.0;
                        if ((d += 7200.0) < this.MessageDelegator.fcs().TotalTime) {
                            this.ain(false);
                            this.ekl();
                            this.eke();
                            this.biv();
                        }
                    } else {
                        this.lpr = 4;
                        this.aiq(bpa.awr(this.lpr));
                        nmc nmc2 = new nmc(this.lqa);
                        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_ATTACKER, nmc2);
                        this.aio(true);
                        this.eko();
                    }
                }
            } else {
                assert (this.lpr == 4);
                if (this.lpj + 7200.0 + 3600.0 < this.MessageDelegator.fcs().TotalTime) {
                    this.ain(false);
                    this.ekl();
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
            case 19980: {
                this.aab((ffk)sFMessageBase);
                break;
            }
            case 19981: {
                this.aab((fhc)sFMessageBase);
                break;
            }
            case 19983: {
                this.aab((fhf)sFMessageBase);
                break;
            }
            case 18697: {
                this.aaa((ewd)sFMessageBase);
                break;
            }
            case 19974: {
                this.aaa((ffq)sFMessageBase);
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
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 17417: {
                this.aaa((eoi)sFMessageBase);
                break;
            }
            case 17430: {
                this.aab((epf)sFMessageBase);
                break;
            }
            case 17428: {
                this.aab((epg)sFMessageBase);
                break;
            }
            case 19992: {
                this.aaa((ffv)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 19994: {
                this.aaa((ffl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fhj fhj2) {
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.lpx.getGUID(), fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        if (!this.ejz()) {
            fhk2.ahko = false;
            this.MessageDelegator.abd(fhk2);
            return;
        }
        fhk2.ahko = true;
        if (this.lpr != 1 && this.lpr != 2) {
            fhk2.ahkp = false;
            this.MessageDelegator.abd(fhk2);
            return;
        }
        if (fhj2.ahkl == 2) {
            fhk2.ahkp = true;
            fhk2.ahkq = this.lpy.epv();
            this.lpy.adk(this.lpy.epv() + fhj2.ahkm);
            fhk2.ahkr = this.lpy.epv();
        } else if (fhj2.ahkl == 3) {
            double d = fhj2.ahkn - 600.0;
            d = nhd.aae(d, 0.0, Double.MAX_VALUE);
            double d2 = fhj2.ahkn + 600.0 + 1800.0;
            double d3 = this.lpy.epv();
            if (d3 < 60.0) {
                fhk2.ahkp = false;
                this.MessageDelegator.abd(fhk2);
                return;
            }
            double d4 = 10800.0;
            double d5 = d3 + d4;
            if (d5 < d) {
                fhk2.ahkp = false;
                this.MessageDelegator.abd(fhk2);
                return;
            }
            if (d3 > d2) {
                fhk2.ahkp = false;
                this.MessageDelegator.abd(fhk2);
                return;
            }
            d3 = d2 + Math.random() * 1800.0;
            fhk2.ahkp = true;
            fhk2.ahkq = this.lpy.epv();
            this.lpy.adk(d3);
            fhk2.ahkr = this.lpy.epv();
        } else {
            assert (fhj2.ahkl == 1);
            if (this.lpy.epv() <= fhj2.ahkn) {
                fhk2.ahkp = true;
                fhk2.ahkq = this.lpy.epv();
                this.lpy.adk(this.lpy.epv() + fhj2.ahkm);
                fhk2.ahkr = this.lpy.epv();
            } else {
                fhk2.ahkp = false;
                fhk2.ahkq = this.lpy.epv();
                fhk2.ahkr = this.lpy.epv();
            }
        }
        this.MessageDelegator.abd(fhk2);
        if (fhk2.ahkp) {
            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new nmc(fhj2.fnw));
            this.aio(true);
            fhl fhl2 = (fhl)this.MessageDelegator.aap(19993, this.lpx.getGUID(), this.lpe);
            fhl2.ahks = this.MessageDelegator.fcs().TotalTime;
            fhl2.ahkr = this.lpy.epv();
            fhl2.fnw = fhj2.fnw;
            this.MessageDelegator.abd(fhl2);
        }
    }

    private void aac(gxy gxy2) {
        if (gxy2.akci == 19991) {
            this.aaf(gxy2);
            return;
        }
        switch (gxy2.lpc()) {
            case 17415: {
                if (this.lpn == null) break;
                this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.biv();
                return;
            }
            default: {
                super.receiveMessage(gxy2);
            }
        }
    }

    private void aab(fhc fhc2) {
        fhd fhd2 = (fhd)this.MessageDelegator.aap(19982, this.getGUID(), fhc2.aej());
        this.MessageDelegator.aab(fhc2, fhd2);
        if (!this.ejz()) {
            fhd2.agn = 3;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (!this.lpx.akm(fhc2.mvx)) {
            fhd2.agn = 1;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        bnv bnv2 = this.lpx.aks(fhc2.mvx);
        assert (bnv2 != null);
        if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            fhd2.agn = 2;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (this.eki()) {
            fhd2.agn = 5;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (this.lpr != 1) {
            fhd2.agn = 4;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (this.lqn != null) {
            fhd2.agn = 7;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (!this.acr(fhc2.ahjl)) {
            fhd2.agn = 6;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (this.acs(fhc2.ahjl)) {
            fhd2.agn = 8;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        if (this.act(fhc2.ahjl)) {
            fhd2.agn = 9;
            this.MessageDelegator.abd(fhd2);
            return;
        }
        this.lqn = fhc2.mvx;
        fhd2.agn = 11;
        this.MessageDelegator.abd(fhd2);
    }

    private void aab(fhf fhf2) {
        if (this.lqn == null) {
            assert (false);
            return;
        }
        if (!this.lqn.equals(fhf2.mvx)) {
            assert (false);
            return;
        }
        if (!this.ejz()) {
            this.lqn = null;
            assert (false);
            return;
        }
        if (this.lpr != 1) {
            this.lqn = null;
            assert (false);
            return;
        }
        if (!SFGamelogicInfo.sby().adz(fhf2.ahjm, SFResourceConstants.vap)) {
            this.lqn = null;
            assert (false);
            return;
        }
        String string = SFGamelogicInfo.sby().dww(fhf2.ahjm);
        string = string.toLowerCase();
        assert (string.endsWith(" item"));
        String string2 = string.replace(" item", "");
        int n = SFGamelogicInfo.sby().arm(string2);
        assert (n > 0);
        this.lqo.aah(n, fhf2.etk);
        bnv bnv2 = this.lpx.aks(this.lqn);
        if (bnv2 == null) {
            this.lqn = null;
            assert (false);
            return;
        }
        nmc nmc2 = new nmc(SFDarkfallConfig.ajk(fhf2.etk));
        nlg nlg2 = SFResourceConstants.bru(n);
        nmc nmc3 = bnv2.egq();
        nmc nmc4 = bnv2.egw();
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACED, nmc3, nmc4, nlg2, nmc2);
        this.lqn = null;
        if (this.eki() && this.lpr == 1) {
            fhe fhe2 = (fhe)this.MessageDelegator.aap(19988, this.lpx.getGUID(), this.lpe);
            fhe2.esz = this.lpx.getGUID();
            fhe2.ahkb = this.ekh();
            this.MessageDelegator.abd(fhe2);
            this.lpr = 2;
            this.aiq(bpa.awr(this.lpr));
            this.lpx.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
            this.eko();
        }
        this.lob = (int)((float)this.lob + ((njb)SFGamelogicInfo.sby().dxj(fhf2.ahjm)).sjg());
        this.aio(true);
    }

    private void aaa(fgo fgo2) {
        assert (fgo2.eyp() != null);
        assert (fgo2.ehs() != null);
        if (this.lpy.lwg) {
            this.aaa(fgo2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED);
            return;
        }
        if (this.lpe != null || this.lpy.ejz()) {
            this.aaa(fgo2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING);
            return;
        }
        if (fgo2.eyp() == null || fgo2.ehs() == null) {
            this.aaa(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lpx.akt(fgo2.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.aaa(fgo2, sFClanConquestOperationsResult);
            return;
        }
        this.lqf = fgo2.eyp();
        bnv bnv2 = this.lpx.aks(this.lqf);
        assert (bnv2 != null);
        this.lqg = bnv2.avw();
        this.lqh = bnv2.avy();
        this.lpy.lwg = true;
        this.lpn = fgo2;
        eom eom2 = (eom)this.MessageDelegator.aap(17415, this.getGUID(), fgo2.ehs());
        eom2.avf(true);
        eom2.blt(17415);
        this.MessageDelegator.abd(eom2);
    }

    private void aaa(eon eon2) {
        if (this.lpn == null) {
            assert (false);
            return;
        }
        if (!eon2.kqb()) {
            assert (false);
            this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.biv();
            return;
        }
        assert (eon2.bod() != null);
        if (eon2.auz() == null) {
            if (this.lps + bov.lwo < this.MessageDelegator.fcs().TotalTime) {
                this.amo(eon2.bod());
            } else {
                this.aaa(this.lpn, SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER);
                this.biv();
            }
            return;
        }
        if (!this.lpx.efe().aob(eon2.auz())) {
            this.aaa(this.lpn, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR);
            this.biv();
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lpx.akt(this.lpn.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.aaa(this.lpn, sFClanConquestOperationsResult);
            return;
        }
        int n = this.lpx.eey().eic();
        this.lpm = eon2.dxg() * 10;
        if (this.lpm < 20000) {
            this.lpm = 20000;
        }
        if (n < 1 && !this.lpx.aca(SFResourceConstants.ukv, this.lpm)) {
            this.aaa(this.lpn, SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT);
            this.biv();
            return;
        }
        this.lob = (int)((njb)SFGamelogicInfo.sby().dxj(SFResourceConstants.vam)).sjg();
        this.lqi = n > 0;
        bnv bnv2 = this.lpx.aks(this.lpn.eyp());
        assert (bnv2 != null);
        this.lpx.efe().aoe(eon2.auz());
        this.lpk = eon2.dxg();
        this.lqb = eon2.dxc();
        this.lqc = eon2.kqc();
        this.lqd = eon2.kqd();
        this.lqe = eon2.kqe();
        this.lpj = this.MessageDelegator.fcs().TotalTime;
        this.lqa = eon2.dxa();
        this.lpz = eon2.bod();
        ffx ffx2 = (ffx)this.MessageDelegator.aap(19971, this.getGUID(), eon2.auz());
        ffx2.bgz(eon2.bod());
        ffx2.bgy(this.lpx.getGUID());
        ffx2.auz(this.lpx.awc());
        ffx2.adb(this.lpj);
        ffx2.bha(this.lpn.eyp());
        ffx2.ava(bnv2.avw());
        ffx2.avb(bnv2.avy());
        ffx2.cml(bnv2.egp().ordinal());
        ffx2.abk(this.lpx.efr());
        ffx2.blt(19971);
        SFVector3[] sFVector3Array = new SFVector3[this.lpx.eey().eic()];
        String[] stringArray = new String[this.lpx.eey().eic()];
        int[] nArray = new int[this.lpx.eey().eic()];
        int n2 = 0;
        for (bof bof2 : this.lpx.eey().eif()) {
            sFVector3Array[n2] = bof2.dxc();
            stringArray[n2] = bof2.dxa();
            nArray[n2] = (int)bof2.ehw();
            ++n2;
        }
        ffx2.aah(stringArray);
        ffx2.aab(sFVector3Array);
        ffx2.abx(nArray);
        ffx2.awn(this.lqi);
        ffx2.cmm(this.lpm);
        this.MessageDelegator.abd(ffx2);
    }

    private void aaa(ffz ffz2) {
        if (!ffz2.kqb()) {
            if (!this.lqi) {
                this.lpx.acc(SFResourceConstants.ukv, this.lpm);
                this.lpy.epr();
            }
            switch (ffz2.kyl()) {
                case 2: 
                case 3: {
                    this.aaa(this.lpn, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE);
                    break;
                }
                case 1: {
                    this.aaa(this.lpn, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR);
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
                    this.aaa(this.lpn, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE);
                }
            }
            this.biv();
            this.lpx.efe().eru();
            return;
        }
        this.lpe = ffz2.auz();
        this.lpf = ffz2.awc();
        assert (this.lpe != null);
        assert (this.lpf != null);
        double d = nhd.aae(this.MessageDelegator.fcs().TotalTime - this.lpj, 0.0, Double.MAX_VALUE);
        this.lpy.adk(79200.0 - d);
        this.lpx.efe().eru();
        this.lpr = 1;
        this.aiq(bpa.awr(this.lpr));
        this.ejj();
        this.aaa(this.lpn, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
        this.aio(true);
        this.eko();
        this.avx(Filters$ChallengeStatusFilters.Active.ordinal());
        if (!this.lqi) {
            cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, this.lpm, false)};
            gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
            gta2.esz = this.lpx.getGUID();
            gta2.ObjectType = 4;
            gta2.zdi = ceiArray;
            gta2.aayw = this.lpe;
            this.MessageDelegator.abd(gta2);
        }
    }

    private void aaa(ffv ffv2) {
        if (!ffv2.agf) {
            this.biv();
            if (this.ldv != null) {
                ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), this.ldv.aej());
                ghc2.nhn = this.ldv.nhn;
                ghc2.eer = this.getGUID();
                ghc2.fid = this.ldv.fid;
                ghc2.agf = false;
                this.MessageDelegator.abc(ghc2);
                this.ldv = null;
            }
            return;
        }
        this.aiq(bpa.awr(this.lpr));
        this.lqm = false;
        if (this.ldv != null) {
            ghc ghc3 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), this.ldv.aej());
            ghc3.nhn = this.ldv.nhn;
            ghc3.eer = this.getGUID();
            ghc3.fid = this.ldv.fid;
            ghc3.agf = true;
            this.MessageDelegator.abc(ghc3);
            this.ldv = null;
        }
    }

    private void aab(ffk ffk2) {
        if (this.lpe == null) {
            return;
        }
        if (!this.lpe.equals(ffk2.aej())) {
            return;
        }
        if (ffk2.ahdg == this.lqd && ffk2.ahdh == this.lqe) {
            return;
        }
        this.lqd = ffk2.ahdg;
        this.lqe = ffk2.ahdh;
        if (this.lqd > 0) {
            this.aio(true);
            float f = (float)this.lqe / (float)this.lqd;
            if (this.lqe <= this.ekj()) {
                if (!this.lql) {
                    this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_ENOUGH_WALLS_DESTROYED, new nmc(this.lqa));
                    this.lql = true;
                } else {
                    this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_ENOUGH_WALLS_DESTROYED_RUBBING_IT, new nmc(this.lqa));
                }
            } else {
                int n = this.lqe - this.ekj();
                this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_WALL_DESTROYED, new nmc(this.lqa), new nmc(Integer.toString(n)));
            }
        }
    }

    private void aaa(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.getGUID(), fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.cmv(this.lpm);
        fgp2.ago(this.lps + bov.lwo - this.MessageDelegator.fcs().TotalTime);
        this.MessageDelegator.abd(fgp2);
    }

    private void amo(SFGUID sFGUID) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(true);
        ewc2.ahp(this.lpx.getGUID());
        ewc2.acy(this.lpx.awc());
        ewc2.blt(1);
        ewc2.avf(true);
        ewc2.ahy(false);
        ewc2.awa(true);
        this.MessageDelegator.abd(ewc2);
    }

    private int ekj() {
        if (this.lqd <= 0) {
            return 0;
        }
        int n = (int)((double)this.lqd * 0.5);
        int n2 = this.lqd - n;
        return nhd.aad(n2, 0, this.lqd);
    }

    private boolean ekk() {
        int n = this.ekj();
        return this.lqe <= n;
    }

    private void aio(boolean bl) {
        fgc fgc2 = this.aip(bl);
        this.lpx.aam(fgc2);
    }

    private void aaa(bnv bnv2, boolean bl) {
        SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bper.getObjectSpaceGUID(), net.bper.getObjectGUID());
        fgc fgc2 = this.aip(bl);
        fgc2.bfa(sFGUID);
        this.MessageDelegator.abd(fgc2);
    }

    private fgc aip(boolean bl) {
        fgc fgc2 = (fgc)this.MessageDelegator.aap(19979, this.lpx.getGUID(), net.bper);
        fgc2.pfg = bl;
        fgc2.ahgs = 1;
        fgc2.lpr = this.lpr;
        fgc2.lsd = this.lpl;
        fgc2.pfv = this.lqe;
        fgc2.pfw = this.lqd;
        fgc2.ahgy = this.ekj();
        fgc2.pfe = true;
        fgc2.ahgx = this.lqi;
        if (!bl) {
            return fgc2;
        }
        fgc2.pfh = this.lqa;
        fgc2.pfi = this.lqb;
        fgc2.pfj = this.lpk;
        fgc2.pfe = true;
        fgc2.lpj = this.lpj;
        if (this.lpr == 1) {
            fgc2.pff = 3600.0;
        } else if (this.lpr == 2) {
            fgc2.pff = this.lpy.epv();
            fgc2.lpj = this.MessageDelegator.fcs().TotalTime;
        } else if (this.lpr == 3) {
            fgc2.pff = 3600.0;
        } else {
            assert (this.lpr == 4);
            fgc2.pff = 10800.0;
        }
        if (!this.lqo.eqi().isEmpty()) {
            int[] nArray = new int[this.lqo.eqi().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lqo.eqi().size()];
            int n = 0;
            for (crp crp2 : this.lqo.eqi()) {
                nArray[n] = crp2.getResourceType();
                sFVector3Array[n] = crp2.gdz().gav();
                ++n;
            }
            fgc2.lsp = sFVector3Array;
            fgc2.lso = nArray;
        } else {
            fgc2.lsp = null;
            fgc2.lso = null;
        }
        return fgc2;
    }

    protected void aik(int n) {
        ffq ffq2 = (ffq)this.MessageDelegator.aap(19974, this.getGUID(), this.lpe);
        ffq2.agoz = n;
        this.MessageDelegator.abd(ffq2);
    }

    private void ekb() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.Lost.ordinal());
    }

    private void avx(int n) {
        gtb gtb2 = (gtb)this.MessageDelegator.aap(3600, this.getGUID(), net.bpgk);
        gtb2.ajul = this.lqf;
        gtb2.dqz = this.lqg;
        gtb2.dra = this.lqh;
        gtb2.ahev = this.lpx.getGUID();
        gtb2.ahew = this.lpx.awc();
        gtb2.lof = this.lpe;
        gtb2.log = this.lpf;
        gtb2.lms = this.lpz;
        gtb2.gql = this.lqa;
        gtb2.abra = n;
        gtb2.ldq = this.lpx.efr();
        this.MessageDelegator.abd(gtb2);
        if (n != Filters$ChallengeStatusFilters.Active.ordinal()) {
            this.lpx.efs();
        }
    }

    private void ain(boolean bl) {
        for (SFGUID sFGUID : this.lpx.eey().eie()) {
            this.lpy.aap(sFGUID, bl);
        }
    }

    public void aiq(boolean bl) {
        for (SFGUID sFGUID : this.lpx.eey().eie()) {
            this.lpy.aaq(sFGUID, bl);
        }
    }

    private void air(boolean bl) {
        this.lqo.aiw(bl);
    }

    private void ekl() {
        this.lqo.ekl();
    }

    private void ejj() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(Math.round(22.0));
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = new nmc(this.lqa);
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, nmc2, nmc3, nmc4, nmc5);
    }

    protected void ekm() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        Float f = new Float(1.0);
        nmc nmc4 = new nmc(f.toString());
        nmc nmc5 = new nmc(this.lqa);
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_ATTACK_START, nmc2, nmc3, nmc4, nmc5);
    }

    private void eke() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, nmc2, nmc3);
        this.lpx.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_GLOBAL, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.TimeOut.ordinal());
    }

    private void aaa(ewd ewd2) {
        if (ewd2.hqo() == 1) {
            if (ewd2.kqb()) {
                this.aaa(this.lpn, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
                this.lps = this.MessageDelegator.fcs().TotalTime;
                this.biv();
                this.aaa(ewd2.dzz(), 2, ewd2.bod(), ewd2.dxa(), false);
            } else {
                this.aaa(this.lpn, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.biv();
            }
        } else assert (ewd2.kqb());
    }

    private void aaa(int n, int n2, SFGUID sFGUID, String string, boolean bl) {
        gtf gtf2 = (gtf)this.MessageDelegator.aap(3601, this.getGUID(), net.bpgk);
        gtf2.ahev = this.lpx.getGUID();
        gtf2.ahew = this.lpx.awc();
        gtf2.ldq = this.lpx.efr();
        gtf2.eer = sFGUID;
        gtf2.ahx = string;
        gtf2.ajvb = n2;
        gtf2.ObjectType = n;
        gtf2.ajvc = bl;
        this.MessageDelegator.abd(gtf2);
    }

    private void aaa(ffq ffq2) {
        if (this.lpe != null) {
            if (ffq2.agoz == 5) {
                this.ekd();
            } else {
                this.ekc();
                if (!this.lqi) {
                    this.lpx.acc(SFResourceConstants.ukv, this.lpm);
                    cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, this.lpm, true)};
                    gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
                    gta2.esz = this.lpx.getGUID();
                    gta2.ObjectType = 4;
                    gta2.zdi = ceiArray;
                    gta2.aayw = this.lpe;
                    this.MessageDelegator.abd(gta2);
                }
            }
        }
        this.ain(false);
        this.biv();
    }

    private void aaa(ffl ffl2) {
        ffn ffn2 = (ffn)this.MessageDelegator.aap(19995, this.GUID, ffl2.aej());
        if (this.lpm > 0) {
            this.lpx.acc(SFResourceConstants.ukv, this.lpm);
            cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, this.lpm, true)};
            gta gta2 = (gta)this.MessageDelegator.aap(3585, this.GUID, net.bpgk);
            gta2.esz = this.lpx.getGUID();
            gta2.ObjectType = 4;
            gta2.zdi = ceiArray;
            gta2.aayw = this.lpe;
            this.MessageDelegator.abd(gta2);
        }
        if (ffl2.bod() != null && this.lpx.efq().ang(ffl2.bod()) || ffl2.kxg() == 0 && this.lpe != null) {
            ffl2.bfa(this.lpe);
            ffl2.aal(this.lpx.getGUID());
            this.MessageDelegator.abd(ffl2);
        }
        this.ain(false);
        this.biv();
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL, new nmc("Challenge aborted due to administrator intervention!"));
        ffn2.cib(2);
        this.MessageDelegator.abd(ffn2);
    }

    private void ekd() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (!this.lqi) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_PEACE_TREATY_ATTACKER_NO_CITIES, nmc2, nmc3, nmc4);
        } else {
            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, nmc2, nmc3);
        }
        this.lpx.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_GLOBAL, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.PeaceTreaty.ordinal());
    }

    private void ekc() {
        nmc nmc2 = new nmc(this.lpx.awc());
        nmc nmc3 = new nmc(this.lpf);
        if (!this.lqi) {
            nmc nmc4 = new nmc(Integer.toString(this.lpm));
            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_WON_ATTACKER_NO_CITIES, nmc2, nmc3, nmc4);
        } else {
            this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, nmc2, nmc3);
        }
        this.lpx.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, nmc2, nmc3);
        this.avx(Filters$ChallengeStatusFilters.Won.ordinal());
    }

    protected void aaa(crp crp2) {
        if (this.ejz()) {
            if (this.lqo.eqi().isEmpty()) {
                // empty if block
            }
            this.aio(true);
        }
    }

    protected void aab(crp crp2) {
        if (this.lpr > 2) {
            crp2.ajp(false);
        }
    }

    protected void aae(crp crp2) {
        nmc nmc2 = new nmc(SFDarkfallConfig.ajk(crp2.gdz().gaw()));
        if (this.lpe == null) {
            return;
        }
        if (!this.lqi && this.lqo.eqh() < 1) {
            this.aik(8);
            this.ekb();
            this.ain(false);
            this.ekl();
            this.biv();
            return;
        }
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_SIGE_STONE_LOST, SFResourceConstants.bru(crp2.getResourceType()), nmc2);
        fha fha2 = (fha)this.MessageDelegator.aap(19986, this.getGUID(), this.lpe);
        fha2.ahji = crp2.getGUID();
        this.MessageDelegator.abd(fha2);
        this.aio(true);
    }

    private void aaa(ffh ffh2) {
        assert (this.lpx.akw(ffh2.bod()));
        if (this.lpe == null) {
            return;
        }
        this.lpl += ffh2.dxg();
        this.aaa(ffh2.bod(), ffh2.dxa(), this.lpe, this.lpf, ffh2.dzz());
        nmc nmc2 = new nmc(ffh2.dxa());
        this.lpx.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_LOST, nmc2);
        if (this.lpl < this.lpk) {
            this.aio(true);
            return;
        }
        this.aik(2);
        this.ekb();
        this.ain(false);
        this.biv();
    }

    protected void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n) {
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), sFGUID);
        ewc2.avz(false);
        ewc2.ahp(sFGUID2);
        ewc2.acy(string2);
        ewc2.blt(2);
        ewc2.avf(true);
        ewc2.ahy(false);
        ewc2.awa(true);
        this.MessageDelegator.abd(ewc2);
        this.aaa(n, 1, sFGUID, string, true);
    }

    private void ekn() {
        if (this.lpe == null) {
            assert (false);
            return;
        }
        if (this.ekh() <= 0 || this.lqo.eqi().isEmpty()) {
            return;
        }
        fhg fhg2 = (fhg)this.MessageDelegator.aap(19987, this.lpx.getGUID(), this.lpe);
        int[] nArray = new int[this.lqo.eqi().size()];
        SFVector3[] sFVector3Array = new SFVector3[this.lqo.eqi().size()];
        SFGUID[] sFGUIDArray = new SFGUID[this.lqo.eqi().size()];
        int n = 0;
        for (crp crp2 : this.lqo.eqi()) {
            nArray[n] = crp2.getResourceType();
            if (crp2.gdz() != null && crp2.gdz().gaw() != null) {
                sFVector3Array[n] = crp2.gdz().gav();
            } else {
                assert (false);
                sFVector3Array[n] = new SFVector3();
            }
            sFGUIDArray[n] = crp2.getGUID();
            ++n;
        }
        fhg2.ahkd = sFGUIDArray;
        fhg2.lsp = sFVector3Array;
        fhg2.ahke = nArray;
        this.MessageDelegator.abd(fhg2);
    }

    public void aky(SFGUID sFGUID) {
        if (this.lpe == null) {
            return;
        }
        assert (this.lqi);
        if (this.lpx.eey().eic() > 1) {
            return;
        }
        this.aik(6);
        this.ekb();
        this.ain(false);
        this.ekl();
        this.biv();
    }

    public void aaa(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        if (bnv2.bla()) {
            this.aaa(bnv2, true);
        }
    }

    public void aab(bnv bnv2) {
        if (this.lpe == null) {
            return;
        }
        this.lqo.ann(bnv2.ego());
        if (bnv2.bla()) {
            this.aaa(bnv2, false);
        }
    }

    public void aae(bnv bnv2) {
        if (this.lpe == null) {
            return;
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
        this.ekd();
        this.ain(false);
        this.ekl();
        this.biv();
    }

    public void ehj() {
        if (!this.ejz()) {
            return;
        }
        this.aik(9);
        this.ekb();
        this.ain(false);
        this.ekl();
        this.biv();
    }

    private void aaa(eoi eoi2) {
        if (this.lqo.ann(eoi2.dbz)) {
            // empty if block
        }
    }

    private void aab(epf epf2) {
        if (this.lqo.aam(epf2.dbz, epf2.afss)) {
            // empty if block
        }
    }

    private void aab(epg epg2) {
        if (this.lqm) {
            this.lqs.add(epg2);
            return;
        }
        this.aac(epg2);
    }

    private void aac(epg epg2) {
        eph eph2 = (eph)this.MessageDelegator.aap(17429, this.lpx.getGUID(), epg2.aej());
        this.MessageDelegator.aab(epg2, eph2);
        if (this.lpe == null) {
            eph2.afsc = 21;
            this.MessageDelegator.abd(eph2);
            return;
        }
        if (epg2.abny == null || !this.lpx.getGUID().equals(epg2.abny)) {
            eph2.afsc = 14;
            this.MessageDelegator.abd(eph2);
            return;
        }
        crp crp2 = this.lqo.aab(epg2.afry, epg2.abny, epg2.gao);
        if (crp2 != null) {
            eph2.afsc = 1;
            eph2.jmx = crp2.gwz();
            eph2.qvt = crp2.gww();
            eph2.gao = crp2.bvv();
            eph2.gan = crp2.bvu();
        } else {
            eph2.afsc = 21;
        }
        this.MessageDelegator.abd(eph2);
    }

    private void aaa(ghb ghb2) {
        this.aaa((mbs)ghb2.fus);
        if (!this.lqm) {
            ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
            ghc2.nhn = ghb2.nhn;
            ghc2.eer = this.getGUID();
            ghc2.fid = ghb2.fid;
            ghc2.agf = true;
            this.MessageDelegator.abc(ghc2);
        } else {
            this.ldv = ghb2;
        }
    }

    public void aaa(mbs mbs2) {
        if (mbs2 == null) {
            nhv.aav(5, "SFClanConquestAttackerManager_New", "restoreAll: Object is null for " + String.valueOf(this.lpx));
            assert (false);
            return;
        }
        if (mbs2.lpr == 0) {
            return;
        }
        if (mbs2.lpr > 4) {
            assert (false);
            return;
        }
        if (mbs2.lpr > 2) {
            this.lpy.eps();
            return;
        }
        this.lqm = true;
        this.lpr = mbs2.lpr;
        assert (this.lqo != null);
        if (mbs2.lsq != null && mbs2.lsq.length > 0) {
            assert (mbs2.lsp != null);
            assert (mbs2.lsp.length == mbs2.lsq.length);
            assert (mbs2.lso != null);
            assert (mbs2.lso.length == mbs2.lsq.length);
            if (mbs2.lsp == null || mbs2.lso == null) {
                nhv.aav(5, "SFClanConquestAttackerManager_New", "restoreAll() Store.SiegeStonePositions==null || Store.SiegeStoneResourceTypes == null");
                return;
            }
            if (mbs2.lsq.length != mbs2.lsp.length || mbs2.lso.length != mbs2.lsp.length) {
                nhv.aav(5, "SFClanConquestAttackerManager_New", "restoreAll() Store.SiegeStoneNames.length != Store.SiegeStonePositions.length || Store.SiegeStoneResourceTypes.length != Store.SiegeStonePositions.length");
                return;
            }
            for (int i = 0; i < mbs2.lsq.length; ++i) {
                this.lqo.aaa(mbs2.lso[i], mbs2.lsp[i], mbs2.lsq[i]);
            }
        }
        this.lpz = mbs2.lpz;
        this.lqa = mbs2.lqa;
        this.lqd = mbs2.bjcc;
        this.lqe = mbs2.bjcc;
        this.lqi = mbs2.ahgx;
        this.lpm = mbs2.bjcb;
        this.lpk = mbs2.lpk;
        this.lpl = mbs2.lpl;
        this.lqc = mbs2.lqc;
        this.lqb = mbs2.lqb;
        this.lqf = mbs2.lqf;
        this.lqg = mbs2.lqg;
        this.lqh = mbs2.lqh;
        this.lpe = mbs2.lpe;
        this.lpf = mbs2.lpf;
        assert (this.lqf != null);
        if (this.lpr == 1 || this.lpr == 2) {
            this.lpy.adk(mbs2.ahez);
            this.lpj = this.MessageDelegator.fcs().TotalTime - (79200.0 - mbs2.ahez);
        } else assert (false);
        fft fft2 = (fft)this.MessageDelegator.aap(19991, this.lpx.getGUID(), this.lpe);
        fft2.acom = true;
        fft2.lpz = this.lpz;
        fft2.ahev = this.lpx.getGUID();
        fft2.ahew = this.lpx.awc();
        fft2.lqf = this.lqf;
        fft2.lqg = this.lqg;
        fft2.lqh = this.lqh;
        fft2.ahex = this.lpx.efr();
        fft2.ahey = SFClanAccessLevelType.General.ordinal();
        fft2.lnr = this.lpj;
        fft2.lvq = this.lqi;
        fft2.lve = this.lpm;
        fft2.lpr = this.lpr;
        fft2.ahez = this.lpy.epv();
        SFVector3[] sFVector3Array = new SFVector3[this.lpx.eey().eic()];
        String[] stringArray = new String[this.lpx.eey().eic()];
        int[] nArray = new int[this.lpx.eey().eic()];
        int n = 0;
        for (bof bof2 : this.lpx.eey().eif()) {
            sFVector3Array[n] = bof2.dxc();
            stringArray[n] = bof2.dxa();
            nArray[n] = (int)bof2.ehw();
            ++n;
        }
        fft2.lsk = stringArray;
        fft2.lsl = sFVector3Array;
        fft2.lvi = nArray;
        this.MessageDelegator.abd(fft2);
    }

    private void aaf(gxy gxy2) {
        nhv.aav(5, "SFClanConquestAttackerManager_New", "handleFailedConquestClanChallengePersistenceRestoreRequestMessage() FAILED IN SENDING");
        this.ekf();
        if (this.ldv != null) {
            ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), this.ldv.aej());
            ghc2.nhn = this.ldv.nhn;
            ghc2.eer = this.getGUID();
            ghc2.fid = this.ldv.fid;
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            this.ldv = null;
        }
        this.lqm = false;
    }

    public void aab(mbs mbs2) {
        if (SFDarkfallConfig.sah()) {
            return;
        }
        mbs2.esz = this.lpx.getGUID();
        mbs2.lpr = this.lpr;
        mbs2.ahez = this.lpy.epv();
        mbs2.lpz = this.lpz;
        mbs2.lqa = this.lqa;
        mbs2.lqd = this.lqd;
        mbs2.bjcc = this.lqe;
        mbs2.ahgx = this.lqi;
        mbs2.bjcb = this.lpm;
        mbs2.lpk = this.lpk;
        mbs2.lpl = this.lpl;
        mbs2.lqc = this.lqc;
        mbs2.lqb = this.lqb;
        mbs2.lqf = this.lqf;
        mbs2.lqg = this.lqg;
        mbs2.lqh = this.lqh;
        mbs2.lpe = this.lpe;
        mbs2.lpf = this.lpf;
        if (!this.lqo.eqi().isEmpty()) {
            String[] stringArray = new String[this.lqo.eqi().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lqo.eqi().size()];
            int[] nArray = new int[this.lqo.eqi().size()];
            int n = 0;
            for (crp crp2 : this.lqo.eqi()) {
                stringArray[n] = crp2.bvv();
                sFVector3Array[n] = crp2.gwv();
                nArray[n] = crp2.getResourceType();
                ++n;
            }
            mbs2.lsq = stringArray;
            mbs2.lsp = sFVector3Array;
            mbs2.lso = nArray;
        } else {
            mbs2.lsq = null;
            mbs2.lsp = null;
            mbs2.lso = null;
        }
    }

    public void eko() {
        Object object;
        if (SFDarkfallConfig.sah()) {
            return;
        }
        mbs mbs2 = new mbs();
        mbs2.esz = this.lpx.getGUID();
        mbs2.lpr = this.lpr;
        mbs2.ahez = this.lpy.epv();
        mbs2.lpz = this.lpz;
        mbs2.lqa = this.lqa;
        mbs2.lqd = this.lqd;
        mbs2.bjcc = this.lqe;
        mbs2.ahgx = this.lqi;
        mbs2.bjcb = this.lpm;
        mbs2.lpk = this.lpk;
        mbs2.lpl = this.lpl;
        mbs2.lqc = this.lqc;
        mbs2.lqb = this.lqb;
        mbs2.lqf = this.lqf;
        mbs2.lqg = this.lqg;
        mbs2.lqh = this.lqh;
        mbs2.lpe = this.lpe;
        mbs2.lpf = this.lpf;
        if (!this.lqo.eqi().isEmpty()) {
            object = new String[this.lqo.eqi().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.lqo.eqi().size()];
            int[] nArray = new int[this.lqo.eqi().size()];
            int n = 0;
            for (crp crp2 : this.lqo.eqi()) {
                object[n] = crp2.bvv();
                sFVector3Array[n] = crp2.gwv();
                nArray[n] = crp2.getResourceType();
                ++n;
            }
            mbs2.lsq = object;
            mbs2.lsp = sFVector3Array;
            mbs2.lso = nArray;
        } else {
            mbs2.lsq = null;
            mbs2.lsp = null;
            mbs2.lso = null;
        }
        object = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        ((gjg)object).aae(SFPersistenceStorableCategory.CLAN_CONQUEST);
        ((gjg)object).fox = this.lpx.efp().getObjectSpaceGUID();
        ((gjg)object).Sequence = 0;
        ((gjg)object).fus = mbs2;
        this.MessageDelegator.abc((SFMessageBase)object);
    }

    public boolean eiw() {
        return this.lqi && this.lpr >= 3;
    }
}

