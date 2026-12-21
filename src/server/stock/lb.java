// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lb {
    public static final String rm = "ReservedWords";
    public static final String rn = "Word";
    public static final String VALUE = "Value";
    hhc bi = new hhc(0, 1);

    public List hm() {
        String string = "xml-files/client/cc_config/reserved_words.xml";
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
        List list = jqv.h(rn, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(VALUE);
            if (node3 != null) {
                String string2 = node3.getNodeValue().toLowerCase();
                arrayList.add(string2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }
}

