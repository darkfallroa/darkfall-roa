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

public class on {
    private jqv JX = null;
    private String[] JY = new String[]{"rock", "pebble", "stone", "lava"};

    public void lu() {
        String string = "worldbuilder/vegetation/region_material.xml";
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        Node node = jqv.f("SFRegionMaterials", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            return;
        }
        String string2 = "SFRegion";
        List list = jqv.h(string2, node);
        if (list == null) {
            dkh.c(5, this.getClass().getSimpleName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            return;
        }
        Node node22 = null;
        for (Node node22 : list) {
            apd apd2 = this.a(document, node22);
            if (apd2 != null) {
                jiq.a(apd2);
                continue;
            }
            dkh.c(5, this.getClass().getSimpleName(), "traverseDocument() : RegionMaterial is null!!");
        }
        this.lv();
    }

    private apd a(Document document, Node node) {
        apd apd2 = new apd();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("ActiveMaterial");
        apd2.cs(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("DetailTexture");
        apd2.ct(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("Id");
        apd2.setId(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("OriginalTexture");
        apd2.cu(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("PrettyName");
        apd2.cv(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("Priority");
        apd2.setPriority(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("SandwichMaterialId");
        apd2.eG(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("TextureMaterialId");
        apd2.eH(Integer.parseInt(node2.getNodeValue()));
        return apd2;
    }

    public void lv() {
        Set set = kvs.cgC();
        Map map2 = jiq.jBq;
        for (apd apd2 : map2.values()) {
            String string = apd2.Bb();
            for (int i2 = 0; i2 < this.JY.length; ++i2) {
                if (!string.contains(this.JY[i2])) continue;
                set.add(apd2.getId());
            }
        }
        jiq.u(set);
        dkh.c(0, this.getClass().getSimpleName(), "createExclusionList() : -- start---");
        dkh.c(0, this.getClass().getSimpleName(), "createExclusionList() : -- end--");
    }

    public Set au(String string) {
        TreeSet treeSet = kvs.cgK();
        String string2 = "worldbuilder/vegetation/" + string;
        Document document = null;
        try {
            document = jqv.pK(string2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        Node node = jqv.f("SFTileMaterials", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string2 + "] is invalid!");
            assert (false);
            return null;
        }
        Node node2 = jqv.f("SFFaceMaterials", node);
        if (node2 == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string2 + "] is invalid!");
            assert (false);
            return null;
        }
        String string3 = "SFMaterialRange";
        List list = jqv.h(string3, node2);
        if (list == null) {
            dkh.c(5, this.getClass().getSimpleName(), "traverseDocument() : Error getting node [" + string3 + "]");
            assert (false);
            return null;
        }
        Node node32 = null;
        for (Node node32 : list) {
            fft fft2 = this.l(node32);
            if (fft2 != null) {
                treeSet.add(fft2);
                continue;
            }
            dkh.c(5, this.getClass().getSimpleName(), "traverseDocument() : MaterialRange is null!!");
        }
        return treeSet;
    }

    private fft l(Node node) {
        fft fft2 = new fft();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("FaceCount");
        fft2.sW(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("FaceStart");
        fft2.sX(Integer.parseInt(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("MaterialId");
        fft2.sY(Integer.parseInt(node2.getNodeValue()));
        return fft2;
    }
}

