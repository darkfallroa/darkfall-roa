// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ejx
extends kob {
    private String fpE;
    private SFGUID L;
    private SFGUID abE;

    public ejx(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        this.abE = this.bMO().bKa();
        this.L = this.bMO().nu();
        this.fpE = this.bMO().oP();
        if (this.L == null || this.abE == null || this.fpE == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.bMN().eKK == null || !this.bMN().eKK.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        if (this.bMN().eKK.equals(this.abE)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_TARGET_SAME, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        int n2 = this.bMO().bJM();
        boolean bl2 = SFClanPoliticsTypes.isValidOrdinal(n2);
        if (!bl2) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
            this.Dt();
            return;
        }
        if (!sFClanAccessLevelType.canPerformPoliticsOperation()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
            this.Dt();
            return;
        }
        iay iay2 = (iay)this.MessageDelegator.a(13838, this.getGUID(), this.bMN().eKK);
        iay2.ai(this.abE);
        iay2.q(this.bMN().eNN.EC());
        iay2.BD(n2);
        iay2.bM(this.fpE);
        this.MessageDelegator.w(iay2);
    }

    private void a(bjk bjk2) {
        int n2 = bjk2.Ol();
        if (!SFClanOperationsResult.isValidOrdinal(n2)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[n2];
        switch (sFClanOperationsResult) {
            case INVALID_ACCESS_LEVEL: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                break;
            }
            case TIME_STILL_FROZEN: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TIME_STILL_FROZEN, this.fpE));
                break;
            }
            case NOT_CORRECT_PREVIOUS_STATE: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOT_CORRECT_PREVIOUS_STATE, this.fpE));
                break;
            }
            case STATE_ALREADY_SET: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_POLITIC_STATE_ALREADY_SET, this.fpE));
                break;
            }
            case CLAN_LOCKED_FOR_CONQUEST: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_LOCKED_FOR_CONQUEST, this.fpE));
                break;
            }
            case OPERATION_UNSUCCESSFULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                break;
            }
            case CLAN_SET_AS_ALLY: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ALLY, this.fpE));
                break;
            }
            case CLAN_SET_AS_ENEMY: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ENEMY, this.fpE));
                break;
            }
            case CLAN_SET_AS_FRIEND: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_FRIEND, this.fpE));
                break;
            }
            case CLAN_SET_AS_NEUTRAL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_NEUTRAL, this.fpE));
                break;
            }
            case CLAN_SET_AS_WEARY: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_WEARY, this.fpE));
                break;
            }
            case PEACE_OFFER_SENT: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_SENT, this.fpE));
                break;
            }
            case PEACE_OFFER_ACCEPTED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_ACCEPTED, this.fpE));
                break;
            }
            case PEACE_OFFER_CANCELED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_CANCELED, this.fpE));
                break;
            }
            case PEACE_OFFER_REJECTED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_REJECTED, this.fpE));
                break;
            }
            case NO_PEACE_OFFER_FROM: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_FROM, this.fpE));
                break;
            }
            case NO_PEACE_OFFER_TO: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_TO, this.fpE));
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL, new String[0]));
                break;
            }
            case CAN_NOT_START_ANOTHER_WAR: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_START_ANOTHER_WAR, this.fpE));
                break;
            }
            case NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR, this.fpE));
                break;
            }
            case WAR_ALREADY_REQUESTED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_WAR_ALREADY_REQUESTED, this.fpE));
                break;
            }
            case WAR_TIMER_STARTED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_WAR_TIMER_STARTED, this.fpE));
                break;
            }
            case ANOTHER_WAR_ALREADY_REQUESTED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ANOTHER_WAR_IS_INITIATING, this.fpE));
                break;
            }
            case PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN, this.fpE));
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            }
        }
        Node node = this.Dv().oU();
        node.appendChild(this.Dv().b(this.fpE, "ClanName", false));
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 13839: {
                this.a((bjk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.fpE = null;
        this.L = null;
        this.abE = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

