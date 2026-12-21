// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aqc
extends mh {
    private efm aOC = null;

    public aqc(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        ax ax2 = (ax)this.MessageDelegator.a(18737, this.getGUID(), bvd.cWf);
        ax2.jse = true;
        this.MessageDelegator.w(ax2);
    }

    private void a(efm efm2) {
        if (efm2.fiC == null || efm2.csK == null || efm2.cKs == null || efm2.fiD == null || efm2.fiB == null || efm2.fiC.length != efm2.csK.length || efm2.csK.length != efm2.cKs.length || efm2.cKs.length != efm2.fiD.length || efm2.fiD.length != efm2.fiB.length) {
            dkh.c(5, this.getClass().getName(), "handleCityListResponseMessage emtpy or invalid response.");
        } else {
            this.aOC = efm2;
        }
        this.d();
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.Dt();
                break;
            }
            case 18738: {
                this.a((efm)sFMessageBase);
            }
        }
    }

    @Override
    protected void d() {
        this.Dv().bi(this.Dw());
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Clans", false);
        node.appendChild(element);
        ArrayList arrayList = kvs.cgy();
        Element element2 = this.Dv().b("Cities", false);
        node.appendChild(element2);
        if (this.aOC != null) {
            int[] nArray = this.aOC.fiB;
            String[] stringArray = this.aOC.csK;
            SFVector3[] sFVector3Array = this.aOC.cKs;
            SFGUID[] sFGUIDArray = this.aOC.fiC;
            float[] fArray = this.aOC.fiD;
            String[] stringArray2 = this.aOC.anE;
            SFGUID[] sFGUIDArray2 = this.aOC.boo;
            if (sFGUIDArray != null) {
                for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                    int n2 = nArray[i2];
                    String string = stringArray[i2];
                    SFVector3 sFVector3 = sFVector3Array[i2];
                    float f2 = fArray[i2];
                    String string2 = stringArray2[i2];
                    SFGUID sFGUID = sFGUIDArray2[i2];
                    Element element3 = this.Dv().b("City", false);
                    element3.setAttribute("Name", string);
                    element3.setAttribute("Type", String.valueOf(n2));
                    element3.setAttribute("X", String.valueOf(sFVector3.x));
                    element3.setAttribute("Y", String.valueOf(sFVector3.z));
                    element3.setAttribute("SFRadius", String.valueOf(f2));
                    element2.appendChild(element3);
                    if (sFGUID == null || sFGUID.equals(bvd.cVR) || string2 == null || string2.trim().equals("")) continue;
                    element3.appendChild(this.Dv().b(sFGUID, false));
                    if (arrayList.contains(string2)) continue;
                    arrayList.add(string2);
                    Element element4 = this.Dv().b("Clan", false);
                    element.appendChild(element4);
                    element4.appendChild(this.Dv().b(string2, "ClanName", false));
                    element4.appendChild(this.Dv().b(sFGUID, false));
                    if (!sFGUID.equals(this.bMN().eKK)) continue;
                    element4.appendChild(this.Dv().b(String.valueOf(1), "MyClan", false));
                }
            }
        }
        arrayList.clear();
        arrayList = null;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.Dv().a(this.Dw(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.aOC = null;
        fin.iV(this.bMO().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

