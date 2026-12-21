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
import spenefett.util.SFDarkfallConfig;

public class pxy {
    public static final String cbtx = "TileMeshMap";
    public static final String cbty = "SFTile";
    public static final String cbtz = "SFMesh";
    public static final String cbua = "name";
    public static final String cbub = "OSFiles";
    public static final String cbuc = "OSFile";
    public static final String cbud = "checksum";
    private nmk hlo = new nmk(0, 1);
    private Document cbue = null;
    private Map cbuf = ner.rzk();

    public Map qoe() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/tile_mesh_map.xml");
        try {
            this.cbue = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aai(this.cbue, lqo2.getName());
    }

    private Map aai(Document document, String string) {
        Map map2 = ner.rzk();
        Node node = lrq.aaa(cbtx, (Node)document);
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
        List list = lrq.aac(cbty, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(cbua);
            assert (node3 != null);
            String string2 = node3.getNodeValue();
            Set set2 = this.amu(node2);
            map2.put(string2, set2);
        }
        return map2;
    }

    private Set amu(Node node) {
        Set set2 = ner.rzl();
        List list = lrq.aac(cbtz, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(cbua);
            assert (node3 != null);
            String string = node3.getNodeValue();
            set2.add(string);
        }
        return set2;
    }

    public boolean aaa(String string, lqo lqo2) {
        long l;
        long l2;
        boolean bl = false;
        if (this.cbue == null) {
            lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/tile_mesh_map.xml");
            try {
                this.cbue = lrq.aan(lqo3);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
                return false;
            }
        }
        return (l2 = nnt.aaa(new CRC32(), lqo2)) == (l = this.adq(string, lqo2.getName()));
    }

    private long adq(String string, String string2) {
        Map map2;
        Long l;
        long l2 = -1L;
        if (this.cbue == null) {
            assert (false) : "Document is null!";
            return -1L;
        }
        if (this.cbuf.isEmpty()) {
            this.ugx();
        }
        if ((l = (Long)(map2 = (Map)this.cbuf.get(string)).get(string2)) == null) {
            return -1L;
        }
        return l2;
    }

    private void ugx() {
        if (this.cbue == null) {
            assert (false) : "Document is null!";
            return;
        }
        Node node = lrq.aaa(cbtx, (Node)this.cbue);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile is invalid!");
            assert (false);
            return;
        }
        nmk nmk2 = lrq.aab(this.cbue);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return;
        }
        List list = lrq.aac(cbty, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(cbua);
            assert (node3 != null);
            String string = node3.getNodeValue();
            Map map2 = ner.rzk();
            Node node4 = lrq.aaa(cbtx, node2);
            List list2 = lrq.aac(cbuc, node4);
            for (Node node5 : list2) {
                namedNodeMap = node5.getAttributes();
                node3 = namedNodeMap.getNamedItem(cbua);
                assert (node3 != null);
                String string2 = node3.getNodeValue();
                node3 = namedNodeMap.getNamedItem(cbud);
                assert (node3 != null);
                Long l = Long.parseLong(node3.getNodeValue());
                map2.put(string2, l);
            }
            this.cbuf.put(string, map2);
        }
    }
}

