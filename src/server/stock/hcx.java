// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class hcx {
    private hhc bBo = new hhc(0, 3);
    private Node VF;
    private Document pf = null;

    public void a(String string, String string2, List list) {
        cuj cuj2 = new cuj();
        this.pf = cuj2.ajB();
        this.VF = cuj2.a(this.pf, string2, this.bBo);
        this.pf.appendChild(this.VF);
        Element element = this.pf.createElement("ResourceList");
        this.VF.appendChild(element);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            hir hir2 = (hir)list.get(i2);
            Element element2 = this.pf.createElement("ResourceItem");
            element.appendChild(element2);
            String string3 = (String)hir2.getFirst();
            int n2 = (Integer)hir2.bfS();
            float f2 = ((Integer)hir2.bqK()).intValue();
            element2.appendChild(cuj2.a(this.pf, string3, "SFResourceName"));
            element2.appendChild(cuj2.c(this.pf, n2, "Number"));
            element2.appendChild(cuj2.a(this.pf, f2 / 100.0f, "ChanceOfDrop"));
        }
        gbw.b(this.pf, new jtz(string));
    }
}

