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

public class edk
extends ecb {
    private List absr = null;

    public edk(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.klx().abny;
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeClanControls()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanManagementHarvester;
        this.absr = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanManagementHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanManagementHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("ControlsNode", false);
        for (int i = 0; i < this.absr.size(); ++i) {
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)this.absr.get(i));
            int n2 = sFWebGateClanRequest.ordinal();
            Element element2 = this.kka().aal("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateClanRequest.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n2));
            element2.setAttribute("Display".toLowerCase(), sFWebGateClanRequest.getName());
            element2.setAttribute("Sort".toLowerCase(), String.valueOf(i));
            if (i == 0) {
                Element element3 = this.kka().aal("Attributes", false);
                Element element4 = this.kka().aac(Boolean.TRUE.toString(), "Attribute", false);
                element4.setAttribute("Index".toLowerCase(), "Selected".toLowerCase());
                element3.appendChild(element4);
                element2.appendChild(element3);
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.absr = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

