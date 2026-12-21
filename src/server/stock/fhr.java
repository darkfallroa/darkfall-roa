// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Vector;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class fhr {
    private hhc bBo = new hhc(0, 3);
    private Node VF;
    private NodeList gcM;
    private Node gcN;
    private Document pf = null;

    public Vector aOT() {
        String string = "xml-files/server/resource//races.xml";
        Vector<String> vector = new Vector<String>();
        try {
            this.pf = jqv.pK(string);
            this.VF = jqv.f("SFRaces", this.pf);
            if (this.VF != null) {
                List list = jqv.h("SFResourceName", this.VF);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    Node node = (Node)list.get(i2);
                    String string2 = jqv.dJ(node);
                    vector.add(string2);
                }
            }
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().toString(), "SFFile Parse Exception");
        }
        return vector;
    }
}

