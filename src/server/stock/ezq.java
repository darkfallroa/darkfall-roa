// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Vector;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ezq {
    private Node VF;
    private Document pf = null;

    public Vector x(String string, String string2) {
        jtz jtz2 = new jtz(string);
        Vector<hir> vector = new Vector<hir>();
        try {
            Node node;
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f(string2, this.pf);
            if (this.VF != null && (node = jqv.f("ResourceList", this.VF)) != null) {
                List list = jqv.h("ResourceItem", node);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    Node node2 = (Node)list.get(i2);
                    Node node3 = jqv.f("SFResourceName", node2);
                    String string3 = jqv.dJ(node3);
                    Node node4 = jqv.f("Number", node2);
                    int n2 = jqv.dO(node4);
                    Node node5 = jqv.f("ChanceOfDrop", node2);
                    int n3 = new Float(jqv.dL(node5) * 100.0f).intValue();
                    hir hir2 = new hir(string3, new Integer(n2), new Integer(n3));
                    vector.add(hir2);
                }
            }
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        return vector;
    }

    public boolean d(jtz jtz2, String string) {
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f(string, this.pf);
            if (this.VF != null) {
                return true;
            }
        }
        catch (Exception exception) {
            dkh.print(exception.getMessage());
        }
        return false;
    }
}

