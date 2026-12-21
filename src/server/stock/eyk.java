// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class eyk
extends lnz {
    private static final float fIq = 1.0f;
    private static final String fIr = "DropPerDay";
    private static final String cdm = "GroupID";
    private static final String fIs = "SFDroppedByMonsterList";
    private static final String fIt = "SFDropper";
    private static final String fIu = "SFGlobalItem";
    private final hhc bi = new hhc(0, 1);

    public Map aKL() {
        Map map2 = kvs.cgz();
        String string = "xml-files/server/globalloot/globalloot.xml";
        "xml-files/server/globalloot/globalloot.xml".toLowerCase();
        Document document = null;
        try {
            document = jqv.pK("xml-files/server/globalloot/globalloot.xml");
            jqv.c(document, this.bi);
        }
        catch (iyg iyg2) {
            dkh.c(5, this.getClass().getSimpleName(), "parseGlobalLoot() Failed parsing: xml-files/server/globalloot/globalloot.xml");
            assert (false);
            return null;
        }
        NodeList nodeList = document.getElementsByTagName(fIu);
        if (nodeList.getLength() == 0) {
            return map2;
        }
        Map map3 = kvs.cgz();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = nodeList.item(i2);
            qp qp2 = this.bq(node);
            if (qp2 == null) continue;
            Node node2 = jqv.f(fIs, node);
            List list = jqv.h(fIt, node2);
            for (Node node3 : list) {
                Set set;
                Node node4;
                NamedNodeMap namedNodeMap = node3.getAttributes();
                if (namedNodeMap == null || (node4 = namedNodeMap.getNamedItem("ResourceName")) == null) continue;
                String string2 = node4.getNodeValue();
                if (!map3.containsKey(string2)) {
                    if (string2.startsWith("r_")) {
                        int n2 = hsj.bvJ().getType(string2);
                        if (n2 < 0) continue;
                        try {
                            Document document2 = jqv.pK("xml-files/server/resource/" + string2);
                            Node node5 = jqv.f("SFResource", document2);
                            List list2 = this.sh.ex(node5);
                            String string3 = null;
                            for (dsy dsy2 : list2) {
                                if (dsy2.getType() != 1328) continue;
                                eme eme2 = (eme)dsy2;
                                string3 = eme2.getStringValue();
                                map3.put(string2, string3);
                            }
                        }
                        catch (kfc kfc2) {
                        }
                        catch (iyg iyg3) {}
                    } else {
                        map3.put(string2, string2);
                    }
                }
                if ((set = (Set)map2.get(map3.get(string2))) == null) {
                    set = kvs.cgA();
                    map2.put(string2, set);
                }
                set.add(qp2);
            }
        }
        return map2;
    }

    private qp bq(Node node) {
        try {
            imr[] imrArray;
            NamedNodeMap namedNodeMap = node.getAttributes();
            String string = namedNodeMap.getNamedItem("ResourceName").getNodeValue();
            qp qp2 = new qp();
            imr imr2 = new imr();
            Node node2 = namedNodeMap.getNamedItem("MinQuantity");
            Node node3 = namedNodeMap.getNamedItem("MaxQuantity");
            if (node2 != null && node3 != null) {
                imr2.eqB = Integer.parseInt(node2.getNodeValue());
                imr2.eqC = Integer.parseInt(node3.getNodeValue());
            } else {
                int n2 = 1;
                imrArray = namedNodeMap.getNamedItem("Quantity");
                if (imrArray != null) {
                    n2 = Integer.parseInt(imrArray.getNodeValue());
                }
                imr2.jW = n2;
            }
            imr2.Probability = 1.0f;
            imr2.ResourceType = hsj.bvJ().getType(string);
            imr2.jZ = this.l(node, string);
            imr2.iXz = this.m(node, string);
            List list = jqv.h("SFItem", node);
            if (!list.isEmpty()) {
                imrArray = new imr[list.size()];
                int n3 = list.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    imrArray[i2] = this.i((Node)list.get(i2), true);
                }
                imr2.iXA = imrArray;
            }
            qp2.LA = imr2;
            qp2.Lz = Float.parseFloat(namedNodeMap.getNamedItem(fIr).getNodeValue());
            qp2.LB = Integer.parseInt(namedNodeMap.getNamedItem(cdm).getNodeValue());
            return qp2;
        }
        catch (NumberFormatException numberFormatException) {
        }
        catch (DOMException dOMException) {
        }
        catch (iyg iyg2) {
            // empty catch block
        }
        return null;
    }
}

