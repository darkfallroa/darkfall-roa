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

public class ech
extends eca {
    private String abov;
    private SFGUID esz;
    private SFGUID aayw;

    public ech(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        this.aayw = this.kly().kmq();
        this.esz = this.kly().auz();
        this.abov = this.kly().awc();
        if (this.esz == null || this.aayw == null || this.abov == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.klx().abny == null || !this.klx().abny.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        if (this.klx().abny.equals(this.aayw)) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_TARGET_SAME, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        int n = this.kly().kmd();
        boolean bl = SFClanPoliticsTypes.isValidOrdinal(n);
        if (!bl) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
            this.kjz();
            return;
        }
        if (!sFClanAccessLevelType.canPerformPoliticsOperation()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
            this.kjz();
            return;
        }
        fbz fbz2 = (fbz)this.MessageDelegator.aap(13838, this.getGUID(), this.klx().abny);
        fbz2.ahp(this.aayw);
        fbz2.bgq(this.klx().abob.kle());
        fbz2.clj(n);
        fbz2.acy(this.abov);
        this.MessageDelegator.abd(fbz2);
    }

    private void aaa(fca fca2) {
        int n = fca2.kva();
        if (!SFClanOperationsResult.isValidOrdinal(n)) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[n];
        switch (sFClanOperationsResult) {
            case INVALID_ACCESS_LEVEL: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                break;
            }
            case TIME_STILL_FROZEN: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TIME_STILL_FROZEN, this.abov));
                break;
            }
            case NOT_CORRECT_PREVIOUS_STATE: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOT_CORRECT_PREVIOUS_STATE, this.abov));
                break;
            }
            case STATE_ALREADY_SET: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_POLITIC_STATE_ALREADY_SET, this.abov));
                break;
            }
            case CLAN_LOCKED_FOR_CONQUEST: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_LOCKED_FOR_CONQUEST, this.abov));
                break;
            }
            case OPERATION_UNSUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                break;
            }
            case LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH, new String[0]));
                break;
            }
            case CLAN_SET_AS_ALLY: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ALLY, this.abov));
                break;
            }
            case CLAN_SET_AS_ENEMY: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ENEMY, this.abov));
                break;
            }
            case CLAN_SET_AS_FRIEND: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_FRIEND, this.abov));
                break;
            }
            case CLAN_SET_AS_NEUTRAL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_NEUTRAL, this.abov));
                break;
            }
            case CLAN_SET_AS_WEARY: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_WEARY, this.abov));
                break;
            }
            case PEACE_OFFER_SENT: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_SENT, this.abov));
                break;
            }
            case PEACE_OFFER_ACCEPTED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_ACCEPTED, this.abov));
                break;
            }
            case PEACE_OFFER_CANCELED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_CANCELED, this.abov));
                break;
            }
            case PEACE_OFFER_REJECTED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_REJECTED, this.abov));
                break;
            }
            case NO_PEACE_OFFER_FROM: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_FROM, this.abov));
                break;
            }
            case NO_PEACE_OFFER_TO: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_TO, this.abov));
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL, new String[0]));
                break;
            }
            case CAN_NOT_START_ANOTHER_WAR: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_START_ANOTHER_WAR, this.abov));
                break;
            }
            case NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR, this.abov));
                break;
            }
            case WAR_ALREADY_REQUESTED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_WAR_ALREADY_REQUESTED, this.abov));
                break;
            }
            case WAR_TIMER_STARTED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_WAR_TIMER_STARTED, this.abov));
                break;
            }
            case ANOTHER_WAR_ALREADY_REQUESTED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ANOTHER_WAR_IS_INITIATING, this.abov));
                break;
            }
            case PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN, this.abov));
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            }
        }
        Node node = this.kka().klp();
        node.appendChild(this.kka().aac(this.abov, "ClanName", false));
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 13839: {
                this.aaa((fca)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abov = null;
        this.esz = null;
        this.aayw = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

