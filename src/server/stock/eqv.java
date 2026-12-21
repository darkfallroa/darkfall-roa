// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class eqv {
    public static final String rm = "TileMeshMap";
    public static final String fxw = "SFTile";
    public static final String fxx = "SFMesh";
    public static final String fxy = "name";
    public static final String fxz = "OSFiles";
    public static final String fxA = "OSFile";
    public static final String fxB = "checksum";
    private hhc bi = new hhc(0, 1);
    private Document fxC = null;
    private Map fxD = kvs.cgz();

    public Map asN() {
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/tile_mesh_map.xml");
        try {
            this.fxC = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.a(this.fxC, jtz2.getName());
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
        List list = jqv.h(fxw, node);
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

    public boolean a(String string, jtz jtz2) {
        long l2;
        long l3;
        boolean bl2 = false;
        if (this.fxC == null) {
            jtz jtz3 = new jtz(hip.igT + "xml-files/worldbuilder/tile_mesh_map.xml");
            try {
                this.fxC = jqv.al(jtz3);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
                return false;
            }
        }
        return (l3 = dcw.a(new CRC32(), jtz2)) == (l2 = this.u(string, jtz2.getName()));
    }

    private long u(String string, String string2) {
        Map map2;
        Long l2;
        long l3 = -1L;
        if (this.fxC == null) {
            assert (false) : "Document is null!";
            return -1L;
        }
        if (this.fxD.isEmpty()) {
            this.aHk();
        }
        if ((l2 = (Long)(map2 = (Map)this.fxD.get(string)).get(string2)) == null) {
            return -1L;
        }
        return l3;
    }

    private void aHk() {
        if (this.fxC == null) {
            assert (false) : "Document is null!";
            return;
        }
        Node node = jqv.f(rm, this.fxC);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile is invalid!");
            assert (false);
            return;
        }
        hhc hhc2 = jqv.t(this.fxC);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return;
        }
        List list = jqv.h(fxw, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(fxy);
            assert (node3 != null);
            String string = node3.getNodeValue();
            Map map2 = kvs.cgz();
            Node node4 = jqv.f(rm, node2);
            List list2 = jqv.h(fxA, node4);
            for (Node node5 : list2) {
                namedNodeMap = node5.getAttributes();
                node3 = namedNodeMap.getNamedItem(fxy);
                assert (node3 != null);
                String string2 = node3.getNodeValue();
                node3 = namedNodeMap.getNamedItem(fxB);
                assert (node3 != null);
                Long l2 = Long.parseLong(node3.getNodeValue());
                map2.put(string2, l2);
            }
            this.fxD.put(string, map2);
        }
    }
}

