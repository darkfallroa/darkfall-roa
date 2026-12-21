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

public class hvr
extends mh {
    private List eqk = null;

    public hvr(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeeClanEmpire()) {
            if (this.bMN().eKK != null) {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
            } else {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
            return;
        }
        this.eqk = SFWebGateClanRequest.ClanEmpireHarvester.getChildren(sFClanAccessLevelType);
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("ControlsNode", false);
        for (int i2 = 0; i2 < this.eqk.size(); ++i2) {
            boolean bl2;
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)this.eqk.get(i2));
            boolean bl3 = bl2 = this.bMN().eKK != null && this.bMN().eKK.equals(this.L);
            if (sFWebGateClanRequest.getRequiredAccessLevel() != SFClanAccessLevelType.NoMember && (!bl2 || this.bMN().coM < sFWebGateClanRequest.getRequiredAccessLevel().ordinal())) continue;
            int n3 = sFWebGateClanRequest.ordinal();
            Element element2 = this.Dv().b("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateClanRequest.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n3));
            element2.setAttribute("Display".toLowerCase(), sFWebGateClanRequest.getName());
            element2.setAttribute("Sort".toLowerCase(), String.valueOf(i2));
            if (i2 == 0) {
                Element element3 = this.Dv().b("Attributes", false);
                Element element4 = this.Dv().b(Boolean.TRUE.toString(), "Attribute", false);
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
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.eqk = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

