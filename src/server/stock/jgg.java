// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jgg
extends esw {
    protected final asd jM;
    protected final iit anX;
    private double jyS = -1.7976931348623157E308;
    private chv jyT = null;
    private SFGUID aog = null;
    private String jyU = null;
    private int jyV = -1;
    private SFVector3 jyW = null;
    private float jyX = 0.0f;
    private int aop = 0;
    private int aoq = 0;
    private SFGUID anY = null;
    private String anZ = null;
    private SFGUID cLm = null;
    private String cLn = null;
    private String cLo = null;
    private double aoi = 0.0;
    private int jyY = 0;
    private int jyZ = 0;
    private boolean jza = false;
    private boolean hbZ = false;
    private boolean jzb = false;
    private boolean aos = false;
    private boolean jzc = false;
    private int aok = 0;
    private int jzd = 0;
    private SFGUID jze = null;
    private lxg jzf;
    private static final float jzg = 10.0f;
    private asf aZD;
    private double jzh = -1.0;
    private static final double jzi = 30.0;
    private List jzj = kvs.cgy();
    public static final int jzk = 0;
    public static final int jzl = 1;
    public static final int jzm = 2;

    public jgg(asd asd2, iit iit2) {
        this.jM = asd2;
        this.anX = iit2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jzf = new lxg(this);
        this.jzf.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jzf);
    }

    private void bPH() {
        this.anX.bET();
        this.anX.iTi = false;
        this.jyT = null;
        this.anY = null;
        this.anZ = null;
        this.aog = null;
        this.jyU = null;
        this.jyV = -1;
        this.jyW = null;
        this.jyX = 0.0f;
        this.aop = 0;
        this.aoq = 0;
        this.cLm = null;
        this.cLn = null;
        this.cLo = null;
        this.jyY = 0;
        this.aoi = 0.0;
        this.jzb = false;
        this.aos = false;
        this.aok = 0;
        this.jyZ = 0;
        this.jzd = 0;
        this.jza = false;
        this.bPM();
    }

    private void uH() {
        this.anX.bET();
        this.anX.iTi = false;
        this.jyT = null;
        this.jM.De().aU(this.anY);
        this.anY = null;
        this.anZ = null;
        this.aog = null;
        this.jyU = null;
        this.jyV = -1;
        this.jyW = null;
        this.jyX = 0.0f;
        this.aop = 0;
        this.aoq = 0;
        this.cLm = null;
        this.cLn = null;
        this.cLo = null;
        this.jyY = 0;
        this.aoi = 0.0;
        this.jzb = false;
        this.aos = false;
        this.aok = 0;
        this.jyZ = 0;
        this.jzd = 0;
        this.jza = false;
        this.mW(true);
        this.aP(false);
        this.bPM();
        this.bPP();
    }

    public boolean uI() {
        return this.anY != null;
    }

    public boolean kl(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.anY != null && this.anY.equals(sFGUID);
    }

    private boolean bPI() {
        if (this.jza) {
            return true;
        }
        return this.bPJ() > 0;
    }

    public int bPJ() {
        return this.jzf.crS();
    }

    public boolean cA(SFVector3 sFVector3) {
        if (this.bPK()) {
            return false;
        }
        if (this.jzf.crT().isEmpty()) {
            return true;
        }
        for (fot fot2 : this.jzf.crT()) {
            if (fot2.bu() == null || fot2.bu().getPosition() == null) continue;
            SFVector3 sFVector32 = fot2.bu().getPosition();
            sFVector32.subtract(sFVector3);
            float f2 = sFVector32.length();
            if (!(f2 < 10.0f)) continue;
            return false;
        }
        return true;
    }

    public boolean cB(SFVector3 sFVector3) {
        if (this.jyW == null) {
            assert (false);
            return true;
        }
        assert (this.jyX > 0.0f);
        SFVector3 sFVector32 = new SFVector3(this.jyW);
        sFVector32.subtract(sFVector3);
        float f2 = sFVector32.length();
        return (f2 -= this.jyX) < iit.iTz;
    }

    public boolean cC(SFVector3 sFVector3) {
        if (this.jyW == null) {
            assert (false);
            return true;
        }
        assert (this.jyX > 0.0f);
        SFVector3 sFVector32 = new SFVector3(this.jyW);
        sFVector32.subtract(sFVector3);
        float f2 = sFVector32.length();
        return (f2 -= this.jyX) > iit.iTA;
    }

    public boolean bPK() {
        return this.bPJ() >= iit.iTy;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.jzf.doTick(sFGameTime);
        if (this.jzc) {
            return;
        }
        if (!this.jzj.isEmpty() && this.jzf.crS() == this.jzf.crT().size()) {
            for (irv irv2 : this.jzj) {
                this.b(irv2);
            }
            this.jzj.clear();
        }
        if (this.anY != null) {
            this.anX.br(this.anX.bEX() - sFGameTime.FrameTime);
            assert (this.aok != 0);
            if (this.aok == 1) {
                if (this.anX.bEX() - 75600.0 < 0.0) {
                    if (!this.bPI()) {
                        this.dB(7);
                        this.uM();
                        this.uH();
                        return;
                    }
                    this.aok = 2;
                    this.mW(ewv.rR(this.aok));
                    this.jM.c(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
                    this.aP(true);
                    this.bPP();
                }
            } else if (this.aok == 2) {
                if (this.anX.bEX() <= 0.0) {
                    this.aoi = this.MessageDelegator.yx().TotalTime;
                    this.aok = 3;
                    this.mW(ewv.rR(this.aok));
                    this.mV(true);
                    this.mX(true);
                    this.uP();
                    this.aP(true);
                    this.bPO();
                    this.anX.CN(this.jyZ + this.jzd);
                    this.bPP();
                }
            } else if (this.aok == 3) {
                if (this.aoi + 3600.0 < this.MessageDelegator.yx().TotalTime) {
                    if (this.uS() < this.aoq) {
                        if (!this.jzb) {
                            int n2 = this.aoq - this.uS();
                            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_NOT_ENOUGH_WALLS_DESTROYED_ATTACKER, new fsj(Integer.toString(n2)), new fsj(this.jyU));
                            this.jzb = true;
                        }
                        double d2 = this.aoi + 3600.0;
                        if ((d2 += 7200.0) < this.MessageDelegator.yx().TotalTime) {
                            this.mV(false);
                            this.bPM();
                            this.uR();
                            this.uH();
                        }
                    } else {
                        this.aok = 4;
                        this.mW(ewv.rR(this.aok));
                        fsj fsj2 = new fsj(this.jyU);
                        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_ATTACKER, fsj2);
                        this.aP(true);
                        this.bPP();
                    }
                }
            } else {
                assert (this.aok == 4);
                if (this.aoi + 7200.0 + 3600.0 < this.MessageDelegator.yx().TotalTime) {
                    this.mV(false);
                    this.bPM();
                    this.uR();
                    this.uH();
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19969: {
                this.a((chv)sFMessageBase);
                break;
            }
            case 17416: {
                this.a((aru)sFMessageBase);
                break;
            }
            case 19972: {
                this.a((kyo)sFMessageBase);
                break;
            }
            case 19980: {
                this.a((czf)sFMessageBase);
                break;
            }
            case 19981: {
                this.a((ejv)sFMessageBase);
                break;
            }
            case 19983: {
                this.a((eub)sFMessageBase);
                break;
            }
            case 18697: {
                this.a((kqb)sFMessageBase);
                break;
            }
            case 19974: {
                this.a((bri)sFMessageBase);
                break;
            }
            case 19973: {
                this.a((xh)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 19989: {
                this.a((kvc)sFMessageBase);
                break;
            }
            case 17417: {
                this.a((cfz)sFMessageBase);
                break;
            }
            case 17430: {
                this.a((ktz)sFMessageBase);
                break;
            }
            case 17428: {
                this.a((irv)sFMessageBase);
                break;
            }
            case 19992: {
                this.a((akm)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 19994: {
                this.a((eui)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kvc kvc2) {
        lhe lhe2 = (lhe)this.MessageDelegator.a(19990, this.jM.getGUID(), kvc2.cC());
        this.MessageDelegator.a(kvc2, lhe2);
        if (!this.uI()) {
            lhe2.liV = false;
            this.MessageDelegator.w(lhe2);
            return;
        }
        lhe2.liV = true;
        if (this.aok != 1 && this.aok != 2) {
            lhe2.liW = false;
            this.MessageDelegator.w(lhe2);
            return;
        }
        if (kvc2.kLm == 2) {
            lhe2.liW = true;
            lhe2.liX = this.anX.bEX();
            this.anX.br(this.anX.bEX() + kvc2.kLn);
            lhe2.kTI = this.anX.bEX();
        } else if (kvc2.kLm == 3) {
            double d2 = kvc2.kLo - 600.0;
            d2 = izc.d(d2, 0.0, Double.MAX_VALUE);
            double d3 = kvc2.kLo + 600.0 + 1800.0;
            double d4 = this.anX.bEX();
            if (d4 < 60.0) {
                lhe2.liW = false;
                this.MessageDelegator.w(lhe2);
                return;
            }
            double d5 = 10800.0;
            double d6 = d4 + d5;
            if (d6 < d2) {
                lhe2.liW = false;
                this.MessageDelegator.w(lhe2);
                return;
            }
            if (d4 > d3) {
                lhe2.liW = false;
                this.MessageDelegator.w(lhe2);
                return;
            }
            d4 = d3 + Math.random() * 1800.0;
            lhe2.liW = true;
            lhe2.liX = this.anX.bEX();
            this.anX.br(d4);
            lhe2.kTI = this.anX.bEX();
        } else {
            assert (kvc2.kLm == 1);
            if (this.anX.bEX() <= kvc2.kLo) {
                lhe2.liW = true;
                lhe2.liX = this.anX.bEX();
                this.anX.br(this.anX.bEX() + kvc2.kLn);
                lhe2.kTI = this.anX.bEX();
            } else {
                lhe2.liW = false;
                lhe2.liX = this.anX.bEX();
                lhe2.kTI = this.anX.bEX();
            }
        }
        this.MessageDelegator.w(lhe2);
        if (lhe2.liW) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_COUTDOWN_TIME_EXTENDED, new fsj(kvc2.elf));
            this.aP(true);
            lbd lbd2 = (lbd)this.MessageDelegator.a(19993, this.jM.getGUID(), this.anY);
            lbd2.kTH = this.MessageDelegator.yx().TotalTime;
            lbd2.kTI = this.anX.bEX();
            lbd2.elf = kvc2.elf;
            this.MessageDelegator.w(lbd2);
        }
    }

    private void a(lpv lpv2) {
        if (lpv2.lqO == 19991) {
            this.k(lpv2);
            return;
        }
        switch (lpv2.cpb()) {
            case 17415: {
                if (this.jyT == null) break;
                this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.uH();
                return;
            }
            default: {
                super.receiveMessage(lpv2);
            }
        }
    }

    private void a(ejv ejv2) {
        gex gex2 = (gex)this.MessageDelegator.a(19982, this.getGUID(), ejv2.cC());
        this.MessageDelegator.a(ejv2, gex2);
        if (!this.uI()) {
            gex2.cW = 3;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (!this.jM.bL(ejv2.mD)) {
            gex2.cW = 1;
            this.MessageDelegator.w(gex2);
            return;
        }
        bxt bxt2 = this.jM.bQ(ejv2.mD);
        assert (bxt2 != null);
        if (!bxt2.YP().canPlaceSiegeStone()) {
            gex2.cW = 2;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (this.bPK()) {
            gex2.cW = 5;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (this.aok != 1) {
            gex2.cW = 4;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (this.jze != null) {
            gex2.cW = 7;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (!this.cA(ejv2.fpC)) {
            gex2.cW = 6;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (this.cB(ejv2.fpC)) {
            gex2.cW = 8;
            this.MessageDelegator.w(gex2);
            return;
        }
        if (this.cC(ejv2.fpC)) {
            gex2.cW = 9;
            this.MessageDelegator.w(gex2);
            return;
        }
        this.jze = ejv2.mD;
        gex2.cW = 10;
        this.MessageDelegator.w(gex2);
    }

    private void a(eub eub2) {
        if (this.jze == null) {
            assert (false);
            return;
        }
        if (!this.jze.equals(eub2.mD)) {
            assert (false);
            return;
        }
        if (!this.uI()) {
            this.jze = null;
            assert (false);
            return;
        }
        if (this.aok != 1) {
            this.jze = null;
            assert (false);
            return;
        }
        if (!hsj.bvJ().isDescendant(eub2.fpD, lft.lfa)) {
            this.jze = null;
            assert (false);
            return;
        }
        String string = hsj.bvJ().getName(eub2.fpD);
        string = string.toLowerCase();
        assert (string.endsWith(" item"));
        String string2 = string.replace(" item", "");
        int n2 = hsj.bvJ().getType(string2);
        assert (n2 > 0);
        this.jzf.i(n2, eub2.fBa);
        bxt bxt2 = this.jM.bQ(this.jze);
        if (bxt2 == null) {
            this.jze = null;
            assert (false);
            return;
        }
        fsj fsj2 = new fsj(hip.cb(eub2.fBa));
        hbe hbe2 = lft.Jo(n2);
        fsj fsj3 = bxt2.YQ();
        fsj fsj4 = bxt2.YU();
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACED, fsj3, fsj4, hbe2, fsj2);
        this.jze = null;
        if (this.bPK() && this.aok == 1) {
            jop jop2 = (jop)this.MessageDelegator.a(19988, this.jM.getGUID(), this.anY);
            jop2.L = this.jM.getGUID();
            jop2.jMV = this.bPJ();
            this.MessageDelegator.w(jop2);
            this.aok = 2;
            this.mW(ewv.rR(this.aok));
            this.jM.c(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_SIEGESTONE_PLACEMENT_OVER);
            this.bPP();
        }
        this.jzd = (int)((float)this.jzd + ((cex)hsj.bvJ().pi(eub2.fpD)).acZ());
        this.aP(true);
    }

    private void a(chv chv2) {
        assert (chv2.SE() != null);
        assert (chv2.AY() != null);
        if (this.anX.iTi) {
            this.a(chv2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED);
            return;
        }
        if (this.anY != null || this.anX.uI()) {
            this.a(chv2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING);
            return;
        }
        if (chv2.SE() == null || chv2.AY() == null) {
            this.a(chv2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.jM.bR(chv2.SE());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.a(chv2, sFClanConquestOperationsResult);
            return;
        }
        this.cLm = chv2.SE();
        bxt bxt2 = this.jM.bQ(this.cLm);
        assert (bxt2 != null);
        this.cLn = bxt2.us();
        this.cLo = bxt2.ut();
        this.anX.iTi = true;
        this.jyT = chv2;
        fjy fjy2 = (fjy)this.MessageDelegator.a(17415, this.getGUID(), chv2.AY());
        fjy2.mP(true);
        fjy2.j(17415);
        this.MessageDelegator.w(fjy2);
    }

    private void a(aru aru2) {
        if (this.jyT == null) {
            assert (false);
            return;
        }
        if (!aru2.Cv()) {
            assert (false);
            this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.uH();
            return;
        }
        assert (aru2.el() != null);
        if (aru2.nu() == null) {
            if (this.jyS + iit.iTq < this.MessageDelegator.yx().TotalTime) {
                this.kR(aru2.el());
            } else {
                this.a(this.jyT, SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER);
                this.uH();
            }
            return;
        }
        if (!this.jM.De().al(aru2.nu())) {
            this.a(this.jyT, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR);
            this.uH();
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.jM.bR(this.jyT.SE());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.a(this.jyT, sFClanConquestOperationsResult);
            return;
        }
        int n2 = this.jM.Da().Qm();
        this.jyZ = aru2.pd() * 10;
        if (this.jyZ < 20000) {
            this.jyZ = 20000;
        }
        if (n2 < 1 && !this.jM.w(lft.las, this.jyZ)) {
            this.a(this.jyT, SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT);
            this.uH();
            return;
        }
        this.jzd = (int)((cex)hsj.bvJ().pi(lft.leX)).acZ();
        this.jza = n2 > 0;
        bxt bxt2 = this.jM.bQ(this.jyT.SE());
        assert (bxt2 != null);
        this.jM.De().am(aru2.nu());
        this.jyV = aru2.pd();
        this.jyW = aru2.zl();
        this.jyX = aru2.zn();
        this.aop = aru2.Cw();
        this.aoq = aru2.Cx();
        this.aoi = this.MessageDelegator.yx().TotalTime;
        this.jyU = aru2.pe();
        this.aog = aru2.el();
        bhu bhu2 = (bhu)this.MessageDelegator.a(19971, this.getGUID(), aru2.nu());
        bhu2.cS(aru2.el());
        bhu2.cR(this.jM.getGUID());
        bhu2.dL(this.jM.oP());
        bhu2.J(this.aoi);
        bhu2.cT(this.jyT.SE());
        bhu2.dM(bxt2.us());
        bhu2.dN(bxt2.ut());
        bhu2.hJ(bxt2.YP().ordinal());
        bhu2.g(this.jM.Dk());
        bhu2.j(19971);
        SFVector3[] sFVector3Array = new SFVector3[this.jM.Da().Qm()];
        String[] stringArray = new String[this.jM.Da().Qm()];
        int[] nArray = new int[this.jM.Da().Qm()];
        int n3 = 0;
        for (bbv bbv2 : this.jM.Da().Qq()) {
            sFVector3Array[n3] = bbv2.zl();
            stringArray[n3] = bbv2.pe();
            nArray[n3] = (int)bbv2.Im();
            ++n3;
        }
        bhu2.j(stringArray);
        bhu2.b(sFVector3Array);
        bhu2.k(nArray);
        bhu2.cz(this.jza);
        bhu2.hK(this.jyZ);
        this.MessageDelegator.w(bhu2);
    }

    private void a(kyo kyo2) {
        if (!kyo2.Cv()) {
            if (!this.jza) {
                this.jM.y(lft.las, this.jyZ);
                this.anX.bET();
            }
            switch (kyo2.akV()) {
                case 2: 
                case 3: {
                    this.a(this.jyT, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE);
                    break;
                }
                case 1: {
                    this.a(this.jyT, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR);
                    break;
                }
                case 4: {
                    bjj bjj2 = (bjj)this.MessageDelegator.a(19970, this.getGUID(), this.jyT.cC());
                    this.MessageDelegator.a(this.jyT, bjj2);
                    bjj2.hU(SFClanConquestOperationsResult.OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE.ordinal());
                    bjj2.cR(false);
                    bjj2.K(kyo2.ciu());
                    this.MessageDelegator.w(bjj2);
                    break;
                }
                default: {
                    this.a(this.jyT, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE);
                }
            }
            this.uH();
            this.jM.De().nD();
            return;
        }
        this.anY = kyo2.nu();
        this.anZ = kyo2.oP();
        assert (this.anY != null);
        assert (this.anZ != null);
        double d2 = izc.d(this.MessageDelegator.yx().TotalTime - this.aoi, 0.0, Double.MAX_VALUE);
        this.anX.br(79200.0 - d2);
        this.jM.De().nD();
        this.aok = 1;
        this.mW(ewv.rR(this.aok));
        this.bPN();
        this.a(this.jyT, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
        this.aP(true);
        this.bPP();
        this.Fb(Filters$ChallengeStatusFilters.Active.ordinal());
        if (!this.jza) {
            jot[] jotArray = new jot[]{new jot(lft.las, this.jyZ, false)};
            aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
            aaa2.L = this.jM.getGUID();
            aaa2.ObjectType = 4;
            aaa2.abF = jotArray;
            aaa2.abE = this.anY;
            this.MessageDelegator.w(aaa2);
        }
    }

    private void a(akm akm2) {
        if (!akm2.fm) {
            this.uH();
            if (this.aZD != null) {
                clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), this.aZD.cC());
                clz2.bu = this.aZD.bu;
                clz2.bT = this.getGUID();
                clz2.jR = this.aZD.jR;
                clz2.fm = false;
                this.MessageDelegator.d(clz2);
                this.aZD = null;
            }
            return;
        }
        this.mW(ewv.rR(this.aok));
        this.jzc = false;
        if (this.aZD != null) {
            clz clz3 = (clz)this.MessageDelegator.a(7180, this.getGUID(), this.aZD.cC());
            clz3.bu = this.aZD.bu;
            clz3.bT = this.getGUID();
            clz3.jR = this.aZD.jR;
            clz3.fm = true;
            this.MessageDelegator.d(clz3);
            this.aZD = null;
        }
    }

    private void a(czf czf2) {
        if (this.anY == null) {
            return;
        }
        if (!this.anY.equals(czf2.cC())) {
            return;
        }
        if (czf2.eiq == this.aop && czf2.eir == this.aoq) {
            return;
        }
        this.aop = czf2.eiq;
        this.aoq = czf2.eir;
        if (this.aop > 0) {
            this.aP(true);
            float f2 = (float)this.aoq / (float)this.aop;
            if (this.aoq <= this.uS()) {
                if (!this.aos) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_ENOUGH_WALLS_DESTROYED, new fsj(this.jyU));
                    this.aos = true;
                } else {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_ATTACKER_ENOUGH_WALLS_DESTROYED_RUBBING_IT, new fsj(this.jyU));
                }
            } else {
                int n2 = this.aoq - this.uS();
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_DEFENDER_WALL_DESTROYED, new fsj(this.jyU), new fsj(Integer.toString(n2)));
            }
        }
    }

    private void a(chv chv2, SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        bjj bjj2 = (bjj)this.MessageDelegator.a(19970, this.getGUID(), chv2.cC());
        this.MessageDelegator.a(chv2, bjj2);
        bjj2.hU(sFClanConquestOperationsResult.ordinal());
        bjj2.hV(this.jyZ);
        bjj2.K(this.jyS + iit.iTq - this.MessageDelegator.yx().TotalTime);
        this.MessageDelegator.w(bjj2);
    }

    private void kR(SFGUID sFGUID) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(true);
        gaq2.ai(this.jM.getGUID());
        gaq2.bM(this.jM.oP());
        gaq2.j(1);
        gaq2.mP(true);
        gaq2.jU(false);
        gaq2.jV(true);
        this.MessageDelegator.w(gaq2);
    }

    private int uS() {
        if (this.aop <= 0) {
            return 0;
        }
        int n2 = (int)((double)this.aop * 0.5);
        int n3 = this.aop - n2;
        return izc.w(n3, 0, this.aop);
    }

    private boolean bPL() {
        int n2 = this.uS();
        return this.aoq <= n2;
    }

    private void aP(boolean bl2) {
        lxy lxy2 = this.aO(bl2);
        this.jM.n(lxy2);
    }

    private void a(bxt bxt2, boolean bl2) {
        SFGUID sFGUID = new SFGUID(bxt2.uD(), bvd.cYz.getObjectSpaceGUID(), bvd.cYz.getObjectGUID());
        lxy lxy2 = this.aO(bl2);
        lxy2.hD(sFGUID);
        this.MessageDelegator.w(lxy2);
    }

    private lxy aO(boolean bl2) {
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.gdd = this.jyY;
        lxy2.aYW = this.aoq;
        lxy2.aYV = this.aop;
        lxy2.lBr = this.uS();
        lxy2.gcX = true;
        lxy2.lzE = this.jza;
        if (!bl2) {
            return lxy2;
        }
        lxy2.gda = this.jyU;
        lxy2.gdb = this.jyW;
        lxy2.gdc = this.jyV;
        lxy2.gcX = true;
        lxy2.aoi = this.aoi;
        if (this.aok == 1) {
            lxy2.gcY = 3600.0;
        } else if (this.aok == 2) {
            lxy2.gcY = this.anX.bEX();
            lxy2.aoi = this.MessageDelegator.yx().TotalTime;
        } else if (this.aok == 3) {
            lxy2.gcY = 3600.0;
        } else {
            assert (this.aok == 4);
            lxy2.gcY = 10800.0;
        }
        if (!this.jzf.crT().isEmpty()) {
            int[] nArray = new int[this.jzf.crT().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.jzf.crT().size()];
            int n2 = 0;
            for (fot fot2 : this.jzf.crT()) {
                nArray[n2] = fot2.br();
                sFVector3Array[n2] = fot2.bu().getPosition();
                ++n2;
            }
            lxy2.kJg = sFVector3Array;
            lxy2.lzD = nArray;
        } else {
            lxy2.kJg = null;
            lxy2.lzD = null;
        }
        return lxy2;
    }

    protected void dB(int n2) {
        bri bri2 = (bri)this.MessageDelegator.a(19974, this.getGUID(), this.anY);
        bri2.LZ = n2;
        this.MessageDelegator.w(bri2);
    }

    private void uM() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.Lost.ordinal());
    }

    private void Fb(int n2) {
        jib jib2 = (jib)this.MessageDelegator.a(3600, this.getGUID(), bvd.cZm);
        jib2.jAL = this.cLm;
        jib2.kV = this.cLn;
        jib2.kW = this.cLo;
        jib2.Ma = this.jM.getGUID();
        jib2.ctn = this.jM.oP();
        jib2.jAM = this.anY;
        jib2.jAN = this.anZ;
        jib2.kb = this.aog;
        jib2.fG = this.jyU;
        jib2.glw = n2;
        jib2.ai = this.jM.Dk();
        this.MessageDelegator.w(jib2);
        if (n2 != Filters$ChallengeStatusFilters.Active.ordinal()) {
            this.jM.Dl();
        }
    }

    private void mV(boolean bl2) {
        for (SFGUID sFGUID : this.jM.Da().Qp()) {
            this.anX.w(sFGUID, bl2);
        }
    }

    public void mW(boolean bl2) {
        for (SFGUID sFGUID : this.jM.Da().Qp()) {
            this.anX.x(sFGUID, bl2);
        }
    }

    private void mX(boolean bl2) {
        this.jzf.pw(bl2);
    }

    private void bPM() {
        this.jzf.bPM();
    }

    private void bPN() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(Math.round(22.0));
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = new fsj(this.jyU);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED, fsj2, fsj3, fsj4, fsj5);
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_INITIATED_GLOBAL, fsj2, fsj3, fsj4, fsj5);
    }

    protected void uP() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(1.0);
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = new fsj(this.jyU);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_ATTACK_START, fsj2, fsj3, fsj4, fsj5);
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_ATTACK_START_GLOBAL, fsj2, fsj3, fsj5);
    }

    private void uR() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, fsj2, fsj3);
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_GLOBAL, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.TimeOut.ordinal());
    }

    private void a(kqb kqb2) {
        if (kqb2.ac() == 1) {
            if (kqb2.Cv()) {
                this.a(this.jyT, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
                this.jyS = this.MessageDelegator.yx().TotalTime;
                this.uH();
                this.a(kqb2.pf(), 2, kqb2.el(), kqb2.pe(), false);
            } else {
                this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.uH();
            }
        } else assert (kqb2.Cv());
    }

    private void a(int n2, int n3, SFGUID sFGUID, String string, boolean bl2) {
        ian ian2 = (ian)this.MessageDelegator.a(3601, this.getGUID(), bvd.cZm);
        ian2.Ma = this.jM.getGUID();
        ian2.ctn = this.jM.oP();
        ian2.ai = this.jM.Dk();
        ian2.bT = sFGUID;
        ian2.dT = string;
        ian2.iHY = n3;
        ian2.ObjectType = n2;
        ian2.iHZ = bl2;
        this.MessageDelegator.w(ian2);
    }

    private void a(bri bri2) {
        if (this.anY != null) {
            if (bri2.LZ == 5) {
                this.uN();
            } else {
                this.uO();
                if (!this.jza) {
                    this.jM.y(lft.las, this.jyZ);
                    jot[] jotArray = new jot[]{new jot(lft.las, this.jyZ, true)};
                    aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
                    aaa2.L = this.jM.getGUID();
                    aaa2.ObjectType = 4;
                    aaa2.abF = jotArray;
                    aaa2.abE = this.anY;
                    this.MessageDelegator.w(aaa2);
                }
            }
        }
        this.mV(false);
        this.uH();
    }

    private void a(eui eui2) {
        aju aju2 = (aju)this.MessageDelegator.a(19995, this.GUID, eui2.cC());
        if (this.jyZ > 0) {
            this.jM.y(lft.las, this.jyZ);
            jot[] jotArray = new jot[]{new jot(lft.las, this.jyZ, true)};
            aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.GUID, bvd.cZm);
            aaa2.L = this.jM.getGUID();
            aaa2.ObjectType = 4;
            aaa2.abF = jotArray;
            aaa2.abE = this.anY;
            this.MessageDelegator.w(aaa2);
        }
        if (eui2.el() != null && this.jM.Dj().jX(eui2.el()) || eui2.aIl() == 0 && this.anY != null) {
            eui2.hD(this.anY);
            eui2.l(this.jM.getGUID());
            this.MessageDelegator.w(eui2);
        }
        this.mV(false);
        this.uH();
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ADMIN_GLOBAL, new fsj("Challenge aborted due to administrator intervention!"));
        aju2.aM(2);
        this.MessageDelegator.w(aju2);
    }

    private void uN() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (!this.jza) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_PEACE_TREATY_ATTACKER_NO_CITIES, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_GLOBAL, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.PeaceTreaty.ordinal());
    }

    private void uO() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (!this.jza) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_WON_ATTACKER_NO_CITIES, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.Won.ordinal());
    }

    protected void a(fot fot2) {
        if (this.uI()) {
            if (this.jzf.crT().isEmpty()) {
                // empty if block
            }
            this.aP(true);
        }
    }

    protected void b(fot fot2) {
        if (this.aok > 2) {
            fot2.aG(false);
        }
    }

    protected void c(fot fot2) {
        fsj fsj2 = new fsj(hip.cb(fot2.bu().Js()));
        if (this.anY == null) {
            return;
        }
        if (!this.jza && this.jzf.crS() < 1) {
            this.dB(8);
            this.uM();
            this.mV(false);
            this.bPM();
            this.uH();
            return;
        }
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CHALLENGE_SIGE_STONE_LOST, lft.Jo(fot2.br()), fsj2);
        jyr jyr2 = (jyr)this.MessageDelegator.a(19986, this.getGUID(), this.anY);
        jyr2.jVV = fot2.getGUID();
        this.MessageDelegator.w(jyr2);
        this.aP(true);
    }

    private void a(xh xh2) {
        assert (this.jM.bT(xh2.el()));
        if (this.anY == null) {
            return;
        }
        this.jyY += xh2.pd();
        this.a(xh2.el(), xh2.pe(), this.anY, this.anZ, xh2.pf());
        fsj fsj2 = new fsj(xh2.pe());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_LOST, fsj2);
        if (this.jyY < this.jyV) {
            this.aP(true);
            return;
        }
        this.dB(2);
        this.uM();
        this.mV(false);
        this.uH();
    }

    protected void a(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n2) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(false);
        gaq2.ai(sFGUID2);
        gaq2.bM(string2);
        gaq2.j(2);
        gaq2.mP(true);
        gaq2.jU(false);
        gaq2.jV(true);
        this.MessageDelegator.w(gaq2);
        this.a(n2, 1, sFGUID, string, true);
    }

    private void bPO() {
        if (this.anY == null) {
            assert (false);
            return;
        }
        if (this.bPJ() <= 0 || this.jzf.crT().isEmpty()) {
            return;
        }
        ksh ksh2 = (ksh)this.MessageDelegator.a(19987, this.jM.getGUID(), this.anY);
        int[] nArray = new int[this.jzf.crT().size()];
        SFVector3[] sFVector3Array = new SFVector3[this.jzf.crT().size()];
        SFGUID[] sFGUIDArray = new SFGUID[this.jzf.crT().size()];
        int n2 = 0;
        for (fot fot2 : this.jzf.crT()) {
            nArray[n2] = fot2.br();
            if (fot2.bu() != null && fot2.bu().Js() != null) {
                sFVector3Array[n2] = fot2.bu().getPosition();
            } else {
                assert (false);
                sFVector3Array[n2] = new SFVector3();
            }
            sFGUIDArray[n2] = fot2.getGUID();
            ++n2;
        }
        ksh2.kJf = sFGUIDArray;
        ksh2.kJg = sFVector3Array;
        ksh2.kJh = nArray;
        this.MessageDelegator.w(ksh2);
    }

    public void bU(SFGUID sFGUID) {
        if (this.anY == null) {
            return;
        }
        assert (this.jza);
        if (this.jM.Da().Qm() > 1) {
            return;
        }
        this.dB(6);
        this.uM();
        this.mV(false);
        this.bPM();
        this.uH();
    }

    public void c(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void d(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        this.jzf.nd(bxt2.YO());
        if (bxt2.uC()) {
            this.a(bxt2, false);
        }
    }

    public void a(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void be(SFGUID sFGUID) {
        if (this.anY == null) {
            return;
        }
        if (!this.anY.equals(sFGUID)) {
            return;
        }
        this.dB(5);
        this.uN();
        this.mV(false);
        this.bPM();
        this.uH();
    }

    public void ee() {
        if (!this.uI()) {
            return;
        }
        this.dB(9);
        this.uM();
        this.mV(false);
        this.bPM();
        this.uH();
    }

    private void a(cfz cfz2) {
        if (this.jzf.nd(cfz2.kT)) {
            // empty if block
        }
    }

    private void a(ktz ktz2) {
        if (this.jzf.r(ktz2.kT, ktz2.kKJ)) {
            // empty if block
        }
    }

    private void a(irv irv2) {
        if (this.jzc) {
            this.jzj.add(irv2);
            return;
        }
        this.b(irv2);
    }

    private void b(irv irv2) {
        cch cch2 = (cch)this.MessageDelegator.a(17429, this.jM.getGUID(), irv2.cC());
        this.MessageDelegator.a(irv2, cch2);
        if (this.anY == null) {
            cch2.azf = 21;
            this.MessageDelegator.w(cch2);
            return;
        }
        if (irv2.eKK == null || !this.jM.getGUID().equals(irv2.eKK)) {
            cch2.azf = 14;
            this.MessageDelegator.w(cch2);
            return;
        }
        fot fot2 = this.jzf.a(irv2.fip, irv2.eKK, irv2.qo);
        if (fot2 != null) {
            cch2.azf = 1;
            cch2.aik = fot2.tj();
            cch2.ain = fot2.th();
            cch2.qo = fot2.wC();
            cch2.azg = fot2.ta();
        } else {
            cch2.azf = 21;
        }
        this.MessageDelegator.w(cch2);
    }

    private void a(asf asf2) {
        this.b((lwd)asf2.aH);
        if (!this.jzc) {
            clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
            clz2.bu = asf2.bu;
            clz2.bT = this.getGUID();
            clz2.jR = asf2.jR;
            clz2.fm = true;
            this.MessageDelegator.d(clz2);
        } else {
            this.aZD = asf2;
        }
    }

    public void b(lwd lwd2) {
        if (lwd2 == null) {
            dkh.c(5, "SFClanConquestAttackerManager_New", "restoreAll: Object is null for " + this.jM);
            assert (false);
            return;
        }
        if (lwd2.aok == 0) {
            return;
        }
        if (lwd2.aok > 4) {
            assert (false);
            return;
        }
        if (lwd2.aok > 2) {
            this.anX.bEU();
            return;
        }
        this.jzc = true;
        this.aok = lwd2.aok;
        assert (this.jzf != null);
        if (lwd2.lzC != null && lwd2.lzC.length > 0) {
            assert (lwd2.kJg != null);
            assert (lwd2.kJg.length == lwd2.lzC.length);
            assert (lwd2.lzD != null);
            assert (lwd2.lzD.length == lwd2.lzC.length);
            if (lwd2.kJg == null || lwd2.lzD == null) {
                dkh.c(5, "SFClanConquestAttackerManager_New", "restoreAll() Store.SiegeStonePositions==null || Store.SiegeStoneResourceTypes == null");
                return;
            }
            if (lwd2.lzC.length != lwd2.kJg.length || lwd2.lzD.length != lwd2.kJg.length) {
                dkh.c(5, "SFClanConquestAttackerManager_New", "restoreAll() Store.SiegeStoneNames.length != Store.SiegeStonePositions.length || Store.SiegeStoneResourceTypes.length != Store.SiegeStonePositions.length");
                return;
            }
            for (int i2 = 0; i2 < lwd2.lzC.length; ++i2) {
                this.jzf.b(lwd2.lzD[i2], lwd2.kJg[i2], lwd2.lzC[i2]);
            }
        }
        this.aog = lwd2.aog;
        this.jyU = lwd2.jyU;
        this.aop = lwd2.lzG;
        this.aoq = lwd2.lzG;
        this.jza = lwd2.lzE;
        this.jyZ = lwd2.lzF;
        this.jyV = lwd2.jyV;
        this.jyY = lwd2.jyY;
        this.jyX = lwd2.jyX;
        this.jyW = lwd2.jyW;
        this.cLm = lwd2.cLm;
        this.cLn = lwd2.cLn;
        this.cLo = lwd2.cLo;
        this.anY = lwd2.anY;
        this.anZ = lwd2.anZ;
        assert (this.cLm != null);
        if (this.aok == 1 || this.aok == 2) {
            this.anX.br(lwd2.cLq);
            this.aoi = this.MessageDelegator.yx().TotalTime - (79200.0 - lwd2.cLq);
        } else assert (false);
        bqj bqj2 = (bqj)this.MessageDelegator.a(19991, this.jM.getGUID(), this.anY);
        bqj2.jse = true;
        bqj2.aog = this.aog;
        bqj2.Ma = this.jM.getGUID();
        bqj2.ctn = this.jM.oP();
        bqj2.cLm = this.cLm;
        bqj2.cLn = this.cLn;
        bqj2.cLo = this.cLo;
        bqj2.cLl = this.jM.Dk();
        bqj2.cLp = SFClanAccessLevelType.General.ordinal();
        bqj2.cts = this.aoi;
        bqj2.aod = this.jza;
        bqj2.aoe = this.jyZ;
        bqj2.aok = this.aok;
        bqj2.cLq = this.anX.bEX();
        SFVector3[] sFVector3Array = new SFVector3[this.jM.Da().Qm()];
        String[] stringArray = new String[this.jM.Da().Qm()];
        int[] nArray = new int[this.jM.Da().Qm()];
        int n2 = 0;
        for (bbv bbv2 : this.jM.Da().Qq()) {
            sFVector3Array[n2] = bbv2.zl();
            stringArray[n2] = bbv2.pe();
            nArray[n2] = (int)bbv2.Im();
            ++n2;
        }
        bqj2.aom = stringArray;
        bqj2.aol = sFVector3Array;
        bqj2.aon = nArray;
        this.MessageDelegator.w(bqj2);
    }

    private void k(lpv lpv2) {
        dkh.c(5, "SFClanConquestAttackerManager_New", "handleFailedConquestClanChallengePersistenceRestoreRequestMessage() FAILED IN SENDING");
        this.bPH();
        if (this.aZD != null) {
            clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), this.aZD.cC());
            clz2.bu = this.aZD.bu;
            clz2.bT = this.getGUID();
            clz2.jR = this.aZD.jR;
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
            this.aZD = null;
        }
        this.jzc = false;
    }

    public void a(lwd lwd2) {
        if (hip.bqA()) {
            return;
        }
        lwd2.L = this.jM.getGUID();
        lwd2.aok = this.aok;
        lwd2.cLq = this.anX.bEX();
        lwd2.aog = this.aog;
        lwd2.jyU = this.jyU;
        lwd2.aop = this.aop;
        lwd2.lzG = this.aoq;
        lwd2.lzE = this.jza;
        lwd2.lzF = this.jyZ;
        lwd2.jyV = this.jyV;
        lwd2.jyY = this.jyY;
        lwd2.jyX = this.jyX;
        lwd2.jyW = this.jyW;
        lwd2.cLm = this.cLm;
        lwd2.cLn = this.cLn;
        lwd2.cLo = this.cLo;
        lwd2.anY = this.anY;
        lwd2.anZ = this.anZ;
        if (!this.jzf.crT().isEmpty()) {
            String[] stringArray = new String[this.jzf.crT().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.jzf.crT().size()];
            int[] nArray = new int[this.jzf.crT().size()];
            int n2 = 0;
            for (fot fot2 : this.jzf.crT()) {
                stringArray[n2] = fot2.wC();
                sFVector3Array[n2] = fot2.tg();
                nArray[n2] = fot2.br();
                ++n2;
            }
            lwd2.lzC = stringArray;
            lwd2.kJg = sFVector3Array;
            lwd2.lzD = nArray;
        } else {
            lwd2.lzC = null;
            lwd2.kJg = null;
            lwd2.lzD = null;
        }
    }

    public void bPP() {
        Object object;
        if (hip.bqA()) {
            return;
        }
        lwd lwd2 = new lwd();
        lwd2.L = this.jM.getGUID();
        lwd2.aok = this.aok;
        lwd2.cLq = this.anX.bEX();
        lwd2.aog = this.aog;
        lwd2.jyU = this.jyU;
        lwd2.aop = this.aop;
        lwd2.lzG = this.aoq;
        lwd2.lzE = this.jza;
        lwd2.lzF = this.jyZ;
        lwd2.jyV = this.jyV;
        lwd2.jyY = this.jyY;
        lwd2.jyX = this.jyX;
        lwd2.jyW = this.jyW;
        lwd2.cLm = this.cLm;
        lwd2.cLn = this.cLn;
        lwd2.cLo = this.cLo;
        lwd2.anY = this.anY;
        lwd2.anZ = this.anZ;
        if (!this.jzf.crT().isEmpty()) {
            object = new String[this.jzf.crT().size()];
            SFVector3[] sFVector3Array = new SFVector3[this.jzf.crT().size()];
            int[] nArray = new int[this.jzf.crT().size()];
            int n2 = 0;
            for (fot fot2 : this.jzf.crT()) {
                object[n2] = fot2.wC();
                sFVector3Array[n2] = fot2.tg();
                nArray[n2] = fot2.br();
                ++n2;
            }
            lwd2.lzC = object;
            lwd2.kJg = sFVector3Array;
            lwd2.lzD = nArray;
        } else {
            lwd2.lzC = null;
            lwd2.kJg = null;
            lwd2.lzD = null;
        }
        object = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ((ab)object).a(SFPersistenceStorableCategory.CLAN_CONQUEST);
        ((ab)object).aG = this.jM.ed().getObjectSpaceGUID();
        ((ab)object).Sequence = 0;
        ((ab)object).aH = lwd2;
        this.MessageDelegator.d((SFMessageBase)object);
    }

    public boolean bPQ() {
        return this.jza && this.aok >= 3;
    }
}

