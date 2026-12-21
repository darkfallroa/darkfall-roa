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

public class efa
extends ecb {
    private ewq abxq = null;

    public efa(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), net.aagg);
        ewp2.acom = true;
        this.MessageDelegator.abd(ewp2);
    }

    private void aaa(ewq ewq2) {
        if (ewq2.aght == null || ewq2.aghr == null || ewq2.aghs == null || ewq2.aghu == null || ewq2.aghq == null || ewq2.aght.length != ewq2.aghr.length || ewq2.aghr.length != ewq2.aghs.length || ewq2.aghs.length != ewq2.aghu.length || ewq2.aghu.length != ewq2.aghq.length) {
            nhv.aav(5, this.getClass().getName(), "handleCityListResponseMessage emtpy or invalid response.");
        } else {
            this.abxq = ewq2;
        }
        this.kls();
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.kjz();
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
            }
        }
    }

    @Override
    protected void kls() {
        this.kka().aub(this.kkb());
        Node node = this.kka().klo();
        Element element = this.kka().aal("Clans", false);
        node.appendChild(element);
        ArrayList arrayList = ner.rzj();
        Element element2 = this.kka().aal("Cities", false);
        node.appendChild(element2);
        if (this.abxq != null) {
            int[] nArray = this.abxq.aghq;
            String[] stringArray = this.abxq.aghr;
            SFVector3[] sFVector3Array = this.abxq.aghs;
            SFGUID[] sFGUIDArray = this.abxq.aght;
            float[] fArray = this.abxq.aghu;
            String[] stringArray2 = this.abxq.aghv;
            SFGUID[] sFGUIDArray2 = this.abxq.aghw;
            if (sFGUIDArray != null) {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    int n = nArray[i];
                    String string = stringArray[i];
                    SFVector3 sFVector3 = sFVector3Array[i];
                    float f = fArray[i];
                    String string2 = stringArray2[i];
                    SFGUID sFGUID = sFGUIDArray2[i];
                    Element element3 = this.kka().aal("City", false);
                    element3.setAttribute("Name", string);
                    element3.setAttribute("Type", String.valueOf(n));
                    element3.setAttribute("X", String.valueOf(sFVector3.x));
                    element3.setAttribute("Y", String.valueOf(sFVector3.z));
                    element3.setAttribute("SFRadius", String.valueOf(f));
                    element2.appendChild(element3);
                    if (sFGUID == null || sFGUID.equals(net.boys) || string2 == null || string2.trim().equals("")) continue;
                    element3.appendChild(this.kka().abj(sFGUID, false));
                    if (arrayList.contains(string2)) continue;
                    arrayList.add(string2);
                    Element element4 = this.kka().aal("Clan", false);
                    element.appendChild(element4);
                    element4.appendChild(this.kka().aac(string2, "ClanName", false));
                    element4.appendChild(this.kka().abj(sFGUID, false));
                    if (!sFGUID.equals(this.klx().abny)) continue;
                    element4.appendChild(this.kka().aac(String.valueOf(1), "MyClan", false));
                }
            }
        }
        arrayList.clear();
        arrayList = null;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.kka().aab(this.kkb(), false, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.kjz();
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abxq = null;
        ebs.atq(this.kly().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

