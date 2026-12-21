// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class jq {
    private Document pf = null;
    private String pg = "";
    private String ph = "";
    private String pi = "";
    private SFVector3 Position;
    private String pj = "";
    private String pk = "";
    private List pl = kvs.cgy();
    private List pm = kvs.cgy();
    private List pn = kvs.cgy();
    private int po = 0;
    private List pp = kvs.cgy();

    private void gx() {
        this.pg = "";
        this.ph = "";
        this.pj = "";
        this.pk = "";
        this.pl.clear();
        this.pm.clear();
        this.pn.clear();
        this.pp.clear();
    }

    public String I(String string) {
        block5: {
            try {
                this.pf = jqv.pK(string);
                Node node = jqv.f("SFInteractionTemplate", this.pf);
                if (node == null) {
                    assert (false);
                    return "No name";
                }
                Node node2 = jqv.f("SFInteraction", node);
                if (node2 != null) {
                    Node node3 = jqv.f("InteractionName", node2);
                    return jqv.dJ(node3);
                }
            }
            catch (kfc kfc2) {
                if (s) break block5;
                throw new AssertionError((Object)kfc2.getMessage());
            }
        }
        return "No name";
    }

    public void j(jtz jtz2) {
        try {
            this.gx();
            this.pf = jqv.al(jtz2);
            Node node = jqv.f("SFInteractionTemplate", this.pf);
            if (node == null) {
                String string = "rootNode = null. Interaction file invalid!";
                assert (false) : string;
                return;
            }
            Node node2 = jqv.f("SFInteraction", node);
            if (node2 != null) {
                String string;
                int n2;
                Node node3 = jqv.f("InteractionResourceFile", node2);
                this.pg = jqv.dJ(node3);
                node3 = jqv.f("InteractionType", node2);
                this.po = jqv.dO(node3);
                node3 = jqv.f("InteractionName", node2);
                this.ph = jqv.dJ(node3);
                node3 = jqv.f("NPCTypeName", node2);
                this.pi = jqv.dJ(node3);
                node3 = jqv.f("InteractionSellAdjustValue", node2);
                this.pj = String.valueOf(jqv.dL(node3));
                node3 = jqv.f("InteractionBuyAdjustValue", node2);
                this.pk = String.valueOf(jqv.dL(node3));
                Node node4 = jqv.f("VendorBehaviorList", node2);
                List list = jqv.h("VendorBehaviorTemplate", node4);
                for (n2 = 0; n2 < list.size(); ++n2) {
                    if (!((Node)list.get(n2)).getNodeName().equals("VendorBehaviorTemplate")) continue;
                    string = jqv.dJ((Node)list.get(n2));
                    this.pp.add(string);
                }
                node4 = jqv.f("InteractionBuySellInventoryList", node2);
                list = jqv.h("InteractionBuySellInventoryFile", node4);
                for (n2 = 0; n2 < list.size(); ++n2) {
                    if (!((Node)list.get(n2)).getNodeName().equals("InteractionBuySellInventoryFile")) continue;
                    string = jqv.dJ((Node)list.get(n2));
                    this.pl.add(string);
                }
                node4 = jqv.f("TrainingList", node2);
                list = jqv.h("TrainingItem", node4);
                for (n2 = 0; n2 < list.size(); ++n2) {
                    if (!((Node)list.get(n2)).getNodeName().equals("TrainingItem")) continue;
                    string = jqv.dJ((Node)list.get(n2));
                    this.pm.add(string);
                }
                node4 = jqv.f("InteractionQuestList", node2);
                list = jqv.h("InteractionQuestFile", node4);
                for (n2 = 0; n2 < list.size(); ++n2) {
                    if (!((Node)list.get(n2)).getNodeName().equals("InteractionQuestFile")) continue;
                    string = jqv.dJ((Node)list.get(n2));
                    this.pn.add(string);
                }
            }
        }
        catch (kfc kfc2) {
            // empty catch block
        }
    }

    public String gy() {
        return this.pg;
    }

    public String getVendorName() {
        return this.ph;
    }

    public SFVector3 gz() {
        return this.Position;
    }

    public String gA() {
        return this.pj;
    }

    public String gB() {
        return this.pk;
    }

    public List gC() {
        return this.pl;
    }

    public List gD() {
        return this.pp;
    }

    public List gE() {
        return this.pm;
    }

    public List gF() {
        return this.pn;
    }

    public String gG() {
        return this.pi;
    }

    public void J(String string) {
        this.pi = string;
    }

    public int gH() {
        return this.po;
    }
}

