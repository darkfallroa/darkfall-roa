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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eeo
extends eca {
    private int abwe;
    private String dqb;
    private int rjq;
    private SFGUID abpj = null;

    public eeo(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.kly().auz();
        SFGUID sFGUID2 = this.klx().abny;
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        this.rjq = this.kly().kkn();
        if (!SFClanMemberOperations.isValidOrdinal(this.rjq)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        int[] nArray = this.kly().kkq();
        String[] stringArray = this.kly().kko();
        if (nArray == null || nArray.length == 0 || nArray[0] == -1 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray.length) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.getValueByOrdinal(this.rjq);
        if (sFClanMemberOperations != SFClanMemberOperations.MemberBan && sFClanMemberOperations != SFClanMemberOperations.MemberKick) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canPerformMemberOperation()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.abpj = net.dwn(nArray[0]);
        this.abwe = this.abpj.getObjectSpaceGUID();
        this.dqb = stringArray[0];
        fax fax2 = (fax)this.MessageDelegator.aap(13836, this.getGUID(), this.klx().abny);
        fax2.cle(this.rjq);
        fax2.bgq(this.klx().abob.kle());
        fax2.cld(SFClanAccessLevelType.NoMember.ordinal());
        fax2.aru(this.abpj);
        this.MessageDelegator.abd(fax2);
    }

    private void aac(fay fay2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[fay2.kva()];
        switch (sFClanOperationsResult) {
            case TARGET_PLAYER_BANNED: {
                this.kne();
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN, this.dqb));
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                break;
            }
            case INVALID_OPERATION: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.kjz();
                break;
            }
            case OPERATION_UNSUCCESSFULL: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case PLAYER_ALREADY_BANNED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, this.dqb));
                this.kjz();
                break;
            }
            case TARGET_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, this.dqb));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.kjz();
            }
        }
    }

    private void kne() {
        String string = "Insert into clan_banned_list(GameID,WorldID,ClanGUID,CharacterID) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.klx().abny.getGUID() + "," + this.abwe + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        if (noo2.lrj() != 0) {
            nhv.aav(0, "SFPlayerClanMemberManagementAction", "handleSqlResultMessage() ADDING PLAYER " + String.valueOf(this.abpj) + " TO BAN LIST FAILED.TARGET CLAN GUID " + String.valueOf(this.klx().abny) + " REQUEST PLAYER " + String.valueOf(this.klx().abob.kle()));
            fax fax2 = (fax)this.MessageDelegator.aap(13836, this.getGUID(), this.klx().abny);
            fax2.cle(SFClanMemberOperations.MemberUnban.ordinal());
            fax2.bgq(this.klx().abob.kle());
            fax2.aru(this.abpj);
            fax2.cld(SFClanAccessLevelType.NoMember.ordinal());
            this.MessageDelegator.abd(fax2);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, this.dqb));
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n = gxy2.lpb();
                if (n == 12812) {
                    nhv.aav(5, "SFPlayerClanMemberManagementAction", "Couldn't Send Message To Player: " + String.valueOf(gxy2.ess()));
                } else if (n == 13836) {
                    nhv.aav(5, "SFPlayerClanMemberManagementAction", "Coulnd't Send Message To Clan: " + String.valueOf(gxy2.ess()));
                }
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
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

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

