// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lxz {
    private nmk hlo = new nmk(0, 1);
    private final String bilu = "Could not parse Node = ";

    public List qoq() {
        List list = null;
        String string = "xml-files/toolsconfig/required_attachpoints_characters.xml";
        Document document = null;
        Object var4_4 = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        try {
            list = this.aak(document, string);
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
        return list;
    }

    private List aak(Document document, String string) {
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa("RequiredAttachpoints", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        String string2 = "Attachpoint";
        List list = lrq.aac(string2, node);
        if (list == null) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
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
            boolean bl = Boolean.parseBoolean(node22.getNodeValue());
            arrayList.add(string3);
        }
        return arrayList;
    }
}

