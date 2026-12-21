// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;

public class ihy
extends afz {
    private List iSE = kvs.cgy();
    private List iSF = kvs.cgy();

    public ihy(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        dzn dzn2 = (dzn)this.MessageDelegator.a(25614, this.getGUID(), this.bId().eNN.EC());
        this.MessageDelegator.w(dzn2);
    }

    private void a(hna hna2) {
        int[] nArray = hna2.ipX;
        int[] nArray2 = hna2.ipW;
        if (nArray2 != null && nArray != null && nArray.length == nArray2.length) {
            for (int i2 = 0; i2 < nArray2.length; ++i2) {
                int n2 = nArray2[i2];
                int n3 = nArray[i2];
                this.iSF.add(n2);
                this.iSE.add(n3);
            }
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.TradeRoutesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.TradeRoutesHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Entries", false);
        node.appendChild(element);
        Map map2 = hsj.bwQ();
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                int n2 = (Integer)entry.getKey();
                hxb hxb2 = (hxb)entry.getValue();
                String string = hxb2.byA();
                Element element2 = this.Dv().b("Entry", false);
                element2.appendChild(this.Dv().b(string.toLowerCase(), "Name", false));
                int n3 = this.iSF.indexOf(n2);
                if (n3 != -1) {
                    int n4 = (Integer)this.iSE.get(n3);
                    element2.appendChild(this.Dv().b(String.valueOf(n4), "Counter", false));
                } else {
                    element2.appendChild(this.Dv().b(String.valueOf(0), "Counter", false));
                }
                element.appendChild(element2);
            }
        }
    }

    @Override
    protected void e() {
        this.iSE = null;
        this.iSF = null;
        this.MessageDelegator.bv(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 25615: {
                this.a((hna)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

