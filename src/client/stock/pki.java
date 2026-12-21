// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class pki {
    private Document abh = null;
    private String caju = "";
    private String gct = "";
    private String cajv = "";
    private SFVector3 Position;
    private String cajw = "";
    private String cajx = "";
    private List cajy = ner.rzj();
    private List cajz = ner.rzj();
    private List nwo = ner.rzj();
    private int caka = 0;
    private List cakb = ner.rzj();

    private void tzl() {
        this.caju = "";
        this.gct = "";
        this.cajw = "";
        this.cajx = "";
        this.cajy.clear();
        this.cajz.clear();
        this.nwo.clear();
        this.cakb.clear();
    }

    public String bxe(String string) {
        block5: {
            try {
                this.abh = lrq.bfw(string);
                Node node = lrq.aaa("SFInteractionTemplate", (Node)this.abh);
                if (node == null) {
                    assert (false);
                    return "No name";
                }
                Node node2 = lrq.aaa("SFInteraction", node);
                if (node2 != null) {
                    Node node3 = lrq.aaa("InteractionName", node2);
                    return lrq.aay(node3);
                }
            }
            catch (acn acn2) {
                if (cakc) break block5;
                throw new AssertionError((Object)acn2.getMessage());
            }
        }
        return "No name";
    }

    public void abv(lqo lqo2) {
        try {
            this.tzl();
            this.abh = lrq.aan(lqo2);
            Node node = lrq.aaa("SFInteractionTemplate", (Node)this.abh);
            if (node == null) {
                String string = "rootNode = null. Interaction file invalid!";
                assert (false) : string;
                return;
            }
            Node node2 = lrq.aaa("SFInteraction", node);
            if (node2 != null) {
                String string;
                int n;
                Node node3 = lrq.aaa("InteractionResourceFile", node2);
                this.caju = lrq.aay(node3);
                node3 = lrq.aaa("InteractionType", node2);
                this.caka = lrq.abd(node3);
                node3 = lrq.aaa("InteractionName", node2);
                this.gct = lrq.aay(node3);
                node3 = lrq.aaa("NPCTypeName", node2);
                this.cajv = lrq.aay(node3);
                node3 = lrq.aaa("InteractionSellAdjustValue", node2);
                this.cajw = String.valueOf(lrq.aba(node3));
                node3 = lrq.aaa("InteractionBuyAdjustValue", node2);
                this.cajx = String.valueOf(lrq.aba(node3));
                Node node4 = lrq.aaa("VendorBehaviorList", node2);
                List list = lrq.aac("VendorBehaviorTemplate", node4);
                for (n = 0; n < list.size(); ++n) {
                    if (!((Node)list.get(n)).getNodeName().equals("VendorBehaviorTemplate")) continue;
                    string = lrq.aay((Node)list.get(n));
                    this.cakb.add(string);
                }
                node4 = lrq.aaa("InteractionBuySellInventoryList", node2);
                list = lrq.aac("InteractionBuySellInventoryFile", node4);
                for (n = 0; n < list.size(); ++n) {
                    if (!((Node)list.get(n)).getNodeName().equals("InteractionBuySellInventoryFile")) continue;
                    string = lrq.aay((Node)list.get(n));
                    this.cajy.add(string);
                }
                node4 = lrq.aaa("TrainingList", node2);
                list = lrq.aac("TrainingItem", node4);
                for (n = 0; n < list.size(); ++n) {
                    if (!((Node)list.get(n)).getNodeName().equals("TrainingItem")) continue;
                    string = lrq.aay((Node)list.get(n));
                    this.cajz.add(string);
                }
                node4 = lrq.aaa("InteractionQuestList", node2);
                list = lrq.aac("InteractionQuestFile", node4);
                for (n = 0; n < list.size(); ++n) {
                    if (!((Node)list.get(n)).getNodeName().equals("InteractionQuestFile")) continue;
                    string = lrq.aay((Node)list.get(n));
                    this.nwo.add(string);
                }
            }
        }
        catch (acn acn2) {
            // empty catch block
        }
    }

    public String tzm() {
        return this.caju;
    }

    public String fge() {
        return this.gct;
    }

    public SFVector3 hln() {
        return this.Position;
    }

    public String tzn() {
        return this.cajw;
    }

    public String tzo() {
        return this.cajx;
    }

    public List tzp() {
        return this.cajy;
    }

    public List tzq() {
        return this.cakb;
    }

    public List tzr() {
        return this.cajz;
    }

    public List tzs() {
        return this.nwo;
    }

    public String tzt() {
        return this.cajv;
    }

    public void bxf(String string) {
        this.cajv = string;
    }

    public int tzu() {
        return this.caka;
    }
}

