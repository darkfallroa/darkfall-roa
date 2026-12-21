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

public class ejm
extends ehj {
    public ejm(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.FightsParent.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For  Harvester:" + SFWebGateJournalRequest.FightsParent.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("ControlsNode", false);
        List list = SFWebGateJournalRequest.FightsParent.getChildren();
        for (int i = 0; i < list.size(); ++i) {
            SFWebGateJournalRequest sFWebGateJournalRequest = (SFWebGateJournalRequest)((Object)list.get(i));
            int n = sFWebGateJournalRequest.ordinal();
            Element element2 = this.kka().aal("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateJournalRequest.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n));
            element2.setAttribute("Display".toLowerCase(), sFWebGateJournalRequest.getName());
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
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

