// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class luv {
    private lrq bekz = null;
    private String[] bidj = new String[]{"rock", "pebble", "stone", "lava"};

    public void qpf() {
        String string = "worldbuilder/vegetation/region_material.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        Node node = lrq.aaa("SFRegionMaterials", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            return;
        }
        String string2 = "SFRegion";
        List list = lrq.aac(string2, node);
        if (list == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            return;
        }
        Node node22 = null;
        for (Node node22 : list) {
            nsy nsy2 = this.aaa(document, node22);
            if (nsy2 != null) {
                nsz.aaa(nsy2);
                continue;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "traverseDocument() : RegionMaterial is null!!");
        }
        this.qpg();
    }

    private nsy aaa(Document document, Node node) {
        nsy nsy2 = new nsy();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("ActiveMaterial");
        nsy2.buh(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("DetailTexture");
        nsy2.bui(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("Id");
        nsy2.dyp(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("OriginalTexture");
        nsy2.buj(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("PrettyName");
        nsy2.buk(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("Priority");
        nsy2.eay(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("SandwichMaterialId");
        nsy2.eaz(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("TextureMaterialId");
        nsy2.eba(Integer.parseInt(node2.getNodeValue()));
        return nsy2;
    }

    public void qpg() {
        Set set2 = ner.rzn();
        Map map2 = nsz.bvpi;
        for (nsy nsy2 : map2.values()) {
            String string = nsy2.swo();
            for (int i = 0; i < this.bidj.length; ++i) {
                if (!string.contains(this.bidj[i])) continue;
                set2.add(nsy2.smp());
            }
        }
        nsz.abf(set2);
        nhv.aav(0, this.getClass().getSimpleName(), "createExclusionList() : -- start---");
        nhv.aav(0, this.getClass().getSimpleName(), "createExclusionList() : -- end--");
    }

    public Set bio(String string) {
        TreeSet treeSet = ner.rzu();
        String string2 = "worldbuilder/vegetation/" + string;
        Document document = null;
        try {
            document = lrq.bfw(string2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa("SFTileMaterials", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string2 + "] is invalid!");
            assert (false);
            return null;
        }
        Node node2 = lrq.aaa("SFFaceMaterials", node);
        if (node2 == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string2 + "] is invalid!");
            assert (false);
            return null;
        }
        String string3 = "SFMaterialRange";
        List list = lrq.aac(string3, node2);
        if (list == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "traverseDocument() : Error getting node [" + string3 + "]");
            assert (false);
            return null;
        }
        Node node32 = null;
        for (Node node32 : list) {
            nsx nsx2 = this.agj(node32);
            if (nsx2 != null) {
                treeSet.add(nsx2);
                continue;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "traverseDocument() : MaterialRange is null!!");
        }
        return treeSet;
    }

    private nsx agj(Node node) {
        nsx nsx2 = new nsx();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("FaceCount");
        nsx2.eav(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("FaceStart");
        nsx2.eaw(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("MaterialId");
        nsx2.eax(Integer.parseInt(node2.getNodeValue()));
        return nsx2;
    }
}

