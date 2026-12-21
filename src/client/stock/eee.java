// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eee
extends eca {
    private String gql = null;
    private String dqb = null;
    private int abvq = -1;

    public eee(ecf ecf2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canChangeMayors()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.abvq = this.kly().kkn();
        switch (this.abvq) {
            case 0: 
            case 1: {
                String[] stringArray = this.kly().kko();
                if (stringArray == null || stringArray.length != 1 || stringArray[0] == null) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
                this.dqb = stringArray[0];
                this.gql = this.kly().dxa();
                if (this.gql == null || this.gql.trim().equals("")) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
                int[] nArray = this.kly().kkq();
                SFGUID sFGUID = this.kly().bod();
                if (nArray == null || nArray.length != 1 || sFGUID == null) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
                SFGUID sFGUID2 = net.dwn(nArray[0]);
                eww eww2 = (eww)this.MessageDelegator.aap(18720, this.getGUID(), sFGUID);
                eww2.aft = this.abvq;
                eww2.dbz = sFGUID2;
                this.MessageDelegator.abd(eww2);
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.kjz();
            }
        }
    }

    private void aac(ewx ewx2) {
        String string = "";
        int n = ewx2.agn;
        switch (n) {
            case 0: {
                if (this.abvq == 0) {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_ADDED, this.dqb, this.gql);
                    euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.klx().abny);
                    euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MAYOR_ADDED);
                    euj2.agbe = new nlg[]{new nly(this.gql), new nly(this.dqb)};
                    this.MessageDelegator.abd(euj2);
                    break;
                }
                if (this.abvq != 1) break;
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_REMOVED, this.dqb, this.gql);
                euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.klx().abny);
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MAYOR_REMOVED);
                euj3.agbe = new nlg[]{new nly(this.gql), new nly(this.dqb)};
                this.MessageDelegator.abd(euj3);
                break;
            }
            case 1: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]);
                break;
            }
            case 2: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_EXIST, this.gql);
                break;
            }
            case 3: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]);
                break;
            }
            case 4: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_MAYOR_EXIST, this.gql);
                break;
            }
            case 5: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY, this.dqb, this.gql);
                break;
            }
            default: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]);
            }
        }
        this.kka().aab(this.kkb(), Boolean.FALSE, string);
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 18721: {
                this.aac((ewx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

