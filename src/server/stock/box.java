// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class box {
    private exv MessageDelegator = null;
    private jis aDy = null;
    private boolean cJJ = false;
    private ajo cJK = null;
    private SFGUID cJL = null;
    private boolean cJM = true;
    private boolean cJN = false;
    private int cJO = 0;
    private SFGUID L = null;
    private SFGUID cJP = null;
    private boolean cJQ = false;
    private boolean cJR = false;
    private List cJS = kvs.cgL();

    public boolean Uk() {
        return this.cJJ;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19975: {
                this.a((erh)sFMessageBase);
                break;
            }
            case 19970: {
                this.a((bjj)sFMessageBase);
                break;
            }
            case 19974: {
                this.a((bri)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 19978: {
                this.a((hho)sFMessageBase);
                break;
            }
            case 20994: {
                this.a((jme)sFMessageBase);
                break;
            }
        }
    }

    public void Ul() {
        this.iM(3);
    }

    public void Um() {
        this.iM(3);
    }

    public void Un() {
        this.iM(2);
    }

    public void iL(int n2) {
    }

    private void a(bri bri2) {
        if (!this.cJJ) {
            return;
        }
        if (this.cJP != null) {
            this.Us();
        } else if (this.cJQ) {
            this.cJR = true;
        }
        this.L = null;
        this.uH();
    }

    private void uH() {
        this.cJJ = false;
        this.cJN = false;
        this.cJL = null;
        this.L = null;
        this.cJK = null;
        this.cJM = true;
        this.cJO = 0;
        this.cJS.clear();
    }

    public void q(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!this.cJJ) {
            return;
        }
        if (SFGUID.equal(sFGUID, sFGUID2)) {
            return;
        }
        if (this.cJM) {
            this.dB(1);
            this.cJJ = false;
            this.cJN = false;
            if (this.cJP != null) {
                this.Us();
            }
            this.uH();
            return;
        }
        this.cJN = true;
        this.cJO = 1;
    }

    private void iM(int n2) {
        if (!this.cJJ) {
            return;
        }
        if (this.cJM) {
            this.dB(n2);
            if (this.cJP != null) {
                this.Us();
            }
            this.uH();
            return;
        }
        this.cJN = true;
        this.cJO = n2;
    }

    private void dB(int n2) {
        ihn ihn2 = (ihn)this.MessageDelegator.a(19976, this.aDy.getGUID(), this.L);
        ihn2.iX(n2);
        this.MessageDelegator.w(ihn2);
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public jis Kw() {
        return this.aDy;
    }

    public void b(jis jis2) {
        this.aDy = jis2;
    }

    private void a(bjj bjj2) {
        this.cJM = true;
        if (bjj2.Oh() == SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            if (bjj2.Oi()) {
                if (!this.Uo()) assert (false);
                this.uH();
            } else if (this.cJN) {
                this.dB(this.cJO);
                if (!this.Uo()) assert (false);
                this.uH();
            } else {
                if (!this.Up()) assert (false);
                this.Ur();
            }
        } else {
            if (!this.Uq()) assert (false);
            this.uH();
            SFClanConquestOperationsResult sFClanConquestOperationsResult = SFClanConquestOperationsResult.getValueByOrdinal(bjj2.Oh());
            this.a(sFClanConquestOperationsResult, bjj2);
        }
    }

    private void a(SFClanConquestOperationsResult sFClanConquestOperationsResult, bjj bjj2) {
        assert (this.aDy != null);
        if (sFClanConquestOperationsResult == null) {
            return;
        }
        if (this.aDy == null) {
            return;
        }
        switch (sFClanConquestOperationsResult) {
            case NO_RESULT: 
            case GENERIC_ERROR: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR, new hbe[]{null});
                break;
            }
            case CLAN_NOT_AT_WAR: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_NOT_AT_WAR, new hbe[]{null});
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED, new hbe[]{null});
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_RUNNING: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING, new hbe[]{null});
                break;
            }
            case OTHER_CLAN_ALREADY_IN_CHALLENGE: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_IN_CHALLENGE, new hbe[]{null});
                break;
            }
            case PLAYER_NOT_CLANMEMBER: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER, new hbe[]{null});
                break;
            }
            case MEMBER_RANK_NOT_SUFFICIENT: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, SFClanAccessLevelType.getRequiredRankForConquestChallenge().getUtteranceTranslatedString());
                break;
            }
            case NEUTRAL_CITY_ALREADY_TAKEN_OVER: {
                fsj fsj2 = new fsj(SFGameTime.getFormattedDateStringFromSeconds(bjj2.Oj()));
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NEUTRAL_CITY_MUST_WAIT, fsj2);
                break;
            }
            case NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT: {
                fsj fsj3 = new fsj(Integer.toString(bjj2.Ok()));
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, fsj3);
                break;
            }
            case OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE: {
                fsj fsj4 = new fsj(SFGameTime.getFormattedDateStringFromSeconds(bjj2.Oj()));
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE, fsj4);
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SUCCESS, new hbe[]{null});
                break;
            }
        }
    }

    private void a(erh erh2) {
        if (erh2.aNd == null) {
            return;
        }
        if (erh2.cJL == null) {
            return;
        }
        if (this.aDy.nu() == null || bvd.cVR.equals(this.aDy.nu())) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER, new hbe[]{null});
            return;
        }
        if (!this.aDy.aIp().canPerformConquestChallenge()) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, SFClanAccessLevelType.getRequiredRankForConquestChallenge().getUtteranceTranslatedString());
            return;
        }
        if (this.cJJ) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING, new hbe[]{null});
            return;
        }
        SFGUID sFGUID = bvd.d(this.aDy.getGUID().getNodeID(), erh2.cJL);
        assert (this.cJK == null);
        this.cJK = this.dC(sFGUID);
        if (this.cJK == null) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
            return;
        }
        this.cJL = sFGUID;
        this.cJJ = true;
        this.L = this.aDy.nu();
        this.cJM = false;
        SFGUID sFGUID2 = bvd.d(this.aDy.getGUID().getNodeID(), erh2.aNd);
        chv chv2 = (chv)this.MessageDelegator.a(19969, this.aDy.getGUID(), this.aDy.nu());
        chv2.bB(sFGUID2);
        chv2.dt(this.aDy.getGUID());
        chv2.as(this.aDy.cD());
        chv2.j(Integer.MAX_VALUE);
        chv2.mP(true);
        this.MessageDelegator.w(chv2);
    }

    private boolean Uo() {
        if (this.aDy.bQR() == null) {
            this.cJK = null;
            return false;
        }
        gxu gxu2 = (gxu)this.aDy.bQR().eR().rK();
        boolean bl2 = gxu2.a(this.cJL, this.cJK, 1);
        this.Uq();
        this.cJL = null;
        this.cJK = null;
        return bl2;
    }

    private boolean Up() {
        if (!this.Uo()) assert (false);
        return true;
    }

    private ajo dC(SFGUID sFGUID) {
        if (this.aDy.bQR() == null) {
            return null;
        }
        if (this.aDy.bQR().eR() == null) {
            return null;
        }
        if (this.aDy.bQR().eR().rK() == null) {
            return null;
        }
        if (this.aDy.bQR().eR().rK().ccX() == null) {
            return null;
        }
        return this.aDy.bQR().eR().rK().ccX().iA(sFGUID);
    }

    private boolean Uq() {
        if (this.aDy.bQR() == null) {
            this.cJK = null;
            return true;
        }
        if (this.aDy.bQR().eR() == null) {
            this.cJK = null;
            return false;
        }
        if (this.aDy.bQR().eR().rK() == null) {
            this.cJK = null;
            return false;
        }
        if (this.aDy.bQR().eR().rK().ccX() == null) {
            this.cJK = null;
            return false;
        }
        boolean bl2 = this.aDy.bQR().eR().rK().ccX().a(this.cJL, this.cJK);
        return bl2;
    }

    private void a(lpv lpv2) {
        if (this.cJK != null) {
            assert (this.cJL != null);
            gxu gxu2 = (gxu)this.aDy.bQR().eR().rK();
            gxu2.ccX().a(this.cJL, this.cJK);
            this.cJK = null;
            this.cJL = null;
        }
        this.cJN = false;
        this.cJJ = false;
    }

    private buk g(gcu gcu2) {
        cex cex2 = (cex)hsj.bvJ().pi(gcu2.br());
        assert (cex2 != null);
        dsy dsy2 = gcu2.aup().js(1104);
        if (dsy2 == null) {
            return null;
        }
        buk buk2 = new buk();
        buk2.setGUID(gcu2.getGUID());
        buk2.S(gcu2.br());
        buk2.aa(gcu2.eo());
        buk2.a(cex2.zr());
        buk2.c(dsy2.FF());
        return buk2;
    }

    private void a(hho hho2) {
        if (!this.cJJ) {
            return;
        }
        if (this.cJN) {
            return;
        }
        if (this.cJQ || this.cJP == null) {
            this.cJS.add(hho2);
            return;
        }
        this.b(hho2);
    }

    private void b(hho hho2) {
        assert (this.cJP != null);
        jtt jtt2 = (jtt)this.MessageDelegator.a(20996, this.aDy.getGUID(), bvd.cVY);
        jtt2.jva = this.cJP;
        jtt2.RV = hho2.hYq ? 2 : 4;
        jtt2.boX = hho2.hYr;
        this.MessageDelegator.w(jtt2);
    }

    private void a(jme jme2) {
        this.cJQ = false;
        if (this.cJR) {
            this.Us();
            this.cJR = false;
            this.cJS.clear();
            return;
        }
        if (jme2.jva == null) {
            this.Ur();
            return;
        }
        this.cJP = jme2.jva;
        for (hho hho2 : this.cJS) {
            this.b(hho2);
        }
        this.cJS.clear();
        this.aDy.bRl().cmL();
    }

    private void Ur() {
        if (this.cJP != null) {
            this.Us();
        }
        if (this.cJQ) {
            this.cJR = false;
            return;
        }
        ayb ayb2 = (ayb)this.MessageDelegator.a(20993, this.aDy.getGUID(), bvd.cVY);
        ayb2.j(Integer.MAX_VALUE);
        assert (this.aDy.bQR() != null);
        assert (this.aDy.bQR().bu() != null);
        ayb2.a(SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO);
        ayb2.bp = this.aDy.bQR().bu().getGUID();
        ayb2.OB = this.aDy.bQR().getGUID();
        ayb2.boW = this.aDy.bRj();
        this.MessageDelegator.w(ayb2);
        this.cJQ = true;
    }

    private void Us() {
        if (this.cJQ) {
            this.cJR = true;
            return;
        }
        if (this.cJP == null) {
            return;
        }
        jiv jiv2 = (jiv)this.MessageDelegator.a(20995, this.aDy.getGUID(), bvd.cVY);
        jiv2.jva = this.cJP;
        this.MessageDelegator.w(jiv2);
        this.cJP = null;
        this.aDy.bRl().cmM();
    }

    public boolean Ut() {
        return this.cJJ && this.cJP != null && !this.cJR;
    }
}

