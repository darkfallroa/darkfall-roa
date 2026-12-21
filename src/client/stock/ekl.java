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
import spenefett.util.SFGamelogicInfo;

public class ekl
extends ehj {
    private List acoi = ner.rzj();
    private List acoj = ner.rzj();

    public ekl(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        hcp hcp2 = (hcp)this.MessageDelegator.aap(25614, this.getGUID(), this.knu().abob.kle());
        this.MessageDelegator.abd(hcp2);
    }

    private void aaa(hcq hcq2) {
        int[] nArray = hcq2.akha;
        int[] nArray2 = hcq2.akgz;
        if (nArray2 != null && nArray != null && nArray.length == nArray2.length) {
            for (int i = 0; i < nArray2.length; ++i) {
                int n = nArray2[i];
                int n2 = nArray[i];
                this.acoj.add(n);
                this.acoi.add(n2);
            }
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.TradeRoutesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.TradeRoutesHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("Entries", false);
        node.appendChild(element);
        Map map2 = SFGamelogicInfo.ses();
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                int n = (Integer)entry.getKey();
                dre dre2 = (dre)entry.getValue();
                String string = dre2.jmd();
                Element element2 = this.kka().aal("Entry", false);
                element2.appendChild(this.kka().aac(string.toLowerCase(), "Name", false));
                int n2 = this.acoj.indexOf(n);
                if (n2 != -1) {
                    int n3 = (Integer)this.acoi.get(n2);
                    element2.appendChild(this.kka().aac(String.valueOf(n3), "Counter", false));
                } else {
                    element2.appendChild(this.kka().aac(String.valueOf(0), "Counter", false));
                }
                element.appendChild(element2);
            }
        }
    }

    @Override
    protected void kiy() {
        this.acoi = null;
        this.acoj = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 25615: {
                this.aaa((hcq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

