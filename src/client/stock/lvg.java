// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lvg {
    public static final String bify = "SFPlayerVillageList";
    public static final String bifz = "PlayerVillage";
    public static final String biga = "Filename";
    nmk hlo = new nmk(0, 1);

    public List qop() {
        String string = "xml-files/zones/filtered_playervillages.xml";
        if (!lqq.bey(string)) {
            return this.qoq();
        }
        return this.bhk(string);
    }

    public List qoq() {
        String string = "xml-files/zones/playervillages.xml";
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
        Node node = lrq.aaa(bify, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return arrayList;
        }
        List list = lrq.aac(bifz, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(biga);
            if (node3 != null) {
                String string2 = node3.getNodeValue();
                arrayList.add(string2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }

    public Map qpm() {
        String string = "xml-files/zones/playervillages.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        Map map2 = ner.rzk();
        Node node = lrq.aaa(bify, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return map2;
        }
        List list = lrq.aac(bifz, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(biga);
            if (node3 != null) {
                String string2 = node3.getNodeValue();
                ArrayList arrayList = ner.rzj();
                List list2 = lrq.aac("LiveTime", node2);
                for (Node node4 : list2) {
                    NamedNodeMap namedNodeMap2 = node4.getAttributes();
                    Node node5 = namedNodeMap2.getNamedItem("Value");
                    if (node5 != null) {
                        double d = Double.parseDouble(node5.getNodeValue());
                        arrayList.add(d);
                    }
                    map2.put(string2, arrayList);
                }
                continue;
            }
            assert (false);
        }
        return map2;
    }
}

