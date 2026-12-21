// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Vector;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class luj {
    private Node abmu;
    private Document abh = null;

    public Vector acg(String string, String string2) {
        lqo lqo2 = new lqo(string);
        Vector<nlc> vector = new Vector<nlc>();
        try {
            Node node;
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa(string2, (Node)this.abh);
            if (this.abmu != null && (node = lrq.aaa("ResourceList", this.abmu)) != null) {
                List list = lrq.aac("ResourceItem", node);
                for (int i = 0; i < list.size(); ++i) {
                    Node node2 = (Node)list.get(i);
                    Node node3 = lrq.aaa("SFResourceName", node2);
                    String string3 = lrq.aay(node3);
                    Node node4 = lrq.aaa("Number", node2);
                    int n = lrq.abd(node4);
                    Node node5 = lrq.aaa("ChanceOfDrop", node2);
                    int n2 = new Float(lrq.aba(node5) * 100.0f).intValue();
                    nlc nlc2 = new nlc(string3, new Integer(n), new Integer(n2));
                    vector.add(nlc2);
                }
            }
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        return vector;
    }

    public boolean aad(lqo lqo2, String string) {
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa(string, (Node)this.abh);
            if (this.abmu != null) {
                return true;
            }
        }
        catch (Exception exception) {
            nhv.brk(exception.getMessage());
        }
        return false;
    }
}

