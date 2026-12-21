// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class edf
extends eca {
    public static final int abso = 333;
    private SFGUID esz = null;
    private SFGUID lms = null;
    private String gql = null;
    private List absp = ner.rzj();
    private String[] absq = null;

    public edf(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        this.esz = this.kly().auz();
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.lms = this.kly().bod();
        if (this.lms == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.gql = this.kly().dxa();
        if (this.gql == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canManageBindedPlayers()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        int n = this.kly().kkn();
        switch (n) {
            case 333: {
                int[] nArray = this.kly().kkq();
                this.absq = this.kly().kko();
                if (nArray == null || nArray.length == 0 || this.absq == null || this.absq.length == 0 || this.absq.length != nArray.length) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
                SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
                int[] nArray2 = new int[nArray.length];
                for (int i = 0; i < nArray.length; ++i) {
                    this.absp.add(nArray[i]);
                    sFGUIDArray[i] = net.dwn(nArray[i]);
                    nArray2[i] = 13;
                }
                ezb ezb2 = (ezb)this.MessageDelegator.aap(13904, this.getGUID(), this.esz);
                ezb2.bgq(this.klx().abob.kle());
                ezb2.aaq(sFGUIDArray);
                ezb2.als(this.lms);
                ezb2.abn(nArray2);
                ezb2.avf(true);
                ezb2.blt(this.klx().abob.kle().getObjectSpaceGUID());
                this.MessageDelegator.abd(ezb2);
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
        }
    }

    private void aaa(ezc ezc2) {
        boolean bl = ezc2.kue();
        if (bl) {
            int n = ezc2.kuf();
            switch (n) {
                case 17: {
                    this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
                    this.kjz();
                    return;
                }
                case 18: {
                    this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                    this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                    this.kjz();
                    return;
                }
                case 19: {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_OWN_CITY, this.gql));
                    this.kjz();
                    return;
                }
            }
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID[] sFGUIDArray = ezc2.kua();
        int[] nArray = ezc2.kug();
        this.aaa(sFGUIDArray, nArray);
        this.kjz();
    }

    private void aaa(SFGUID[] sFGUIDArray, int[] nArray) {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID = sFGUIDArray[i];
            int n = nArray[i];
            int n2 = sFGUID.getObjectSpaceGUID();
            Integer n3 = this.absp.indexOf(n2);
            if (n3 == null || n3 < 0 || n3 > this.absq.length) {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
                return;
            }
            String string = "";
            try {
                string = this.absq[n3];
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                string = "Invalid";
            }
            Element element2 = this.kka().aal("Result", false);
            element2.appendChild(this.kka().aax(sFGUID.getObjectSpaceGUID(), false));
            switch (n) {
                case 13: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE, string, this.gql), "Message", false));
                    break;
                }
                case 20: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE, string, this.gql), "Message", false));
                    break;
                }
                default: {
                    element2.appendChild(this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]), "Message", false));
                }
            }
            element.appendChild(element2);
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
            case 13905: {
                this.aaa((ezc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.esz = null;
        this.lms = null;
        this.gql = null;
        this.absp = null;
        this.absq = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

