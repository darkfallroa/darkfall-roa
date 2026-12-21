// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class pxs {
    public static final String cbtm = "Resource2meshMap";
    public static final String cbtn = "SFResource";
    public static final String cbto = "SFMesh";
    public static final String cbtp = "name";
    nmk hlo = new nmk(0, 1);

    public Map qoe() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/resource2mesh_map.xml");
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aai(document, lqo2.getName());
    }

    private Map aai(Document document, String string) {
        Map map2 = ner.rzk();
        Node node = lrq.aaa(cbtm, (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return map2;
        }
        List list = lrq.aac(cbtn, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(cbtp);
            assert (node3 != null);
            String string2 = node3.getNodeValue();
            Set set2 = this.amu(node2);
            map2.put(string2, set2);
        }
        return map2;
    }

    private Set amu(Node node) {
        Set set2 = ner.rzl();
        List list = lrq.aac(cbto, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(cbtp);
            assert (node3 != null);
            String string = node3.getNodeValue();
            set2.add(string);
        }
        return set2;
    }
}

