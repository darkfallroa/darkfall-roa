// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eer
extends eca {
    public eer(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.kly().auz();
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID2 = this.klx().abny;
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.chq(this.klx().abnz);
    }

    private void chq(int n) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n);
        if (!sFClanAccessLevelType.canLeaveFromClan()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kjz();
            return;
        }
        fax fax2 = (fax)this.MessageDelegator.aap(13836, this.getGUID(), this.klx().abny);
        fax2.cle(SFClanMemberOperations.MemberLeave.ordinal());
        fax2.bgq(this.klx().abob.kle());
        fax2.cld(SFClanAccessLevelType.NoMember.ordinal());
        fax2.aru(this.klx().abob.kle());
        this.MessageDelegator.abd(fax2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                this.kka().aab(this.kkb(), Boolean.FALSE, gxy.cuf(gxy2.lpa()));
                this.kjz();
                break;
            }
            case 13837: {
                this.aac((fay)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(fay fay2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[fay2.kva()];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            case OPERATION_UNSUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.kjz();
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

