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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hgh
extends mh {
    private static final String[] hTp = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
    private List hTq = kvs.cgy();
    private SFClanAccessLevelType cOR;
    private aho hWU = null;

    public hgh(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bMN().eKK;
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        this.cOR = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!this.cOR.canSeeControlPoints()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hTp.length; ++i2) {
            this.hTq.add(String.valueOf(hTp[i2]));
        }
        iag iag2 = (iag)this.MessageDelegator.a(24071, this.getGUID(), this.bMN().eKK);
        iag2.jse = true;
        this.MessageDelegator.w(iag2);
    }

    private void a(aho aho2) {
        this.hWU = aho2;
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ControlPoints.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ControlPoints.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("ControlPoints", true);
        node.appendChild(element);
        String[] stringArray = this.hWU.axw;
        SFGUID[] sFGUIDArray = this.hWU.axs;
        String[] stringArray2 = this.hWU.axv;
        SFVector3[] sFVector3Array = this.hWU.axt;
        int[] nArray = this.hWU.axu;
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                String string = stringArray2[i2];
                int n3 = nArray[i2];
                SFVector3 sFVector3 = sFVector3Array[i2];
                String string2 = stringArray[i2];
                String string3 = hip.bY(sFVector3);
                try {
                    int n4;
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    char[] cArray = string3.toCharArray();
                    for (n4 = 0; n4 < cArray.length; ++n4) {
                        if (Character.isLetter(cArray[n4])) {
                            stringBuffer.append(cArray[n4]);
                            continue;
                        }
                        stringBuffer2.append(cArray[n4]);
                    }
                    n4 = this.hTq.indexOf(String.valueOf(stringBuffer.toString().toUpperCase())) + 1;
                    int n5 = Integer.valueOf(stringBuffer2.toString());
                    Element element2 = this.Dv().b("ControlPoint", true);
                    element2.appendChild(this.Dv().b(string, "Name", false));
                    element2.appendChild(this.Dv().b(string2, "FullName", false));
                    element2.appendChild(this.Dv().b(String.valueOf(n3), "Counter", false));
                    element2.appendChild(this.Dv().b(String.valueOf(n4), "CoordinateX", false));
                    element2.appendChild(this.Dv().b(String.valueOf(n5), "CoordinateY", false));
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
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 24072: {
                this.a((aho)sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.cOR = null;
        this.hWU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

