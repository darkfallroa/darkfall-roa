// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cny
extends kob {
    private SFGUID[] bwF = null;
    private int[] dQT = null;
    private Map dQU = kvs.cgz();

    public cny(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMO().nu();
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID sFGUID2 = this.bMN().eKK;
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        if (n2 < SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        int[] nArray = this.bMO().bxO();
        int[] nArray2 = this.bMO().bJZ();
        int[] nArray3 = this.bMO().bJY();
        String[] stringArray = this.bMO().bxM();
        if (nArray == null || nArray.length == 0 || nArray2 == null || nArray2.length == 0 || nArray3 == null || nArray3.length == 0 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray3.length || stringArray.length != nArray.length) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            SFGUID sFGUID;
            this.dQU.put(nArray[i2], stringArray[i2]);
            sFGUIDArray[i2] = sFGUID = bvd.jH(nArray[i2]);
        }
        bca bca2 = (bca)this.MessageDelegator.a(13893, this.getGUID(), this.bMN().eKK);
        bca2.kc = this.bMN().eNN.EC();
        bca2.bwE = this.bMN().coM;
        bca2.bwF = sFGUIDArray;
        bca2.bwG = nArray3;
        bca2.bwH = nArray2;
        this.MessageDelegator.w(bca2);
    }

    private void a(fur fur2) {
        this.bwF = fur2.bwF;
        this.dQT = fur2.gUN;
        if (this.bwF == null || this.dQT == null || this.bwF.length == 0 || this.dQT.length == 0) {
            dkh.c(5, "handleMemberPromoteDemoteResponseMessage", "ERROR!!!");
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            return;
        }
        boolean bl2 = fur2.gkf;
        if (!bl2) {
            int n2 = this.dQT[0];
            if (SFClanOperationsResult.isValidOrdinal(n2)) {
                SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[this.dQT[0]];
                switch (sFClanOperationsResult) {
                    case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                        this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                        this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                        this.Dt();
                        break;
                    }
                    case INVALID_ACCESS_LEVEL: {
                        this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                        this.Dt();
                        break;
                    }
                    default: {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                        this.Dt();
                        break;
                    }
                }
            } else {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
            }
            return;
        }
        this.fz();
        this.Dt();
    }

    private void fz() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (int i2 = 0; i2 < this.dQT.length; ++i2) {
            int n2 = this.dQT[i2];
            if (SFClanOperationsResult.isValidOrdinal(n2)) {
                int n3 = this.bwF[i2].getObjectSpaceGUID();
                String string = (String)this.dQU.get(n3);
                String string2 = "";
                switch (SFClanOperationsResult.getValueByOrdinal(n2)) {
                    case OPERATION_NEEDS_HIGHER_RANK: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]);
                        break;
                    }
                    case TARGET_PLAYER_NOT_CLANMEMBER: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, string);
                        break;
                    }
                    case PLAYER_RANK_ALREADY_CHANGED: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_RANK_ALREADY_CHANGED, string);
                        break;
                    }
                    case OPERATION_SUCCESSFULL: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL, string);
                        break;
                    }
                    case PROMOTION_OPERATION_SUCCESSFULL: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PROMOTION_OPERATION_SUCCESSFULL, string);
                        break;
                    }
                    case DEMOTION_OPERATION_SUCCESSFULL: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DEMOTION_OPERATION_SUCCESSFULL, string);
                        break;
                    }
                    case CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST, new String[0]);
                        break;
                    }
                    case NEW_RANK_IS_THE_SAME: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NEW_RANK_IS_THE_SAME, new String[0]);
                        break;
                    }
                    case TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER, new String[0]);
                        break;
                    }
                    default: {
                        string2 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]);
                    }
                }
                Element element2 = this.Dv().b("Result", false);
                element2.appendChild(this.Dv().b(string2, "Message", false));
                element.appendChild(element2);
                continue;
            }
            Element element3 = this.Dv().b("Result", false);
            element3.appendChild(this.Dv().d(this.bwF[i2].getObjectSpaceGUID(), false));
            element3.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]), "Message", false));
            element.appendChild(element3);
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
            case 13894: {
                this.a((fur)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.bwF = null;
        this.dQT = null;
        this.dQU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

