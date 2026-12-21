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

public class efh
extends eca {
    private SFGUID[] abyi = null;
    private int[] abyj = null;
    private Map aboz = ner.rzk();

    public efh(ecf ecf2) {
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
        if (n < SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        int[] nArray = this.kly().kkq();
        int[] nArray2 = this.kly().kmp();
        int[] nArray3 = this.kly().kmo();
        String[] stringArray = this.kly().kko();
        if (nArray == null || nArray.length == 0 || nArray2 == null || nArray2.length == 0 || nArray3 == null || nArray3.length == 0 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray3.length || stringArray.length != nArray.length) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            SFGUID sFGUID;
            this.aboz.put(nArray[i], stringArray[i]);
            sFGUIDArray[i] = sFGUID = net.dwn(nArray[i]);
        }
        fba fba2 = (fba)this.MessageDelegator.aap(13893, this.getGUID(), this.klx().abny);
        fba2.aglw = this.klx().abob.kle();
        fba2.afoz = this.klx().abnz;
        fba2.abyi = sFGUIDArray;
        fba2.abop = nArray3;
        fba2.aboq = nArray2;
        this.MessageDelegator.abd(fba2);
    }

    private void aaa(fbb fbb2) {
        this.abyi = fbb2.abyi;
        this.abyj = fbb2.agpf;
        if (this.abyi == null || this.abyj == null || this.abyi.length == 0 || this.abyj.length == 0) {
            nhv.aav(5, "handleMemberPromoteDemoteResponseMessage", "ERROR!!!");
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            return;
        }
        boolean bl = fbb2.agpg;
        if (!bl) {
            int n = this.abyj[0];
            if (SFClanOperationsResult.isValidOrdinal(n)) {
                SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[this.abyj[0]];
                switch (sFClanOperationsResult) {
                    case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                        this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                        this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                        this.kjz();
                        break;
                    }
                    case INVALID_ACCESS_LEVEL: {
                        this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                        this.kjz();
                        break;
                    }
                    default: {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                        this.kjz();
                        break;
                    }
                }
            } else {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
            }
            return;
        }
        this.kmz();
        this.kjz();
    }

    private void kmz() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (int i = 0; i < this.abyj.length; ++i) {
            int n = this.abyj[i];
            if (SFClanOperationsResult.isValidOrdinal(n)) {
                int n2 = this.abyi[i].getObjectSpaceGUID();
                String string = (String)this.aboz.get(n2);
                String string2 = "";
                switch (SFClanOperationsResult.getValueByOrdinal(n)) {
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
                Element element2 = this.kka().aal("Result", false);
                element2.appendChild(this.kka().aac(string2, "Message", false));
                element.appendChild(element2);
                continue;
            }
            Element element3 = this.kka().aal("Result", false);
            element3.appendChild(this.kka().aax(this.abyi[i].getObjectSpaceGUID(), false));
            element3.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]), "Message", false));
            element.appendChild(element3);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13894: {
                this.aaa((fbb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abyi = null;
        this.abyj = null;
        this.aboz = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

