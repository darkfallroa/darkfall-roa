// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class alq
extends cgf {
    private final aiq eug;

    public alq(aiq aiq2) {
        this.eug = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13908: {
                this.aaa((fcz)sFMessageBase);
                break;
            }
            case 13909: {
                this.aaa((fda)sFMessageBase);
                break;
            }
            case 13912: {
                this.aaa((fdd)sFMessageBase);
                break;
            }
            case 13913: {
                this.aaa((fde)sFMessageBase);
                break;
            }
            case 13945: {
                this.aab((fak)sFMessageBase);
                break;
            }
            case 13910: {
                this.aaa((fdb)sFMessageBase);
                break;
            }
            case 13911: {
                this.aaa((fdc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fcz fcz2) {
        fcz2.aal(this.getGUID());
        fcz fcz3 = (fcz)fcz2.clone();
        fcz3.bfa(net.bpfz);
        this.MessageDelegator.abd(fcz3);
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        fcz2.bfa(sFGUID);
        this.MessageDelegator.abd(fcz2);
    }

    private void aaa(fda fda2) {
        switch (fda2.agn) {
            case 0: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new nmc(fda2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_FOUND_BUT_PLAYER_NOT_MEMBER, (nlg[])null);
                break;
            }
            case 3: {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(fda2.agsm);
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_PLAYER_ACCESS_LEVEL, sFClanAccessLevelType.getAccessLevelNameUtterance());
                break;
            }
            default: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new nmc(fda2.getClass().getSimpleName()));
            }
        }
    }

    private void aaa(fdd fdd2) {
        fdd2.aal(this.getGUID());
        fdd fdd3 = (fdd)fdd2.clone();
        fdd3.bfa(net.bpfz);
        this.MessageDelegator.abd(fdd3);
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        fdd2.bfa(sFGUID);
        this.MessageDelegator.abd(fdd2);
    }

    private void aaa(fde fde2) {
        switch (fde2.agn) {
            case 0: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new nmc(fde2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                if (fde2.agsw == null || fde2.agsw.length <= 0) break;
                for (int i = 0; i < fde2.agsw.length; ++i) {
                    this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_SUPREME_GENERAL, new nmc(fde2.agsw[i]));
                }
                break;
            }
            default: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new nmc(fde2.getClass().getSimpleName()));
            }
        }
    }

    private void aaa(fdb fdb2) {
        fdb2.aal(this.getGUID());
        fdb fdb3 = (fdb)fdb2.clone();
        fdb3.bfa(net.bpfz);
        this.MessageDelegator.abd(fdb3);
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        fdb2.bfa(sFGUID);
        this.MessageDelegator.abd(fdb2);
    }

    private void aaa(fdc fdc2) {
        switch (fdc2.agn) {
            case 0: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_ERROR_IN_INPUT_OF_THIS_MESSAGE, new nmc(fdc2.getClass().getSimpleName()));
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_FOUND_BUT_PLAYER_NOT_MEMBER, (nlg[])null);
                break;
            }
            case 3: {
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(fdc2.agss);
                SFClanAccessLevelType sFClanAccessLevelType2 = SFClanAccessLevelType.getValueByOrdinal(fdc2.agsn);
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_CLAN_NEW_RANK_SET, sFClanAccessLevelType.getAccessLevelNameUtterance(), sFClanAccessLevelType2.getAccessLevelNameUtterance());
                break;
            }
            default: {
                this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_GENERAL_UNKNOWN_RESULT, new nmc(fdc2.getClass().getSimpleName()));
            }
        }
    }

    private void aab(fak fak2) {
        this.eug.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Updating Invulnerable time to " + fak2.agoq));
    }
}

