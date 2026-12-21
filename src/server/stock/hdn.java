// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hdn
extends kob {
    private SFGUID L = null;
    private String[] hUP = null;

    public hdn(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        this.L = this.bMO().nu();
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!this.L.equals(this.bMN().eKK)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.hUP = this.bMO().bxM();
        if (this.hUP == null || this.hUP.length != 1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
        if (!sFClanAccessLevelType.canPerformKillOnSightOperation()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        int[] nArray = this.bMO().bxO();
        if (nArray == null || nArray.length == 0 || nArray[0] == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        int n3 = this.bMO().VA();
        if (!SFClanKOSOperationType.isValidOrdinal(n3)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFClanKOSOperationType sFClanKOSOperationType = SFClanKOSOperationType.getValueByOrdinal(n3);
        int n4 = nArray[0];
        switch (sFClanKOSOperationType) {
            case AddPlayer: 
            case RemovePlayer: {
                this.bu(n4, sFClanKOSOperationType.ordinal());
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void bu(int n2, int n3) {
        SFGUID sFGUID = bvd.jH(n2);
        jco jco2 = (jco)this.MessageDelegator.a(13861, this.getGUID(), this.bMN().eKK);
        jco2.FO = n3;
        jco2.kc = this.bMN().eNN.EC();
        jco2.jvY = sFGUID;
        this.MessageDelegator.w(jco2);
    }

    private void a(kdg kdg2) {
        SFClanKOSOperationResultType sFClanKOSOperationResultType = SFClanKOSOperationResultType.getValueByOrdinal(kdg2.kkH);
        switch (sFClanKOSOperationResultType) {
            case OPERATION_SUCCESSFULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case PLAYER_ADDED_IN_KOS_LIST: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST, this.hUP));
                this.Dt();
                break;
            }
            case PLAYER_REMOVED_FROM_KOS_LIST: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST, this.hUP));
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                break;
            }
            case PLAYER_MEMBER_OF_CLAN: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_CLAN_MEMBER, new String[0]));
                this.Dt();
                break;
            }
            case ERROR_IN_PROCESSING: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.Dt();
                break;
            }
            case KOS_LIST_FULL: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_KOS_LIST_IS_FULL, new String[0]));
                this.Dt();
                break;
            }
            case PLAYER_ALREADY_ON_KOSLIST: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_KOS_LIST, this.hUP));
                this.Dt();
                break;
            }
            case PLAYER_NOT_IN_KOS_LIST: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST, this.hUP));
                this.Dt();
                break;
            }
            case UNKNOWN_RESULT: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.Dt();
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13862: {
                this.a((kdg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
    }
}

