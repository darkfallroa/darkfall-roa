// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class lvx {
    private nmk bidg = new nmk(0, 3);
    private Node abmu;
    private Document abh = null;

    public void aaa(String string, String string2, List list) {
        lrs lrs2 = new lrs();
        this.abh = lrs2.qnj();
        this.abmu = lrs2.aaa(this.abh, string2, this.bidg);
        this.abh.appendChild(this.abmu);
        Element element = this.abh.createElement("ResourceList");
        this.abmu.appendChild(element);
        for (int i = 0; i < list.size(); ++i) {
            nlc nlc2 = (nlc)list.get(i);
            Element element2 = this.abh.createElement("ResourceItem");
            element.appendChild(element2);
            String string3 = (String)nlc2.getFirst();
            int n = (Integer)nlc2.shb();
            float f = ((Integer)nlc2.slw()).intValue();
            element2.appendChild(lrs2.aaa(this.abh, string3, "SFResourceName"));
            element2.appendChild(lrs2.aaa(this.abh, n, "Number"));
            element2.appendChild(lrs2.aaa(this.abh, f / 100.0f, "ChanceOfDrop"));
        }
        lrr.aaa(this.abh, new lqo(string));
    }
}

