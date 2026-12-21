// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class jmg {
    private final hhc ly = gwc.ly;
    private kkn sh = new kkn();
    private dux ResourceTree = hsj.bvJ();

    public void pC(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SFResourceAttributeInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwg();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                try {
                    ltj ltj2 = this.dx(nodeList.item(i2));
                    Integer n2 = new Integer(ltj2.ResourceType);
                    if (map2.containsKey(n2)) {
                        throw new iyg("ResourceAttributeInfo for resource '" + ltj2.getResourceName() + "' already exists in ResourceAttributeInfoMap.");
                    }
                    map2.put(n2, ltj2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of ResourceAttributeInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void pD(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("ResourceVendorInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwh();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                try {
                    dgl dgl2 = this.dy(nodeList.item(i2));
                    Integer n2 = new Integer(dgl2.ResourceType);
                    if (map2.containsKey(n2)) {
                        throw new iyg("ResourceVendorInfo for resource '" + dgl2.getResourceName() + "' already exists in ResourceVendorInfoMap.");
                    }
                    map2.put(n2, dgl2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of ResourceVendorInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void pE(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SFWorkStationInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwi();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    fkp fkp2 = this.dz(nodeList.item(i2));
                    if (map2.containsKey(fkp2.gfX)) {
                        throw new iyg("WorkStationInfo with Key=[" + fkp2.gfX + "] already exists in WorkStationInfoMap.");
                    }
                    asb asb2 = fkp2.gfX;
                    if (euj.c(asb2.aZq, asb2.akl, true) != null) {
                        throw new iyg("WorkStationInfo with CraftingSkill='" + asb2.getSkillName() + "' and WorkStationResource'" + asb2.getResourceName() + "' already exists in WorkStationInfoMap.");
                    }
                    map2.put(asb2, fkp2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of WorkStationInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private ltj dx(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            String string = jqv.dJ(node2);
            throw new fwd("Node 'SFResourceName' has invalid value: '" + string + "'");
        }
        try {
            List list = this.sh.h(node, true);
            ltj ltj2 = new ltj(n2);
            ltj2.a(list.toArray(new dsy[list.size()]));
            return ltj2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attributes failed for resource '" + this.ResourceTree.getName(n2) + "'", iyg2);
        }
    }

    private dgl dy(Node node) {
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        int n3 = jqv.f(node, "Quantity");
        if (n3 <= 0) {
            throw new fwd("Attribute 'Quantity' has invalid value for '" + string + "'");
        }
        return new dgl(n2, n3);
    }

    private fkp dz(Node node) {
        Node node2 = jqv.i("SFCraftingSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFCraftingSkillName' has invalid value.");
        }
        node2 = jqv.i("SFWorkStationResourceName", node);
        int n3 = keo.es(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFWorkStationResourceName' has invalid value.");
        }
        asb asb2 = new asb(n2, n3);
        List list = jqv.h("SFRootResourceName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFRootResourceName' nodes found for Key=[" + asb2 + "]");
        }
        int[] nArray = new int[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            try {
                nArray[i2] = keo.es((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of rootresourcename " + i2 + " failed for Key=[" + asb2 + "]", iyg2);
            }
        }
        return new fkp(asb2, nArray);
    }
}

