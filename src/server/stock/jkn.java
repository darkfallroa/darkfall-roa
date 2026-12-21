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

public class jkn {
    public static final String rm = "Resource2meshMap";
    public static final String jHO = "SFResource";
    public static final String fxx = "SFMesh";
    public static final String fxy = "name";
    hhc bi = new hhc(0, 1);

    public Map asN() {
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/resource2mesh_map.xml");
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.a(document, jtz2.getName());
    }

    private Map a(Document document, String string) {
        Map map2 = kvs.cgz();
        Node node = jqv.f(rm, document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return map2;
        }
        List list = jqv.h(jHO, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(fxy);
            assert (node3 != null);
            String string2 = node3.getNodeValue();
            Set set = this.bo(node2);
            map2.put(string2, set);
        }
        return map2;
    }

    private Set bo(Node node) {
        Set set = kvs.cgA();
        List list = jqv.h(fxx, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(fxy);
            assert (node3 != null);
            String string = node3.getNodeValue();
            set.add(string);
        }
        return set;
    }
}

