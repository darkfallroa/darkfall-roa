// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class pya {
    nhv ajf = nhv.sgx();
    private boolean cbui = false;

    public List acu(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        if (document != null) {
            List list = this.aav(document);
            assert (!this.cbui) : "You must correct errors in the ConfigFile [" + String.valueOf(lqo2) + "]";
            return list;
        }
        nhv.aav(5, "spenefett.worldbuilder.io.xml.SFScatterConfigParser", "parseScatterConfigurationFile() : Invalid Document! [" + String.valueOf(lqo2) + "]");
        return null;
    }

    private List aav(Document document) {
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa("SFEnvironmentScatterConfig", (Node)document);
        assert (node != null);
        String string = "VegetationScatterList";
        Node node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        List list = lrq.aac("VegetationScatter", node2);
        assert (!list.isEmpty()) : "ScatterObjectList has no SFScatterObject!";
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            arrayList.addAll(this.amw((Node)list.get(i)));
        }
        return arrayList;
    }

    private List amw(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "";
        String string2 = "VegetationTextureName";
        Node node2 = lrq.aaa(string2, node);
        assert (node2 != null) : "Node [" + string2 + "] was not found";
        string = lrq.aay(node2);
        Object object = SFDarkfallConfig.bprh + "texture/" + string;
        Object object2 = new lqo((String)object);
        if (!((File)object2).exists()) {
            nhv.aav(5, "*.SFVegetationScatterConfigParser", "parseVegetationInfo() : VegetationMesh [" + string + "] doesnt exist!");
            this.cbui = true;
        } else {
            nhv.aav(0, "*.SFVegetationScatterConfigParser", "Texture SFFile [" + string + "]");
        }
        string2 = "VegetationInfoList";
        node2 = lrq.aaa(string2, node);
        assert (node2 != null) : "Node [" + string2 + "] was not found";
        object = lrq.aac("VegetationInfo", node2);
        object2 = null;
        assert (!object.isEmpty()) : "VegetationScatterList has no VegetationInfo!";
        int n = object.size();
        for (int i = 0; i < n; ++i) {
            object2 = new nmi();
            ((nmi)object2).aaa(this.amx((Node)object.get(i)));
            ((nmi)object2).setTextureName(string);
            arrayList.add(object2);
        }
        return arrayList;
    }

    private nmj amx(Node node) {
        nmj nmj2 = new nmj();
        String string = "Align";
        Node node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.bpp(lrq.abf(node2));
        string = "DensitySpace";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.ayi(lrq.aba(node2));
        string = "MinRotation";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.ayk(lrq.aba(node2));
        string = "MaxRotation";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.ayj(lrq.aba(node2));
        string = "Ratio";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.ayh(lrq.aba(node2));
        string = "MeshName";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        Object object = lrq.aay(node2);
        lqo lqo2 = new lqo((String)(object = SFDarkfallConfig.bprh + "xml/" + (String)object));
        if (!lqo2.exists()) {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFVegetationScatterConfigParser", "parseVegetationInfo() : VegetationMesh [" + (String)object + "] doesnt exist!");
            this.cbui = true;
        } else {
            nhv.aav(0, "spenefett.worldbuilder.io.xml.SFVegetationScatterConfigParser", "XML: " + (String)object);
        }
        nmj2.setMeshName(lrq.aay(node2));
        string = "PositionOffset";
        node2 = lrq.aaa(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        nmj2.akg(lrq.abh(node2));
        return nmj2;
    }
}

