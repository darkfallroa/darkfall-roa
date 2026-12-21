// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eds
extends ecb {
    private SFGUID[] abuk;
    private int dpu = 0;
    private Map abul = ner.rzk();

    @Override
    public void eck() {
        fmz fmz2 = (fmz)this.MessageDelegator.aap(24843, this.getGUID(), net.bpbe);
        this.MessageDelegator.abd(fmz2);
    }

    private void aaa(fna fna2) {
        this.abuk = fna2.abuk;
        if (this.abuk != null && this.abuk.length > 0) {
            for (SFGUID sFGUID : this.abuk) {
                fnc fnc2 = (fnc)this.MessageDelegator.aap(24845, this.getGUID(), sFGUID);
                this.MessageDelegator.abd(fnc2);
                ++this.dpu;
            }
            return;
        }
        this.kls();
        this.kjz();
    }

    private void aaa(fnd fnd2) {
        --this.dpu;
        SFGUID sFGUID = fnd2.aej();
        assert (!this.abul.containsKey(sFGUID)) : " Already A Reponse Received For This Fortress";
        String string = fnd2.lzo;
        String string2 = fnd2.ngj;
        SFGUID sFGUID2 = fnd2.ngk;
        this.abul.put(sFGUID, new nlc(string, string2, sFGUID2));
        if (this.dpu == 0) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.FortressesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.FortressesHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.FortresHistoryHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        if (!this.abul.isEmpty()) {
            for (Map.Entry entry : this.abul.entrySet()) {
                String string = (String)((nlc)entry.getValue()).bszv;
                String string2 = (String)((nlc)entry.getValue()).bszw;
                Element element2 = this.kka().aal("Fortress", false);
                node.appendChild(element2);
                Element element3 = this.kka().aal("FortressNode", false);
                element2.appendChild(element3);
                element3.appendChild(this.kka().aac(string, "FortressName", false));
                element3.appendChild(this.kka().aac(string2, "Owner", false));
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 24844: {
                this.aaa((fna)sFMessageBase);
                break;
            }
            case 24846: {
                this.aaa((fnd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public eds(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kiy() {
        this.abuk = null;
        this.abul = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

