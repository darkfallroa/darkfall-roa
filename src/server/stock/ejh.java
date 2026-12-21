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

public class ejh
extends mh {
    private int coM = -1;

    public ejh(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.coM = sFGUID == null || !sFGUID.equals(this.L) ? SFClanAccessLevelType.NoMember.ordinal() : this.bMN().coM;
        this.c();
    }

    private void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.coM).canSeeRostersSection()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RostersHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("ControlsNode", false);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.coM);
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.RostersHarvester;
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFWebGateClanRequest sFWebGateClanRequest2 = (SFWebGateClanRequest)((Object)list.get(i2));
            String string = sFWebGateClanRequest2.toString();
            int n3 = sFWebGateClanRequest2.ordinal();
            Element element2 = this.Dv().b("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateClanRequest2.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n3));
            element2.setAttribute("Display".toLowerCase(), string);
            element2.setAttribute("Sort".toLowerCase(), String.valueOf(i2));
            element.appendChild(element2);
            if (i2 != 0) continue;
            Element element3 = this.Dv().b("Attributes", false);
            Element element4 = this.Dv().b(Boolean.TRUE.toString().toLowerCase(), "Attribute", false);
            element4.setAttribute("Index".toLowerCase(), "Selected".toLowerCase());
            element3.appendChild(element4);
            element2.appendChild(element3);
        }
        node.appendChild(element);
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

