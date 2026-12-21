// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class lwe {
    private nmk bidg = new nmk(0, 3);
    private Node abmu;
    private Document abh = null;

    public void bjk(String string) {
        if (string != null && !string.equals("")) {
            lrs lrs2 = new lrs();
            this.abh = lrs2.qnj();
            Element element = lrs2.aaa(this.abh, "SFInteractionInventory", this.bidg);
            this.abh.appendChild(element);
            lrr.aaa(this.abh, new lqo(string));
        }
    }

    public void aad(String string, List list) {
        if (this.abl(new lqo(string))) {
            lrs lrs2 = new lrs();
            this.abh = lrs2.qnj();
            Element element = lrs2.aaa(this.abh, "SFInteractionInventory", this.bidg);
            this.abh.appendChild(element);
            for (int i = 0; i < list.size(); ++i) {
                String string2 = (String)list.get(i);
                Element element2 = this.abh.createElement("SFItemRepresentation");
                Element element3 = lrs2.aaa(this.abh, string2, "SFResourceName");
                element2.appendChild(element3);
                element.appendChild(element2);
            }
            lrr.aaa(this.abh, new lqo(string));
        }
    }

    private boolean abl(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa("SFInteractionInventory", (Node)this.abh);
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

