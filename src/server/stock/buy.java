// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class buy
extends jqv {
    public void a(String string, String string2, Map map2) {
        Document document = buy.pK(string);
        if (document == null) {
            throw new Exception("SFXMLFileParser.parseDocument() failed (don't know anything else)");
        }
        hhc hhc2 = buy.t(document);
        assert (hhc2 != null);
        assert (hhc2.getMajor() != 0 || hhc2.getMinor() > 1);
        NodeList nodeList = document.getElementsByTagName("SFMapping");
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = buy.f("SFNeutral", nodeList.item(i2));
            assert (node != null);
            String string3 = buy.dJ(node);
            assert (string3 != null);
            Node node2 = buy.f(string2, nodeList.item(i2));
            if (node2 == null) continue;
            String string4 = buy.dJ(node2);
            assert (string4 != null);
            map2.put(string3, string4);
        }
    }
}

