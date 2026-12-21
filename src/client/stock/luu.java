// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Vector;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class luu {
    private nmk bidg = new nmk(0, 3);
    private Node abmu;
    private NodeList bidh;
    private Node bidi;
    private Document abh = null;

    public Vector qpe() {
        String string = "xml-files/server/resource//races.xml";
        Vector<String> vector = new Vector<String>();
        try {
            this.abh = lrq.bfw(string);
            this.abmu = lrq.aaa("SFRaces", (Node)this.abh);
            if (this.abmu != null) {
                List list = lrq.aac("SFResourceName", this.abmu);
                for (int i = 0; i < list.size(); ++i) {
                    Node node = (Node)list.get(i);
                    String string2 = lrq.aay(node);
                    vector.add(string2);
                }
            }
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().toString(), "SFFile Parse Exception");
        }
        return vector;
    }
}

