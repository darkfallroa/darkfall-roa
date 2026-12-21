// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class efb
extends kob {
    private int fid;
    private String cV;
    private int FO;
    private SFGUID abb = null;

    public efb(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMO().nu();
        SFGUID sFGUID2 = this.bMN().eKK;
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        this.FO = this.bMO().VA();
        if (!SFClanMemberOperations.isValidOrdinal(this.FO)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        int[] nArray = this.bMO().bxO();
        String[] stringArray = this.bMO().bxM();
        if (nArray == null || nArray.length == 0 || nArray[0] == -1 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray.length) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.getValueByOrdinal(this.FO);
        if (sFClanMemberOperations != SFClanMemberOperations.MemberBan && sFClanMemberOperations != SFClanMemberOperations.MemberKick) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canPerformMemberOperation()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.abb = bvd.jH(nArray[0]);
        this.fid = this.abb.getObjectSpaceGUID();
        this.cV = stringArray[0];
        afb afb2 = (afb)this.MessageDelegator.a(13836, this.getGUID(), this.bMN().eKK);
        afb2.dE(this.FO);
        afb2.q(this.bMN().eNN.EC());
        afb2.dD(SFClanAccessLevelType.NoMember.ordinal());
        afb2.as(this.abb);
        this.MessageDelegator.w(afb2);
    }

    private void b(iml iml2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[iml2.Ol()];
        switch (sFClanOperationsResult) {
            case TARGET_PLAYER_BANNED: {
                this.aBC();
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN, this.cV));
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                break;
            }
            case INVALID_OPERATION: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.Dt();
                break;
            }
            case OPERATION_UNSUCCESSFULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case PLAYER_ALREADY_BANNED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, this.cV));
                this.Dt();
                break;
            }
            case TARGET_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, this.cV));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.Dt();
            }
        }
    }

    private void aBC() {
        String string = "Insert into clan_banned_list(GameID,WorldID,ClanGUID,CharacterID) Values(" + hip.bba + "," + hip.bbb + "," + this.bMN().eKK.getGUID() + "," + this.fid + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        if (hsy2.getErrorCode() != 0) {
            dkh.c(0, "SFPlayerClanMemberManagementAction", "handleSqlResultMessage() ADDING PLAYER " + this.abb + " TO BAN LIST FAILED.TARGET CLAN GUID " + this.bMN().eKK + " REQUEST PLAYER " + this.bMN().eNN.EC());
            afb afb2 = (afb)this.MessageDelegator.a(13836, this.getGUID(), this.bMN().eKK);
            afb2.dE(SFClanMemberOperations.MemberUnban.ordinal());
            afb2.q(this.bMN().eNN.EC());
            afb2.as(this.abb);
            afb2.dD(SFClanAccessLevelType.NoMember.ordinal());
            this.MessageDelegator.w(afb2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, this.cV));
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.cpa();
                if (n2 == 12811) {
                    dkh.c(5, "SFPlayerClanMemberManagementAction", "Couldn't Send Message To Player: " + lpv2.alC());
                } else if (n2 == 13836) {
                    dkh.c(5, "SFPlayerClanMemberManagementAction", "Coulnd't Send Message To Clan: " + lpv2.alC());
                }
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 13837: {
                this.b((iml)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

