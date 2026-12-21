// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class edj
extends ecb {
    private static final String[] abta = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
    private List aayz = ner.rzj();
    private SFClanAccessLevelType aayu;
    private fim abtb = null;

    public edj(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.klx().abny;
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        this.aayu = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!this.aayu.canSeeControlPoints()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        for (int i = 0; i < abta.length; ++i) {
            this.aayz.add(String.valueOf(abta[i]));
        }
        fil fil2 = (fil)this.MessageDelegator.aap(24071, this.getGUID(), this.klx().abny);
        fil2.acom = true;
        this.MessageDelegator.abd(fil2);
    }

    private void aaa(fim fim2) {
        this.abtb = fim2;
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ControlPoints.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ControlPoints.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("ControlPoints", true);
        node.appendChild(element);
        String[] stringArray = this.abtb.ahls;
        SFGUID[] sFGUIDArray = this.abtb.ahlo;
        String[] stringArray2 = this.abtb.ahlr;
        SFVector3[] sFVector3Array = this.abtb.ahlp;
        int[] nArray = this.abtb.ahlq;
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                String string = stringArray2[i];
                int n2 = nArray[i];
                SFVector3 sFVector3 = sFVector3Array[i];
                String string2 = stringArray[i];
                String string3 = SFDarkfallConfig.ajh(sFVector3);
                try {
                    int n3;
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    char[] cArray = string3.toCharArray();
                    for (n3 = 0; n3 < cArray.length; ++n3) {
                        if (Character.isLetter(cArray[n3])) {
                            stringBuffer.append(cArray[n3]);
                            continue;
                        }
                        stringBuffer2.append(cArray[n3]);
                    }
                    n3 = this.aayz.indexOf(String.valueOf(stringBuffer.toString().toUpperCase())) + 1;
                    int n4 = Integer.valueOf(stringBuffer2.toString());
                    Element element2 = this.kka().aal("ControlPoint", true);
                    element2.appendChild(this.kka().aac(string, "Name", false));
                    element2.appendChild(this.kka().aac(string2, "FullName", false));
                    element2.appendChild(this.kka().aac(String.valueOf(n2), "Counter", false));
                    element2.appendChild(this.kka().aac(String.valueOf(n3), "CoordinateX", false));
                    element2.appendChild(this.kka().aac(String.valueOf(n4), "CoordinateY", false));
                    element.appendChild(element2);
                    continue;
                }
                catch (Exception exception) {
                    assert (false);
                    continue;
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 24072: {
                this.aaa((fim)sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.aayu = null;
        this.abtb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

