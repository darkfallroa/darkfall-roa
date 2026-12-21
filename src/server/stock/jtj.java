// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class jtj {
    public static final hhc eln = new hhc(0, 3, 0);
    private dux ResourceTree = hsj.bvJ();
    private List jQm = kvs.cgy();

    public void pR(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollFile");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwe();
            Node node = null;
            Node node2 = null;
            Map map3 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    node = nodeList.item(i2);
                    node2 = jqv.f("SFResourceName", node);
                    int n3 = keo.es(node2);
                    if (n3 <= 0) {
                        throw new fwd("Node 'SFResourceName' has invalid value.");
                    }
                    node2 = jqv.f("SFFileName", node);
                    String string2 = jqv.dJ(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Node 'SFFileName' has invalid value.");
                    }
                    map3 = hsj.AL(n3);
                    if (map3 == null) {
                        throw new fwd("PaperdollItemMap is null for resource '" + this.ResourceTree.getName(n3) + "'");
                    }
                    String string3 = "xml-files/common/paperdoll/" + string2;
                    if (this.ResourceTree.b(n3, lft.kYX, false)) {
                        this.g(string3, map3);
                    } else {
                        this.f(string3, map3);
                    }
                    Integer n4 = new Integer(n3);
                    map2.put(n4, string2);
                    map2.put(string2, n4);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of paperdollfile " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void f(String string, Map map2) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        if (map2 == null) {
            throw new cml("PaperdollItemMap is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollItem");
            if (nodeList.getLength() == 0) {
                return;
            }
            kzt kzt2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    kzt2 = this.eh(nodeList.item(i2));
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of paperdollitem " + i2 + " failed.", iyg2);
                }
                irl irl2 = kzt2.cjj();
                if (map2.containsKey(irl2)) {
                    throw new arb("A paperdollitem for resource '" + irl2.getResourceName() + "' already exists in the PaperdollItemMap.");
                }
                map2.put(irl2, kzt2);
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void g(String string, Map map2) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        if (map2 == null) {
            throw new cml("PaperdollItemMap is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollItemNPC");
            if (nodeList.getLength() == 0) {
                return;
            }
            foz foz2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    foz2 = this.ei(nodeList.item(i2));
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of paperdollitemnpc " + i2 + " failed.", iyg2);
                }
                rv rv2 = (rv)foz2.cjj();
                if (map2.containsKey(rv2)) {
                    throw new arb("A paperdollitemnpc is already mapped to key: " + rv2);
                }
                map2.put(rv2, foz2);
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private kzt eh(Node node) {
        assert (node != null);
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFMeshItem", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFMeshItem' nodes found.");
        }
        jie[] jieArray = new jie[list.size()];
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                Node node2 = (Node)list.get(i2);
                jieArray[i2] = this.ej(node2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of meshitem " + i2 + " for resource '" + this.ResourceTree.getName(n2) + "' failed.", iyg2);
            }
        }
        kzt kzt2 = new kzt();
        kzt2.S(n2);
        kzt2.a(jieArray);
        return kzt2;
    }

    private foz ei(Node node) {
        assert (node != null);
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "NPCName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'NPCName' has invalid value.");
        }
        int n3 = gsr.kN(string2);
        if (n3 <= 0) {
            throw new fwd("NPCName '" + string2 + "' is invalid.");
        }
        List list = jqv.h("SFMeshItem", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFMeshItem' nodes found.");
        }
        jie[] jieArray = new jie[list.size()];
        int n4 = list.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            try {
                Node node2 = (Node)list.get(i2);
                jieArray[i2] = this.ej(node2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of meshitem " + i2 + " for resource '" + this.ResourceTree.getName(n2) + "' failed.", iyg2);
            }
        }
        foz foz2 = new foz();
        foz2.S(n2);
        foz2.tY(n3);
        foz2.a(jieArray);
        return foz2;
    }

    private jie ej(Node node) {
        String string = jqv.e(node, "MeshItemName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'MeshItemName' has invalid value.");
        }
        SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes = SFMeshItem$MeshItemTypes.getMeshItemType(string);
        if (sFMeshItem$MeshItemTypes == null) {
            throw new fwd("MeshItemName '" + string + "' is invalid.");
        }
        switch (sFMeshItem$MeshItemTypes) {
            case ATTACHED_MESHITEM: {
                return this.ek(node);
            }
            case DUMMY_MESHITEM: {
                return this.el(node);
            }
            case SUBSET_MESHITEM: {
                return this.em(node);
            }
        }
        throw new fwd("MeshItemName '" + string + "' is invalid.");
    }

    private gxi ek(Node node) {
        gxi gxi2 = new gxi();
        this.a(node, gxi2);
        String string = jqv.e(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = SFPaperdollConstants$AttachedMeshPriorityLevels.getAttachedMeshPriorityLevel(string);
        if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
            throw new fwd("AttachedMeshPriorityLevel '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "AttachPointName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'AttachPointName' has invalid value.");
        }
        String string3 = jqv.e(node, "FileName");
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Attribute 'FileName' has invalid value.");
        }
        gxi2.a(sFPaperdollConstants$AttachedMeshPriorityLevels);
        gxi2.setAttachPointName(string2);
        gxi2.setFileName(string3);
        return gxi2;
    }

    private hdh el(Node node) {
        hdh hdh2 = new hdh();
        this.a(node, hdh2);
        String string = jqv.e(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels = SFPaperdollConstants$DummyMeshPriorityLevels.getDummyMeshPriorityLevel(string);
        if (sFPaperdollConstants$DummyMeshPriorityLevels == null) {
            throw new fwd("DummyMeshPriorityLevel '" + string + "' is invalid.");
        }
        hdh2.a(sFPaperdollConstants$DummyMeshPriorityLevels);
        return hdh2;
    }

    private cca em(Node node) {
        cca cca2 = new cca();
        this.a(node, cca2);
        String string = jqv.e(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels = SFPaperdollConstants$SubsetMeshPriorityLevels.getSubsetMeshPriorityLevel(string);
        if (sFPaperdollConstants$SubsetMeshPriorityLevels == null) {
            throw new fwd("SubsetMeshPriorityLevel '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "FileName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'FileName' has invalid value.");
        }
        cca2.a(sFPaperdollConstants$SubsetMeshPriorityLevels);
        cca2.setFileName(string2);
        return cca2;
    }

    private void a(Node node, jie jie2) {
        String string = jqv.e(node, "SubsetName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'SubsetName' has invalid value.");
        }
        int n2 = ctf.fK(string);
        if (n2 < 0) {
            throw new fwd("SubsetName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFMaterialShaderPair", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFMaterialShaderPair' nodes found.");
        }
        sd[] sdArray = new sd[list.size()];
        int n3 = sdArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                sdArray[i2] = this.en((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of materialshaderpair " + i2 + " for subset '" + string + "' failed.", iyg2);
            }
        }
        jie2.dK(n2);
        jie2.a(sdArray);
    }

    private sd en(Node node) {
        assert (node != null);
        int n2 = jqv.f(node, "MaterialID");
        if (n2 < 0 || n2 >= 8) {
            throw new fwd("Attribute 'MaterialID' has invalid value.");
        }
        String string = jqv.e(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels = SFPaperdollConstants$MaterialPriorityLevels.getMaterialPriorityLevel(string);
        if (sFPaperdollConstants$MaterialPriorityLevels == null) {
            throw new fwd("MaterialPriorityLevel '" + string + "' is invalid.");
        }
        Node node2 = jqv.i("SFMaterialItem", node);
        cc cc2 = this.eo(node2);
        cc2.p(n2);
        node2 = jqv.i("SFShaderItem", node);
        ksa ksa2 = this.ep(node2);
        ksa2.p(n2);
        sd sd2 = new sd();
        sd2.a(sFPaperdollConstants$MaterialPriorityLevels);
        sd2.b(cc2);
        sd2.a(ksa2);
        return sd2;
    }

    private cc eo(Node node) {
        Object object;
        assert (node != null);
        this.jQm.clear();
        for (int i2 = 0; i2 < 1; ++i2) {
            object = null;
            object = i2 == 0 ? "TextureName" : "TextureName" + (i2 + 1);
            try {
                String string = jqv.e(node, (String)object);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Attribute '" + (String)object + "' has invalid value.");
                }
                this.jQm.add(string);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of texturename " + i2 + " failed.", iyg2);
            }
        }
        String[] stringArray = new String[this.jQm.size()];
        this.jQm.toArray(stringArray);
        object = new cc();
        ((cc)object).a(stringArray);
        return object;
    }

    private ksa ep(Node node) {
        assert (node != null);
        String string = jqv.e(node, "ShaderName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ShaderName' has invalid value.");
        }
        ksa ksa2 = new ksa();
        ksa2.dt(false);
        ksa2.setShaderName(string);
        return ksa2;
    }
}

