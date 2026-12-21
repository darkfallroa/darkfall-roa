// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ffa
extends afz {
    public ffa(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.FightsParent.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For  Harvester:" + SFWebGateJournalRequest.FightsParent.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("ControlsNode", false);
        List list = SFWebGateJournalRequest.FightsParent.getChildren();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFWebGateJournalRequest sFWebGateJournalRequest = (SFWebGateJournalRequest)((Object)list.get(i2));
            int n2 = sFWebGateJournalRequest.ordinal();
            Element element2 = this.Dv().b("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateJournalRequest.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n2));
            element2.setAttribute("Display".toLowerCase(), sFWebGateJournalRequest.getName());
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
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

