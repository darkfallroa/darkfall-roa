// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$QuestFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;

public class kcg
extends afz {
    private Map kjj = kvs.cgz();
    private int hUG = Filters$QuestFilters.Active.ordinal();
    private int ia = 8;

    public kcg(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        boolean bl2 = this.bId().eNN.bpg();
        if (!bl2) {
            this.bWU();
            this.Dt();
            return;
        }
        this.hUG = this.bIe().boO();
        if (!Filters$QuestFilters.isValidOrdinal(this.hUG)) {
            this.hUG = Filters$QuestFilters.Active.ordinal();
            this.ia = 8;
        } else if (this.hUG != Filters$QuestFilters.Active.ordinal()) {
            this.ia = 9;
        }
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), this.bId().eNN.EC());
        dlt2.mP(true);
        dlt2.ok(this.ia);
        this.MessageDelegator.w(dlt2);
    }

    private void a(lhi lhi2) {
        int[] nArray = lhi2.lji;
        int[] nArray2 = lhi2.ljj;
        if (nArray != null && nArray.length > 0 && nArray2 != null && nArray2.length > 0) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n2 = nArray[i2];
                String string = hsj.bvJ().getName(n2);
                if (string == null) continue;
                int n3 = nArray2[i2];
                this.kjj.put(string, n3);
            }
        }
        this.d();
        this.Dt();
    }

    private void bWU() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.QuestsDiaryHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.QuestsDiaryHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        node.appendChild(this.Dv().b("TriggerDeny", "PluginCase", false));
    }

    @Override
    protected void d() {
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.QuestsDiaryHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.QuestsDiaryHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
        Element element = this.Dv().b("Factions", false);
        node.appendChild(element);
        node.appendChild(this.Dv().b(String.valueOf(this.hUG), "QuestFilter", false));
        for (Map.Entry object2 : this.kjj.entrySet()) {
            Object object3;
            String i2 = "";
            object = (String)object2.getKey();
            fcv fcv2 = hsj.bvJ().hv((String)object);
            if (fcv2 != null && fcv2 instanceof cex) {
                object3 = (cex)fcv2;
                String string = ((cex)object3).Km();
                if (string != null) {
                    i2 = string.contains("//") ? string.substring(string.lastIndexOf("//") + 2, string.length()) : string;
                }
                i2 = i2.replace(".dds", "");
                i2 = i2.replace(" ", "_").toLowerCase();
            }
            object = lft.rx((String)object);
            object3 = this.Dv().b("Faction", false);
            object3.appendChild(this.Dv().b(i2, "IconFileName", false));
            object3.appendChild(this.Dv().b((String)object, "FactionName", false));
            object3.appendChild(this.Dv().b(String.valueOf(object2.getValue()), "Counter", false));
            element.appendChild((Node)object3);
        }
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element2);
        if (this.tR) {
            Element element3 = this.Dv().b("QuestsDiaryLiveFilter", false);
            for (int i2 = 0; i2 < Filters$QuestFilters.values().length; ++i2) {
                object = this.Dv().b("QuestFilter", false);
                object.appendChild(this.Dv().b(String.valueOf(Filters$QuestFilters.values()[i2].ordinal()), "Index", false));
                object.appendChild(this.Dv().b(Filters$QuestFilters.values()[i2].getName(), "Name", false));
                if (i2 == this.hUG) {
                    object.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element3.appendChild((Node)object);
            }
            node.appendChild(element3);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 10265: {
                this.a((lhi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.kjj = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

