// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class bzd {
    dkh Ua = dkh.aqz();
    private boolean dqA = false;

    public List z(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        if (document != null) {
            List list = this.k(document);
            assert (!this.dqA) : "You must correct errors in the ConfigFile [" + jtz2 + "]";
            return list;
        }
        dkh.c(5, "spenefett.worldbuilder.io.xml.SFScatterConfigParser", "parseScatterConfigurationFile() : Invalid Document! [" + jtz2 + "]");
        return null;
    }

    private List k(Document document) {
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f("SFEnvironmentScatterConfig", document);
        assert (node != null);
        String string = "VegetationScatterList";
        Node node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        List list = jqv.h("VegetationScatter", node2);
        assert (!list.isEmpty()) : "ScatterObjectList has no SFScatterObject!";
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            arrayList.addAll(this.N((Node)list.get(i2)));
        }
        return arrayList;
    }

    private List N(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = "";
        String string2 = "VegetationTextureName";
        Node node2 = jqv.f(string2, node);
        assert (node2 != null) : "Node [" + string2 + "] was not found";
        string = jqv.dJ(node2);
        Object object = hip.igT + "texture/" + string;
        Object object2 = new jtz((String)object);
        if (!((File)object2).exists()) {
            dkh.c(5, "*.SFVegetationScatterConfigParser", "parseVegetationInfo() : VegetationMesh [" + string + "] doesnt exist!");
            this.dqA = true;
        } else {
            dkh.c(0, "*.SFVegetationScatterConfigParser", "Texture SFFile [" + string + "]");
        }
        string2 = "VegetationInfoList";
        node2 = jqv.f(string2, node);
        assert (node2 != null) : "Node [" + string2 + "] was not found";
        object = jqv.h("VegetationInfo", node2);
        object2 = null;
        assert (!object.isEmpty()) : "VegetationScatterList has no VegetationInfo!";
        int n2 = object.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            object2 = new cme();
            ((cme)object2).a(this.O((Node)object.get(i2)));
            ((cme)object2).setTextureName(string);
            arrayList.add(object2);
        }
        return arrayList;
    }

    private dtr O(Node node) {
        dtr dtr2 = new dtr();
        String string = "Align";
        Node node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.gj(jqv.dQ(node2));
        string = "DensitySpace";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.fh(jqv.dL(node2));
        string = "MinRotation";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.fj(jqv.dL(node2));
        string = "MaxRotation";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.fi(jqv.dL(node2));
        string = "Ratio";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.fg(jqv.dL(node2));
        string = "MeshName";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        String string2 = jqv.dJ(node2);
        string2 = hip.igT + "xml/" + string2;
        jtz jtz2 = new jtz(string2);
        if (!jtz2.exists()) {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFVegetationScatterConfigParser", "parseVegetationInfo() : VegetationMesh [" + string2 + "] doesnt exist!");
            this.dqA = true;
        } else {
            dkh.c(0, "spenefett.worldbuilder.io.xml.SFVegetationScatterConfigParser", "XML: " + string2);
        }
        dtr2.setMeshName(jqv.dJ(node2));
        string = "PositionOffset";
        node2 = jqv.f(string, node);
        assert (node2 != null) : "Node [" + string + "] was not found";
        dtr2.ay(jqv.dS(node2));
        return dtr2;
    }
}

