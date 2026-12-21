// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lrm
extends lrq {
    public void aaa(String string, String string2, Map map2) {
        Document document = lrm.bfw(string);
        if (document == null) {
            throw new Exception("SFXMLFileParser.parseDocument() failed (don't know anything else)");
        }
        nmk nmk2 = lrm.aab(document);
        assert (nmk2 != null);
        assert (nmk2.smh() != 0 || nmk2.smi() > 1);
        NodeList nodeList = document.getElementsByTagName("SFMapping");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = lrm.aaa("SFNeutral", nodeList.item(i));
            assert (node != null);
            String string3 = lrm.aay(node);
            assert (string3 != null);
            Node node2 = lrm.aaa(string2, nodeList.item(i));
            if (node2 == null) continue;
            String string4 = lrm.aay(node2);
            assert (string4 != null);
            map2.put(string3, string4);
        }
    }
}

