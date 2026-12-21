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

public class cia
extends mh {
    private SFGUID[] dFA;
    private int qD = 0;
    private Map dFB = kvs.cgz();

    @Override
    public void b() {
        hyn hyn2 = (hyn)this.MessageDelegator.a(24843, this.getGUID(), bvd.cWU);
        this.MessageDelegator.w(hyn2);
    }

    private void a(jrc jrc2) {
        this.dFA = jrc2.dFA;
        if (this.dFA != null && this.dFA.length > 0) {
            for (SFGUID sFGUID : this.dFA) {
                khs khs2 = (khs)this.MessageDelegator.a(24845, this.getGUID(), sFGUID);
                this.MessageDelegator.w(khs2);
                ++this.qD;
            }
            return;
        }
        this.d();
        this.Dt();
    }

    private void a(lix lix2) {
        --this.qD;
        SFGUID sFGUID = lix2.cC();
        assert (!this.dFB.containsKey(sFGUID)) : " Already A Reponse Received For This Fortress";
        String string = lix2.dHB;
        String string2 = lix2.abW;
        SFGUID sFGUID2 = lix2.abX;
        this.dFB.put(sFGUID, new hir(string, string2, sFGUID2));
        if (this.qD == 0) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.FortressesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.FortressesHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.FortresHistoryHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        if (!this.dFB.isEmpty()) {
            for (Map.Entry entry : this.dFB.entrySet()) {
                String string = (String)((hir)entry.getValue()).fGI;
                String string2 = (String)((hir)entry.getValue()).fGJ;
                Element element2 = this.Dv().b("Fortress", false);
                node.appendChild(element2);
                Element element3 = this.Dv().b("FortressNode", false);
                element2.appendChild(element3);
                element3.appendChild(this.Dv().b(string, "FortressName", false));
                element3.appendChild(this.Dv().b(string2, "Owner", false));
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 24844: {
                this.a((jrc)sFMessageBase);
                break;
            }
            case 24846: {
                this.a((lix)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public cia(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void e() {
        this.dFA = null;
        this.dFB = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

