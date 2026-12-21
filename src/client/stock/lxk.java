// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxk {
    public static final nmk bikj = new nmk(0, 3, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private List bikk = ner.rzj();

    public void bju(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bikj);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollFile");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scs();
            Node node = null;
            Node node2 = null;
            Map map3 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    node = nodeList.item(i);
                    node2 = lrq.aaa("SFResourceName", node);
                    int n2 = lxn.aix(node2);
                    if (n2 <= 0) {
                        throw new aci("Node 'SFResourceName' has invalid value.");
                    }
                    node2 = lrq.aaa("SFFileName", node);
                    String string2 = lrq.aay(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'SFFileName' has invalid value.");
                    }
                    map3 = SFGamelogicInfo.dxa(n2);
                    if (map3 == null) {
                        throw new aci("PaperdollItemMap is null for resource '" + this.ResourceTree.dww(n2) + "'");
                    }
                    String string3 = "xml-files/common/paperdoll/" + string2;
                    if (this.ResourceTree.aak(n2, SFResourceConstants.ufd, false)) {
                        this.aac(string3, map3);
                    } else {
                        this.aab(string3, map3);
                    }
                    Integer n3 = new Integer(n2);
                    map2.put(n3, string2);
                    map2.put(string2, n3);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of paperdollfile " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void aab(String string, Map map2) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        if (map2 == null) {
            throw new ach("PaperdollItemMap is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bikj);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollItem");
            if (nodeList.getLength() == 0) {
                return;
            }
            cpo cpo2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    cpo2 = this.ail(nodeList.item(i));
                }
                catch (acf acf2) {
                    throw new acf("Parsing of paperdollitem " + i + " failed.", acf2);
                }
                cpp cpp2 = cpo2.gsk();
                if (map2.containsKey(cpp2)) {
                    throw new aco("A paperdollitem for resource '" + cpp2.getResourceName() + "' already exists in the PaperdollItemMap.");
                }
                map2.put(cpp2, cpo2);
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void aac(String string, Map map2) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        if (map2 == null) {
            throw new ach("PaperdollItemMap is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bikj);
            NodeList nodeList = document.getElementsByTagName("SFPaperdollItemNPC");
            if (nodeList.getLength() == 0) {
                return;
            }
            cpq cpq2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    cpq2 = this.aim(nodeList.item(i));
                }
                catch (acf acf2) {
                    throw new acf("Parsing of paperdollitemnpc " + i + " failed.", acf2);
                }
                cpr cpr2 = (cpr)cpq2.gsk();
                if (map2.containsKey(cpr2)) {
                    throw new aco("A paperdollitemnpc is already mapped to key: " + String.valueOf(cpr2));
                }
                map2.put(cpr2, cpq2);
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cpo ail(Node node) {
        assert (node != null);
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFMeshItem", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFMeshItem' nodes found.");
        }
        SFMeshItem[] sFMeshItemArray = new SFMeshItem[list.size()];
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            try {
                Node node2 = (Node)list.get(i);
                sFMeshItemArray[i] = this.ain(node2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of meshitem " + i + " for resource '" + this.ResourceTree.dww(n) + "' failed.", acf2);
            }
        }
        cpo cpo2 = new cpo();
        cpo2.aai(n);
        cpo2.aaa(sFMeshItemArray);
        return cpo2;
    }

    private cpq aim(Node node) {
        assert (node != null);
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "NPCName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'NPCName' has invalid value.");
        }
        int n2 = SFInventoryConstants.alu(string2);
        if (n2 <= 0) {
            throw new aci("NPCName '" + string2 + "' is invalid.");
        }
        List list = lrq.aac("SFMeshItem", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFMeshItem' nodes found.");
        }
        SFMeshItem[] sFMeshItemArray = new SFMeshItem[list.size()];
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            try {
                Node node2 = (Node)list.get(i);
                sFMeshItemArray[i] = this.ain(node2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of meshitem " + i + " for resource '" + this.ResourceTree.dww(n) + "' failed.", acf2);
            }
        }
        cpq cpq2 = new cpq();
        cpq2.aai(n);
        cpq2.anf(n2);
        cpq2.aaa(sFMeshItemArray);
        return cpq2;
    }

    private SFMeshItem ain(Node node) {
        String string = lrq.aaa(node, "MeshItemName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'MeshItemName' has invalid value.");
        }
        SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes = SFMeshItem$MeshItemTypes.getMeshItemType(string);
        if (sFMeshItem$MeshItemTypes == null) {
            throw new aci("MeshItemName '" + string + "' is invalid.");
        }
        switch (sFMeshItem$MeshItemTypes) {
            case ATTACHED_MESHITEM: {
                return this.aio(node);
            }
            case DUMMY_MESHITEM: {
                return this.aip(node);
            }
            case SUBSET_MESHITEM: {
                return this.aiq(node);
            }
        }
        throw new aci("MeshItemName '" + string + "' is invalid.");
    }

    private cox aio(Node node) {
        cox cox2 = new cox();
        this.aaa(node, cox2);
        String string = lrq.aaa(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = SFPaperdollConstants$AttachedMeshPriorityLevels.getAttachedMeshPriorityLevel(string);
        if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
            throw new aci("AttachedMeshPriorityLevel '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "AttachPointName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'AttachPointName' has invalid value.");
        }
        String string3 = lrq.aaa(node, "FileName");
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Attribute 'FileName' has invalid value.");
        }
        cox2.aaa(sFPaperdollConstants$AttachedMeshPriorityLevels);
        cox2.setAttachPointName(string2);
        cox2.anw(string3);
        cox2.bwu(rkx.amz(node));
        return cox2;
    }

    private cpd aip(Node node) {
        cpd cpd2 = new cpd();
        this.aaa(node, cpd2);
        String string = lrq.aaa(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels = SFPaperdollConstants$DummyMeshPriorityLevels.getDummyMeshPriorityLevel(string);
        if (sFPaperdollConstants$DummyMeshPriorityLevels == null) {
            throw new aci("DummyMeshPriorityLevel '" + string + "' is invalid.");
        }
        cpd2.aaa(sFPaperdollConstants$DummyMeshPriorityLevels);
        return cpd2;
    }

    private cqb aiq(Node node) {
        cqb cqb2 = new cqb();
        this.aaa(node, cqb2);
        String string = lrq.aaa(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels = SFPaperdollConstants$SubsetMeshPriorityLevels.getSubsetMeshPriorityLevel(string);
        if (sFPaperdollConstants$SubsetMeshPriorityLevels == null) {
            throw new aci("SubsetMeshPriorityLevel '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "FileName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'FileName' has invalid value.");
        }
        cqb2.aaa(sFPaperdollConstants$SubsetMeshPriorityLevels);
        cqb2.aoe(string2);
        return cqb2;
    }

    private void aaa(Node node, SFMeshItem sFMeshItem) {
        String string = lrq.aaa(node, "SubsetName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'SubsetName' has invalid value.");
        }
        int n = SFPaperdollConstants.aoc(string);
        if (n < 0) {
            throw new aci("SubsetName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFMaterialShaderPair", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFMaterialShaderPair' nodes found.");
        }
        cpj[] cpjArray = new cpj[list.size()];
        int n2 = cpjArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                cpjArray[i] = this.air((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of materialshaderpair " + i + " for subset '" + string + "' failed.", acf2);
            }
        }
        sFMeshItem.bgv(n);
        sFMeshItem.aaa(cpjArray);
    }

    private cpj air(Node node) {
        assert (node != null);
        int n = lrq.aab(node, "MaterialID");
        if (n < 0 || n >= 8) {
            throw new aci("Attribute 'MaterialID' has invalid value.");
        }
        String string = lrq.aaa(node, "PriorityLevelName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'PriorityLevelName' has invalid value.");
        }
        SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels = SFPaperdollConstants$MaterialPriorityLevels.getMaterialPriorityLevel(string);
        if (sFPaperdollConstants$MaterialPriorityLevels == null) {
            throw new aci("MaterialPriorityLevel '" + string + "' is invalid.");
        }
        Node node2 = lrq.aad("SFMaterialItem", node);
        cpi cpi2 = this.ais(node2);
        cpi2.bgu(n);
        node2 = lrq.aad("SFShaderItem", node);
        cpz cpz2 = this.ait(node2);
        cpz2.bgu(n);
        cpj cpj2 = new cpj();
        cpj2.aaa(sFPaperdollConstants$MaterialPriorityLevels);
        cpj2.aab(cpi2);
        cpj2.aaa(cpz2);
        return cpj2;
    }

    private cpi ais(Node node) {
        Object object;
        assert (node != null);
        this.bikk.clear();
        for (int i = 0; i < 1; ++i) {
            object = null;
            object = i == 0 ? "TextureName" : "TextureName" + (i + 1);
            try {
                String string = lrq.aaa(node, (String)object);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Attribute '" + (String)object + "' has invalid value.");
                }
                this.bikk.add(string);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of texturename " + i + " failed.", acf2);
            }
        }
        String[] stringArray = new String[this.bikk.size()];
        this.bikk.toArray(stringArray);
        object = new cpi();
        ((cpi)object).aar(stringArray);
        return object;
    }

    private cpz ait(Node node) {
        assert (node != null);
        String string = lrq.aaa(node, "ShaderName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ShaderName' has invalid value.");
        }
        cpz cpz2 = new cpz();
        cpz2.aob(false);
        cpz2.setShaderName(string);
        return cpz2;
    }
}

