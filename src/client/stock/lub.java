// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lub {
    public static final String bhyx = "SFFortressSystemList";
    public static final String bhyy = "FortressSystem";
    public static final String bhyz = "Filename";
    nmk hlo = new nmk(0, 1);

    public List qop() {
        String string = "xml-files/zones/filtered_fortresssystems.xml";
        if (!lqq.bey(string)) {
            return this.qoq();
        }
        return this.bhk(string);
    }

    public List qoq() {
        String string = "xml-files/zones/fortresssystems.xml";
        return this.bhk(string);
    }

    private List bhk(String string) {
        assert (lqq.bey(string));
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aak(document, lqq.bfc(string));
    }

    private List aak(Document document, String string) {
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa(bhyx, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return arrayList;
        }
        List list = lrq.aac(bhyy, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(bhyz);
            if (node3 != null) {
                String string2 = node3.getNodeValue();
                arrayList.add(string2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }
}

