// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class te {
    public static final String rm = "SFTradeRouteSystemList";
    public static final String QO = "TradeRouteSystem";
    public static final String FILENAME = "Filename";
    hhc bi = new hhc(0, 1);

    public List nj() {
        String string = "xml-files/zones/filtered_traderoutesystems.xml";
        if (!kqo.qG(string)) {
            return this.hm();
        }
        return this.L(string);
    }

    public List hm() {
        String string = "xml-files/zones/traderoutesystems.xml";
        return this.L(string);
    }

    private List L(String string) {
        assert (kqo.qG(string));
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.b(document, kqo.qK(string));
    }

    private List b(Document document, String string) {
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            return arrayList;
        }
        List list = jqv.h(QO, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(FILENAME);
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

