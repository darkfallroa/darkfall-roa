// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class ejj {
    private hhc bi = new hhc(0, 1);
    private final String bj = "Could not parse Node = ";

    public List hm() {
        List list = null;
        String string = "xml-files/toolsconfig/required_attachpoints_characters.xml";
        Document document = null;
        Object var4_4 = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        try {
            list = this.b(document, string);
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
        return list;
    }

    private List b(Document document, String string) {
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f("RequiredAttachpoints", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        String string2 = "Attachpoint";
        List list = jqv.h(string2, node);
        if (list == null) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        Node node22 = null;
        for (Node node22 : list) {
            NamedNodeMap namedNodeMap = node22.getAttributes();
            if ((node22 = namedNodeMap.getNamedItem("Name")) == null) {
                assert (false);
                continue;
            }
            String string3 = node22.getNodeValue();
            string3 = string3.toLowerCase();
            node22 = namedNodeMap.getNamedItem("Name");
            if (node22 == null) {
                assert (false);
                continue;
            }
            boolean bl2 = Boolean.parseBoolean(node22.getNodeValue());
            arrayList.add(string3);
        }
        return arrayList;
    }
}

