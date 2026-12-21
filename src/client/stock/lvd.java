// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lvd {
    public static final String bied = "SFTradeRouteSystemList";
    public static final String biee = "TradeRouteSystem";
    public static final String bief = "Filename";
    nmk hlo = new nmk(0, 1);

    public List qop() {
        String string = "xml-files/zones/filtered_traderoutesystems.xml";
        if (!lqq.bey(string)) {
            return this.qoq();
        }
        return this.bhk(string);
    }

    public List qoq() {
        String string = "xml-files/zones/traderoutesystems.xml";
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
        Node node = lrq.aaa(bied, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return arrayList;
        }
        List list = lrq.aac(biee, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(bief);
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

