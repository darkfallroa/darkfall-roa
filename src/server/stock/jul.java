// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jul
extends esw {
    private final jis aDy;
    private boolean cJJ = false;
    private ajo cJK = null;
    private SFGUID cJL = null;
    private boolean cJM = true;
    private boolean jRy = false;
    private int jRz = 0;
    private SFGUID jRA = null;
    private SFVector3 fBa = null;
    private boolean jRB = true;
    private static final SFVector3 bnO = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float bnP = 0.5f;
    private static final float jRC = 0.2f;
    private static final float eS = 0.75f;
    private static final float jRD = 0.25f;
    private static final float jRE = 10.0f;
    private static final SFVector3 jRF = new SFVector3(0.0f, 1.0f, 0.0f);

    public jul(jis jis2) {
        this.aDy = jis2;
    }

    public boolean Uk() {
        return this.cJJ;
    }

    public void iL(int n2) {
        if (this.aDy.bQR() == null) {
            return;
        }
        if (this.aDy.bQR().bu() == null) {
            return;
        }
        if (!this.aDy.bQR().bu().isReadyToRun()) {
            return;
        }
        if (this.cJJ) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_CANT_PLACE_CONQUEST_BEING_SET_UP);
            return;
        }
        if (this.aDy.nu() == null || bvd.cVR.equals(this.aDy.nu())) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (this.jRy) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_IN_THE_PROCESS_OF_CHECKING);
            return;
        }
        if (!this.aDy.aIp().canPlaceSiegeStone()) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (this.aDy.bQR().iH().LI().bXH() != 3) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        if (this.aDy.bQR().iH().LI().aYG() != 1) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        if (this.aDy.bQR().iH().LI().aYH() != 6) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        this.jRy = true;
        this.jRz = n2;
        SFVector3 sFVector3 = this.aDy.bQR().bu().getPosition();
        sFVector3.y += 0.5f;
        this.jRB = true;
        this.c(sFVector3, bnO, 0.75f);
    }

    private void a(jpz jpz2) {
        if (this.aDy.nu() == null || bvd.cVR.equals(this.aDy.nu())) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (!this.aDy.aIp().canPlaceSiegeStone()) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (!jpz2.jNQ) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        this.fBa = jpz2.jNR;
        this.jRA = this.aDy.nu();
        ejv ejv2 = (ejv)this.MessageDelegator.a(19981, this.getGUID(), this.aDy.nu());
        ejv2.mD = this.aDy.getGUID();
        ejv2.fpD = this.jRz;
        ejv2.fpC = this.fBa;
        this.MessageDelegator.w(ejv2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (this.aDy.nu() == null || bvd.cVR.equals(this.aDy.nu())) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (!this.aDy.aIp().canPlaceSiegeStone()) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (bpi2.ResourceTypes == null) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        if (this.jRB) {
            int n2 = -1;
            float f2 = Float.MAX_VALUE;
            for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
                if (bpi2.ResourceTypes[i2] != lft.laC || !(bpi2.cKr[i2] < f2)) continue;
                f2 = bpi2.cKr[i2];
                n2 = i2;
            }
            if (n2 < 0) {
                this.jRy = false;
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
                return;
            }
            this.fBa = bpi2.cKs[n2];
            this.jRB = false;
            SFVector3 sFVector3 = new SFVector3(this.fBa);
            sFVector3.y += 0.25f;
            this.c(sFVector3, jRF, 10.0f);
            return;
        }
        int n3 = -1;
        for (int i3 = 0; i3 < bpi2.ResourceTypes.length; ++i3) {
            if (hsj.bvJ().isDescendant(bpi2.ResourceTypes[i3], lft.kXW) || hsj.bvJ().isDescendant(bpi2.ResourceTypes[i3], lft.lfb)) continue;
            n3 = i3;
            break;
        }
        if (n3 >= 0) {
            this.jRy = false;
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        this.jRA = this.aDy.nu();
        ejv ejv2 = (ejv)this.MessageDelegator.a(19981, this.getGUID(), this.aDy.nu());
        ejv2.mD = this.aDy.getGUID();
        ejv2.fpD = this.jRz;
        ejv2.fpC = this.fBa;
        this.MessageDelegator.w(ejv2);
    }

    private void a(gex gex2) {
        assert (gex2.cW != 0);
        this.jRy = false;
        switch (gex2.cW) {
            case 1: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
                return;
            }
            case 2: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
                return;
            }
            case 3: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_IN_A_CONQUEST);
                return;
            }
            case 4: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_IN_CORRECT_CONQUEST_STAGE);
                return;
            }
            case 5: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MAX_NUMBER_OF_SIEGE_STONES_REACHED);
                return;
            }
            case 6: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_CLOSE_TO_OTHER_SIEGE_STONE);
                return;
            }
            case 7: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_ANOTHER_CLAN_MEMBER_IS_IN_THE_PROCESS_OF_PLACING_ONE);
                return;
            }
            case 8: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_CLOSE_TO_CHALLENGED_CITY_LIMITS);
                return;
            }
            case 9: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_FAR_AWAY_FROM_CHALLENGED_CITY_LIMITS);
                return;
            }
        }
        this.jRy = true;
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), this.aDy.getGUID());
        kja2.jse = true;
        kja2.bu = this.jRz;
        kja2.ResourceType = this.jRz;
        kja2.jW = 1;
        this.aDy.receiveMessage(kja2);
    }

    private void b(dmz dmz2) {
        assert (this.jRA != null);
        this.jRy = false;
        eub eub2 = (eub)this.MessageDelegator.a(19983, this.getGUID(), this.jRA);
        eub2.mD = this.aDy.getGUID();
        eub2.fpD = this.jRz;
        eub2.fBa = this.fBa;
        eub2.fBb = dmz2.ewz;
        this.MessageDelegator.w(eub2);
    }

    public void Ul() {
    }

    public void Um() {
    }

    public void Un() {
    }

    public void q(SFGUID sFGUID, SFGUID sFGUID2) {
    }

    private void uH() {
        this.cJJ = false;
        this.cJL = null;
        this.cJK = null;
        this.cJM = true;
    }

    @Override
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
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 19982: {
                this.a((gex)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            case 1030: {
                this.a((jpz)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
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
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER);
            return;
        }
        if (!this.aDy.aIp().canPerformConquestChallenge()) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, SFClanAccessLevelType.getRequiredRankForConquestChallenge().getUtteranceTranslatedString());
            return;
        }
        if (this.aDy.IM()) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CITY_CONQUEST_NOT_PERMITTED);
            return;
        }
        if (this.cJJ) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING);
            return;
        }
        if (this.jRy) {
            this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING);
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

    private void a(bjj bjj2) {
        this.cJM = true;
        if (bjj2.Oh() == SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            if (!this.Uo()) assert (false);
            this.uH();
        } else {
            if (!this.Uq()) assert (false);
            this.uH();
            SFClanConquestOperationsResult sFClanConquestOperationsResult = SFClanConquestOperationsResult.getValueByOrdinal(bjj2.Oh());
            this.a(sFClanConquestOperationsResult, bjj2);
        }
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
        this.cJJ = false;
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
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
                break;
            }
            case CLAN_NOT_AT_WAR: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_NOT_AT_WAR);
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED);
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_RUNNING: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING);
                break;
            }
            case OTHER_CLAN_ALREADY_IN_CHALLENGE: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_IN_CHALLENGE);
                break;
            }
            case PLAYER_NOT_CLANMEMBER: {
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER);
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
                this.aDy.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SUCCESS);
                break;
            }
        }
    }

    private void c(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector32);
        dho2.setLength(f2);
        this.MessageDelegator.a(dho2);
    }

    private void cG(SFVector3 sFVector3) {
        dzf dzf2 = (dzf)this.MessageDelegator.ef(1042);
        int[] nArray = new int[]{lft.laC};
        dzf2.eLg = nArray;
        dzf2.Position = sFVector3;
        dzf2.fe = -4098;
        dzf2.eLh = 1.0f;
        dzf2.eLk = 1.5707964f;
        this.MessageDelegator.a(dzf2);
    }
}

