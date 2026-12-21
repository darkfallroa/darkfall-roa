// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class abw
extends esw {
    private final jis gT;

    public abw(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13908: {
                this.a((her)sFMessageBase);
                break;
            }
            case 13909: {
                this.a((cjz)sFMessageBase);
                break;
            }
            case 13912: {
                this.a((cdb)sFMessageBase);
                break;
            }
            case 13913: {
                this.a((ddn)sFMessageBase);
                break;
            }
            case 13910: {
                this.a((aov)sFMessageBase);
                break;
            }
            case 13911: {
                this.a((iyz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(her her2) {
        her2.l(this.getGUID());
        her her3 = (her)her2.clone();
        her3.hD(bvd.cZd);
        this.MessageDelegator.w(her3);
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        her2.hD(sFGUID);
        this.MessageDelegator.w(her2);
    }

    private void a(cjz cjz2) {
        switch (cjz2.cW) {
            case 0: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new fsj(cjz2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_FOUND_BUT_PLAYER_NOT_MEMBER, (hbe[])null);
                break;
            }
            case 3: {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(cjz2.dHg);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_PLAYER_ACCESS_LEVEL, sFClanAccessLevelType.getAccessLevelNameUtterance());
                break;
            }
            default: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new fsj(cjz2.getClass().getSimpleName()));
            }
        }
    }

    private void a(cdb cdb2) {
        cdb2.l(this.getGUID());
        cdb cdb3 = (cdb)cdb2.clone();
        cdb3.hD(bvd.cZd);
        this.MessageDelegator.w(cdb3);
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        cdb2.hD(sFGUID);
        this.MessageDelegator.w(cdb2);
    }

    private void a(ddn ddn2) {
        switch (ddn2.cW) {
            case 0: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new fsj(ddn2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                if (ddn2.eoM == null || ddn2.eoM.length <= 0) break;
                for (int i2 = 0; i2 < ddn2.eoM.length; ++i2) {
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_SUPREME_GENERAL, new fsj(ddn2.eoM[i2]));
                }
                break;
            }
            default: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new fsj(ddn2.getClass().getSimpleName()));
            }
        }
    }

    private void a(aov aov2) {
        aov2.l(this.getGUID());
        aov aov3 = (aov)aov2.clone();
        aov3.hD(bvd.cZd);
        this.MessageDelegator.w(aov3);
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        aov2.hD(sFGUID);
        this.MessageDelegator.w(aov2);
    }

    private void a(iyz iyz2) {
        switch (iyz2.cW) {
            case 0: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new fsj(iyz2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_FOUND_BUT_PLAYER_NOT_MEMBER, (hbe[])null);
                break;
            }
            case 3: {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(iyz2.jpu);
                SFClanAccessLevelType sFClanAccessLevelType2 = SFClanAccessLevelType.getValueByOrdinal(iyz2.aNk);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_NEW_RANK_SET, sFClanAccessLevelType.getAccessLevelNameUtterance(), sFClanAccessLevelType2.getAccessLevelNameUtterance());
                break;
            }
            default: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new fsj(iyz2.getClass().getSimpleName()));
            }
        }
    }
}

