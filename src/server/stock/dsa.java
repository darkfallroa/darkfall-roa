// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dsa
extends kob {
    private String fG = null;
    private String cV = null;
    private int eCA = -1;

    public dsa(dzx dzx2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canChangeMayors()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.eCA = this.bMO().VA();
        switch (this.eCA) {
            case 0: 
            case 1: {
                String[] stringArray = this.bMO().bxM();
                if (stringArray == null || stringArray.length != 1 || stringArray[0] == null) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
                this.cV = stringArray[0];
                this.fG = this.bMO().pe();
                if (this.fG == null || this.fG.trim().equals("")) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
                int[] nArray = this.bMO().bxO();
                SFGUID sFGUID = this.bMO().el();
                if (nArray == null || nArray.length != 1 || sFGUID == null) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
                SFGUID sFGUID2 = bvd.jH(nArray[0]);
                kpk kpk2 = (kpk)this.MessageDelegator.a(18720, this.getGUID(), sFGUID);
                kpk2.ia = this.eCA;
                kpk2.kT = sFGUID2;
                this.MessageDelegator.w(kpk2);
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.Dt();
            }
        }
    }

    private void b(dpf dpf2) {
        String string = "";
        int n2 = dpf2.cW;
        switch (n2) {
            case 0: {
                if (this.eCA == 0) {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_ADDED, this.cV, this.fG);
                    heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.bMN().eKK);
                    heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MAYOR_ADDED);
                    heu2.aKO = new hbe[]{new lns(this.fG), new lns(this.cV)};
                    this.MessageDelegator.w(heu2);
                    break;
                }
                if (this.eCA != 1) break;
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_REMOVED, this.cV, this.fG);
                heu heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.bMN().eKK);
                heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MAYOR_REMOVED);
                heu3.aKO = new hbe[]{new lns(this.fG), new lns(this.cV)};
                this.MessageDelegator.w(heu3);
                break;
            }
            case 1: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]);
                break;
            }
            case 2: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_EXIST, this.fG);
                break;
            }
            case 3: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]);
                break;
            }
            case 4: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_MAYOR_EXIST, this.fG);
                break;
            }
            case 5: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY, this.cV, this.fG);
                break;
            }
            default: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]);
            }
        }
        this.Dv().a(this.Dw(), Boolean.FALSE, string);
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 18721: {
                this.b((dpf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

