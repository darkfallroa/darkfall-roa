// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lxb
extends lxe {
    private static final float bijn = 1.0f;
    private static final String bijo = "DropPerDay";
    private static final String bijp = "GroupID";
    private static final String bijq = "SFDroppedByMonsterList";
    private static final String bijr = "SFDropper";
    private static final String bijs = "SFGlobalItem";
    private static final String bijt = "Region";
    private final nmk biju = new nmk(0, 1);

    public Map qps() {
        HashMap<String, Set> hashMap = new HashMap<String, Set>();
        String string = "xml-files/server/globalloot/regionalloot.xml";
        string = string.toLowerCase();
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFGlobalLootParser", "parseRegionalLoot() failed parsing: " + string);
            return null;
        }
        NodeList nodeList = document.getElementsByTagName(bijs);
        if (nodeList.getLength() == 0) {
            return hashMap;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            ddv ddv2 = this.ahu(node);
            if (ddv2 == null) continue;
            Node node2 = lrq.aaa("SFDroppedInRegionList", node);
            List list = lrq.aac("SFRegion", node2);
            for (Node node3 : list) {
                Node node4;
                NamedNodeMap namedNodeMap = node3.getAttributes();
                if (namedNodeMap == null || (node4 = namedNodeMap.getNamedItem("RegionName")) == null) continue;
                Set set2 = (Set)hashMap.get(node4.getNodeValue());
                if (set2 == null) {
                    set2 = ner.rzl();
                    hashMap.put(node4.getNodeValue(), set2);
                }
                set2.add(ddv2);
            }
        }
        return hashMap;
    }

    public Map qpt() {
        Map map2 = ner.rzk();
        String string = "xml-files/server/globalloot/globalloot.xml";
        "xml-files/server/globalloot/globalloot.xml".toLowerCase();
        Document document = null;
        try {
            document = lrq.bfw("xml-files/server/globalloot/globalloot.xml");
            lrq.aaa(document, this.biju);
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseGlobalLootForResourceType() Failed parsing: xml-files/server/globalloot/globalloot.xml");
            assert (false);
            return null;
        }
        NodeList nodeList = document.getElementsByTagName(bijs);
        if (nodeList.getLength() == 0) {
            return map2;
        }
        Map map3 = ner.rzk();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            ddv ddv2 = this.ahu(node);
            if (ddv2 == null) continue;
            Node node2 = lrq.aaa(bijq, node);
            List list = lrq.aac(bijr, node2);
            for (Node node3 : list) {
                Set set2;
                String string2;
                Node node4;
                NamedNodeMap namedNodeMap = node3.getAttributes();
                if (namedNodeMap == null || (node4 = namedNodeMap.getNamedItem("ResourceName")) == null || !(string2 = node4.getNodeValue()).startsWith("r_")) continue;
                if (!map3.containsKey(string2)) {
                    map3.put(string2, string2);
                }
                if ((set2 = (Set)map2.get(map3.get(string2))) == null) {
                    set2 = ner.rzl();
                    map2.put(string2, set2);
                }
                set2.add(ddv2);
            }
        }
        return map2;
    }

    public Map qpu() {
        Map map2 = ner.rzk();
        String string = "xml-files/server/globalloot/globalloot.xml";
        "xml-files/server/globalloot/globalloot.xml".toLowerCase();
        Document document = null;
        try {
            document = lrq.bfw("xml-files/server/globalloot/globalloot.xml");
            lrq.aaa(document, this.biju);
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseGlobalLoot() Failed parsing: xml-files/server/globalloot/globalloot.xml");
            assert (false);
            return null;
        }
        NodeList nodeList = document.getElementsByTagName(bijs);
        if (nodeList.getLength() == 0) {
            return map2;
        }
        Map map3 = ner.rzk();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            ddv ddv2 = this.ahu(node);
            if (ddv2 == null) continue;
            Node node2 = lrq.aaa(bijq, node);
            List list = lrq.aac(bijr, node2);
            for (Node node3 : list) {
                Set set2;
                Node node4;
                NamedNodeMap namedNodeMap = node3.getAttributes();
                if (namedNodeMap == null || (node4 = namedNodeMap.getNamedItem("ResourceName")) == null) continue;
                String string2 = node4.getNodeValue();
                if (!map3.containsKey(string2)) {
                    if (string2.startsWith("r_")) continue;
                    map3.put(string2, string2);
                }
                if ((set2 = (Set)map2.get(map3.get(string2))) == null) {
                    set2 = ner.rzl();
                    map2.put(string2, set2);
                }
                set2.add(ddv2);
            }
        }
        return map2;
    }

    private ddv ahu(Node node) {
        try {
            Node node2;
            Object object;
            NamedNodeMap namedNodeMap = node.getAttributes();
            String string = namedNodeMap.getNamedItem("ResourceName").getNodeValue();
            ddv ddv2 = new ddv();
            dea dea2 = new dea();
            Node node3 = namedNodeMap.getNamedItem("MinQuantity");
            Node node4 = namedNodeMap.getNamedItem("MaxQuantity");
            if (node3 != null && node4 != null) {
                dea2.ngo = Integer.parseInt(node3.getNodeValue());
                dea2.ngp = Integer.parseInt(node4.getNodeValue());
            } else {
                int n = 1;
                object = namedNodeMap.getNamedItem("Quantity");
                if (object != null) {
                    n = Integer.parseInt(object.getNodeValue());
                }
                dea2.gjm = n;
            }
            dea2.Probability = 1.0f;
            dea2.ResourceType = SFGamelogicInfo.sby().arm(string);
            dea2.caq = this.aak(node, string);
            dea2.uap = this.aal(node, string);
            List list = lrq.aac("SFItem", node);
            if (!list.isEmpty()) {
                object = new dea[list.size()];
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    object[i] = this.aad((Node)list.get(i), true);
                }
                dea2.uaq = object;
            }
            ddv2.uad = dea2;
            ddv2.uab = Float.parseFloat(namedNodeMap.getNamedItem(bijo).getNodeValue());
            object = namedNodeMap.getNamedItem(bijt);
            if (object != null) {
                ddv2.uac = namedNodeMap.getNamedItem(bijt).getNodeValue();
            }
            if ((node2 = namedNodeMap.getNamedItem("Probability")) != null) {
                ddv2.Probability = Float.parseFloat(node2.getNodeValue());
            }
            ddv2.uae = Integer.parseInt(namedNodeMap.getNamedItem(bijp).getNodeValue());
            return ddv2;
        }
        catch (NumberFormatException numberFormatException) {
        }
        catch (DOMException dOMException) {
        }
        catch (acf acf2) {
            // empty catch block
        }
        return null;
    }
}

