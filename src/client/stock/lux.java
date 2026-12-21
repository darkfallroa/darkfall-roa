// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class lux {
    private Node abmu;
    private Document abh = null;

    public List bip(String string) {
        ArrayList arrayList = ner.rzj();
        lqo lqo2 = new lqo(string);
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa("SFInteractionInventory", (Node)this.abh);
            if (this.abmu != null) {
                List list = lrq.aac("SFItemRepresentation", this.abmu);
                for (int i = 0; i < list.size(); ++i) {
                    Node node = lrq.aaa("SFResourceName", (Node)list.get(i));
                    String string2 = lrq.aay(node);
                    arrayList.add(string2);
                }
            }
        }
        catch (acn acn2) {
            // empty catch block
        }
        return arrayList;
    }

    public boolean abh(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa("SFResource", (Node)this.abh);
            if (this.abmu != null) {
                return true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return false;
    }
}

