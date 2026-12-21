// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lbr
extends esw {
    private asd jM = null;
    private iit anX = null;
    private SFGUID anY = null;
    private String anZ = null;
    private boolean gde = false;
    private SFGUID kUl = null;
    private bxt kUm = null;
    private double aoi = 0.0;
    private int jyV = -1;
    private int jyY = 0;
    private int jyZ = 0;
    private chv jyT = null;
    private aru kUn = null;
    private static final int iTm = 1;
    private static final int iTn = 2;
    private int aok = 0;
    private double jyS = -1.7976931348623157E308;
    public static final int jzk = 0;
    public static final int jzm = 1;
    public static final int jzl = 2;

    private void uH() {
        if (this.kUl != null && this.gde) {
            this.anX.y(this.kUl, false);
        }
        this.anX.bET();
        this.anX.iTi = false;
        this.jyT = null;
        this.kUn = null;
        this.anY = null;
        this.anZ = null;
        this.jyV = -1;
        this.jyY = 0;
        this.aoi = 0.0;
        this.aok = 0;
        this.kUm = null;
        this.kUl = null;
        this.gde = false;
        this.jyZ = 0;
        this.aP(false);
    }

    public lbr(asd asd2, iit iit2) {
        this.jM = asd2;
        this.anX = iit2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.anY != null) {
            assert (this.aok != 0);
            if (this.aok == 5) {
                if (this.aoi + iit.iTo < this.MessageDelegator.yx().TotalTime) {
                    this.aok = 6;
                    this.aoi += iit.iTo;
                    fsj fsj2 = new fsj(this.kUn.pe());
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_VULNERABLE_ATTACKER, fsj2);
                    this.aP(true);
                }
            } else {
                assert (this.aok == 6);
                if (this.aoi + iit.iTp < this.MessageDelegator.yx().TotalTime) {
                    this.mV(false);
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
            case 19976: {
                this.a((ihn)sFMessageBase);
                break;
            }
            case 19974: {
                this.a((bri)sFMessageBase);
                break;
            }
            case 18697: {
                this.a((kqb)sFMessageBase);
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lpv lpv2) {
        switch (lpv2.cpb()) {
            case 17415: {
                if (this.jyT == null) break;
                this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR, false);
                this.uH();
                return;
            }
            default: {
                super.receiveMessage(lpv2);
            }
        }
    }

    public boolean uI() {
        return this.anY != null;
    }

    private void a(chv chv2) {
        assert (chv2.SE() != null);
        assert (chv2.AY() != null);
        if (this.anX.iTi) {
            this.a(chv2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED, false);
            return;
        }
        if (this.anY != null || this.jM.Dj().uI()) {
            this.a(chv2, SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING, false);
            return;
        }
        if (chv2.SE() == null || chv2.AY() == null) {
            this.a(chv2, SFClanConquestOperationsResult.GENERIC_ERROR, false);
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.jM.bR(chv2.SE());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.a(chv2, sFClanConquestOperationsResult, false);
            return;
        }
        this.kUm = this.jM.bQ(chv2.SE());
        assert (this.kUm != null);
        this.anX.iTi = true;
        this.jyT = chv2;
        fjy fjy2 = (fjy)this.MessageDelegator.a(17415, this.getGUID(), chv2.AY());
        fjy2.mP(true);
        fjy2.j(17415);
        this.MessageDelegator.w(fjy2);
    }

    private void a(chv chv2, SFClanConquestOperationsResult sFClanConquestOperationsResult, boolean bl2) {
        bjj bjj2 = (bjj)this.MessageDelegator.a(19970, this.getGUID(), chv2.cC());
        this.MessageDelegator.a(chv2, bjj2);
        bjj2.hU(sFClanConquestOperationsResult.ordinal());
        bjj2.cR(bl2);
        bjj2.hV(this.jyZ);
        bjj2.K(this.jyS + iit.iTq - this.MessageDelegator.yx().TotalTime);
        this.MessageDelegator.w(bjj2);
    }

    private void a(aru aru2) {
        if (this.jyT == null) {
            assert (false);
            return;
        }
        if (!aru2.Cv()) {
            assert (false);
            this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR, false);
            this.uH();
            return;
        }
        assert (aru2.el() != null);
        if (aru2.nu() == null) {
            if (this.jyS + iit.iTq < this.MessageDelegator.yx().TotalTime) {
                this.kR(aru2.el());
            } else {
                this.a(this.jyT, SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER, false);
                this.uH();
            }
            return;
        }
        if (!this.jM.De().al(aru2.nu())) {
            this.a(this.jyT, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR, false);
            this.uH();
            return;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.jM.bR(this.jyT.SE());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            this.a(this.jyT, sFClanConquestOperationsResult, false);
            return;
        }
        int n2 = this.jM.Da().Qm();
        this.jyZ = aru2.pd() * 10;
        if (this.jyZ < 20000) {
            this.jyZ = 20000;
        }
        if (n2 < 1) {
            if (!this.jM.w(lft.las, this.jyZ)) {
                this.a(this.jyT, SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, false);
                this.uH();
                return;
            }
            this.anX.CN(this.jyZ);
        }
        this.gde = n2 < 1;
        bxt bxt2 = this.jM.bQ(this.jyT.SE());
        assert (bxt2 != null);
        this.jM.De().am(aru2.nu());
        this.jyV = aru2.pd();
        this.aoi = this.MessageDelegator.yx().TotalTime;
        this.kUn = aru2;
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
        bhu2.cz(!this.gde);
        bhu2.hK(this.jyZ);
        this.MessageDelegator.w(bhu2);
    }

    private void kR(SFGUID sFGUID) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(true);
        gaq2.ai(this.jM.getGUID());
        gaq2.bM(this.jM.oP());
        gaq2.j(1);
        gaq2.mP(true);
        gaq2.jU(false);
        this.MessageDelegator.w(gaq2);
    }

    protected void a(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2) {
        gaq gaq2 = (gaq)this.MessageDelegator.a(18696, this.getGUID(), sFGUID);
        gaq2.jT(false);
        gaq2.ai(sFGUID2);
        gaq2.bM(string2);
        gaq2.j(2);
        gaq2.mP(true);
        gaq2.jU(false);
        this.MessageDelegator.w(gaq2);
        this.a(SFCityType.ClanCity.ordinal(), 2, sFGUID, string, true);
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

    private void a(kqb kqb2) {
        if (kqb2.ac() == 1) {
            if (kqb2.Cv()) {
                this.a(this.jyT, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL, true);
                this.jyS = this.MessageDelegator.yx().TotalTime;
                this.uH();
                this.a(SFCityType.ClanCity.ordinal(), 1, kqb2.el(), kqb2.pe(), false);
            } else {
                this.a(this.jyT, SFClanConquestOperationsResult.GENERIC_ERROR, false);
                this.uH();
            }
        } else assert (kqb2.Cv());
    }

    private void a(ihn ihn2) {
        if (this.anY == null) {
            return;
        }
        if (!this.gde) {
            assert (false);
            return;
        }
        igj igj2 = (igj)this.MessageDelegator.a(19977, this.getGUID(), this.anY);
        this.MessageDelegator.w(igj2);
        this.anX.y(this.kUl, false);
        this.aok = 6;
        this.aoi += iit.iTo;
        this.kUl = null;
        assert (this.kUm != null);
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        fsj fsj4 = new fsj(this.kUm.YP().toString());
        fsj fsj5 = new fsj(this.kUm.YR());
        switch (ihn2.getReason()) {
            case 2: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_KILLED, fsj4, fsj5, fsj3);
                break;
            }
            case 1: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LEFT_CLAN, fsj4, fsj5, fsj2);
                break;
            }
            case 3: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LOGGED_OUT, fsj4, fsj5);
                break;
            }
            default: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_END_RABBIT_LOST, fsj4, fsj5);
            }
        }
        rl rl2 = (rl)this.MessageDelegator.a(3603, this.getGUID(), bvd.cZm);
        rl2.ai = this.jM.Dk();
        rl2.LZ = ihn2.getReason();
        rl2.Ma = this.jM.getGUID();
        this.MessageDelegator.w(rl2);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OTHER_CLAN_NOT_VULNERABLE, fsj3);
        if (!this.jM.Da().Qn()) {
            this.dB(1);
            this.uM();
            this.mV(false);
            this.uH();
        } else {
            this.aP(true);
        }
    }

    private void a(kyo kyo2) {
        if (!kyo2.Cv()) {
            if (this.gde) {
                this.jM.y(lft.las, this.jyZ);
            }
            switch (kyo2.akV()) {
                case 2: 
                case 3: {
                    this.a(this.jyT, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE, false);
                    break;
                }
                case 1: {
                    this.a(this.jyT, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR, false);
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
                    this.a(this.jyT, SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE, false);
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
        this.kUl = this.jyT.SE();
        assert (this.kUl != null);
        if (this.gde) {
            this.anX.y(this.kUl, true);
        }
        this.jM.De().nD();
        this.mV(true);
        this.aok = 5;
        this.ckh();
        boolean bl2 = !this.gde;
        this.a(this.jyT, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL, bl2);
        this.aP(true);
    }

    private void a(xh xh2) {
        assert (this.jM.bT(xh2.el()));
        if (this.anY == null) {
            return;
        }
        this.jyY += xh2.pd();
        this.a(xh2.el(), xh2.pe(), this.anY, this.anZ);
        fsj fsj2 = new fsj(xh2.pe());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_LOST, fsj2);
        if (this.jyY < this.jyV) {
            lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
            lxy2.lBm = 3;
            lxy2.gdd = this.jyY;
            this.jM.n(lxy2);
            return;
        }
        this.dB(2);
        if (this.gde) {
            this.IN(2);
        }
        this.uM();
        this.mV(false);
        this.uH();
    }

    private void a(bri bri2) {
        if (this.anY != null) {
            if (bri2.LZ == 5) {
                this.uN();
            } else {
                this.uO();
                if (this.gde) {
                    this.jM.y(lft.las, this.jyZ);
                }
            }
        }
        this.mV(false);
        if (this.gde) {
            this.IN(bri2.LZ);
        }
        this.uH();
    }

    protected void IN(int n2) {
        if (this.kUm == null) {
            return;
        }
        bri bri2 = (bri)this.MessageDelegator.a(19974, this.getGUID(), this.kUm.YO());
        bri2.LZ = n2;
        this.MessageDelegator.w(bri2);
    }

    protected void dB(int n2) {
        bri bri2 = (bri)this.MessageDelegator.a(19974, this.getGUID(), this.anY);
        bri2.LZ = n2;
        this.MessageDelegator.w(bri2);
    }

    protected void ckh() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        Float f2 = new Float(iit.iTo / 3600.0);
        fsj fsj4 = new fsj(f2.toString());
        fsj fsj5 = new fsj(this.kUn.pe());
        if (this.gde) {
            assert (this.kUm != null);
            fsj fsj6 = new fsj(this.kUm.YP().toString());
            fsj fsj7 = new fsj(this.kUm.YR());
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_START_CHALLENGE_RABBIT, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_START_CHALLENGE_NON_RABBIT, fsj2, fsj3, fsj4, fsj5);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_ATTACK_START_CHALLENGE_GLOBAL, fsj2, fsj3, fsj5);
        this.Fb(Filters$ChallengeStatusFilters.Active.ordinal());
    }

    private void Fb(int n2) {
        jib jib2 = (jib)this.MessageDelegator.a(3600, this.getGUID(), bvd.cZm);
        jib2.jAL = this.kUm.YO();
        jib2.kV = this.kUm.us();
        jib2.kW = this.kUm.ut();
        jib2.Ma = this.jM.getGUID();
        jib2.ctn = this.jM.oP();
        jib2.jAM = this.anY;
        jib2.jAN = this.anZ;
        jib2.kb = this.kUn.el();
        jib2.fG = this.kUn.pe();
        jib2.glw = n2;
        jib2.ai = this.jM.Dk();
        this.MessageDelegator.w(jib2);
        if (n2 != Filters$ChallengeStatusFilters.Active.ordinal()) {
            this.jM.Dl();
        }
    }

    private void uM() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_LOST_ATTACKER, fsj2, fsj3);
        }
        this.Fb(Filters$ChallengeStatusFilters.Lost.ordinal());
    }

    private void uO() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_ATTACKER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_WON_GLOBAL, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.Won.ordinal());
    }

    private void uN() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_ATTACKER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_PEACE_TREATY_GLOBAL, fsj2, fsj3);
        this.Fb(Filters$ChallengeStatusFilters.PeaceTreaty.ordinal());
    }

    private void uR() {
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(this.anZ);
        if (this.gde) {
            fsj fsj4 = new fsj(Integer.toString(this.jyZ));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_ATTACKER_RABBIT, fsj2, fsj3, fsj4);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT, fsj2, fsj3);
        }
        this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CHALLENGE_TIMED_OUT_GLOBAL, fsj2, fsj3);
        if (this.gde) {
            this.IN(4);
        }
        this.Fb(Filters$ChallengeStatusFilters.TimeOut.ordinal());
    }

    private void mV(boolean bl2) {
        for (SFGUID sFGUID : this.jM.Da().Qp()) {
            this.anX.w(sFGUID, bl2);
        }
    }

    public void bU(SFGUID sFGUID) {
        if (this.anY == null) {
            return;
        }
        if (this.gde) {
            return;
        }
        if (this.jM.Da().Qm() > 1) {
            return;
        }
        this.dB(6);
        this.uM();
        this.mV(false);
        this.uH();
    }

    public void c(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.kUl != null && this.gde) {
            this.anX.a(this.kUl, bxt2, bxt2.uC());
        }
        if (bxt2.uC()) {
            this.a(bxt2, true);
        }
    }

    public void d(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.kUl != null && this.gde) {
            this.anX.a(this.kUl, bxt2, false);
        }
        if (bxt2.uC()) {
            this.a(bxt2, false);
        }
    }

    public void a(bxt bxt2) {
        if (this.anY == null) {
            return;
        }
        if (this.kUl != null && this.gde) {
            this.anX.a(this.kUl, bxt2, true);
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
        if (this.gde) {
            this.IN(5);
        }
        this.uN();
        this.mV(false);
        this.uH();
    }

    public void ee() {
    }

    private void aP(boolean bl2) {
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), bvd.cYz);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.lBn = this.gde;
        lxy2.gdd = this.jyY;
        if (this.gde && this.kUm != null) {
            lxy2.gdf = this.kUm.us();
            lxy2.gdg = this.kUm.ut();
        }
        if (this.kUn != null) {
            lxy2.gda = this.kUn.pe();
            lxy2.gdb = this.kUn.zl();
            lxy2.gdc = this.kUn.pd();
        } else {
            if (bl2) assert (false);
            lxy2.gda = null;
            lxy2.gdb = null;
            lxy2.gdc = 0;
        }
        lxy2.gcX = true;
        lxy2.aoi = this.aoi;
        lxy2.gcY = this.aok == 5 ? iit.iTo : iit.iTp;
        this.jM.n(lxy2);
    }

    private void a(bxt bxt2, boolean bl2) {
        SFGUID sFGUID = new SFGUID(bxt2.uD(), bvd.cYz.getObjectSpaceGUID(), bvd.cYz.getObjectGUID());
        lxy lxy2 = (lxy)this.MessageDelegator.a(19979, this.jM.getGUID(), sFGUID);
        lxy2.gcZ = bl2;
        lxy2.lBm = 1;
        lxy2.aok = this.aok;
        lxy2.gdd = this.jyY;
        lxy2.lBn = this.gde;
        if (this.gde && this.kUm != null) {
            lxy2.gdf = this.kUm.us();
            lxy2.gdg = this.kUm.ut();
        }
        if (this.kUn != null) {
            lxy2.gda = this.kUn.pe();
            lxy2.gdb = this.kUn.zl();
            lxy2.gdc = this.kUn.pd();
        } else {
            if (bl2) assert (false);
            lxy2.gda = null;
            lxy2.gdb = null;
            lxy2.gdc = 0;
        }
        lxy2.gcX = true;
        lxy2.aoi = this.aoi;
        lxy2.gcY = this.aok == 5 ? iit.iTo : iit.iTp;
        this.MessageDelegator.w(lxy2);
    }
}

