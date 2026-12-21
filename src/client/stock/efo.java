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
import spenefett.util.SFGUID;

public class efo
extends ecb {
    private int abnz = -1;

    public efo(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.abnz = sFGUID == null || !sFGUID.equals(this.esz) ? SFClanAccessLevelType.NoMember.ordinal() : this.klx().abnz;
        this.kjd();
    }

    private void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.abnz).canSeeRostersSection()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RostersHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("ControlsNode", false);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.abnz);
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.RostersHarvester;
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        for (int i = 0; i < list.size(); ++i) {
            SFWebGateClanRequest sFWebGateClanRequest2 = (SFWebGateClanRequest)((Object)list.get(i));
            String string = sFWebGateClanRequest2.toString();
            int n2 = sFWebGateClanRequest2.ordinal();
            Element element2 = this.kka().aal("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateClanRequest2.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n2));
            element2.setAttribute("Display".toLowerCase(), string);
            element2.setAttribute("Sort".toLowerCase(), String.valueOf(i));
            element.appendChild(element2);
            if (i != 0) continue;
            Element element3 = this.kka().aal("Attributes", false);
            Element element4 = this.kka().aac(Boolean.TRUE.toString().toLowerCase(), "Attribute", false);
            element4.setAttribute("Index".toLowerCase(), "Selected".toLowerCase());
            element3.appendChild(element4);
            element2.appendChild(element3);
        }
        node.appendChild(element);
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

