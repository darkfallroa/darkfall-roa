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

public class kqc
extends afz {
    public kqc(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.FriendsRequestParent.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsRequestParent.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("ControlsNode", false);
        SFWebGateJournalRequest sFWebGateJournalRequest = SFWebGateJournalRequest.FriendsRequestParent;
        List list = sFWebGateJournalRequest.getChildren();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFWebGateJournalRequest sFWebGateJournalRequest2 = (SFWebGateJournalRequest)((Object)list.get(i2));
            String string = sFWebGateJournalRequest2.getDisplayName();
            int n2 = sFWebGateJournalRequest2.ordinal();
            Element element2 = this.Dv().b("Control", false);
            element2.setAttribute("ID".toLowerCase(), sFWebGateJournalRequest2.name());
            element2.setAttribute("Action".toLowerCase(), String.valueOf(n2));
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

