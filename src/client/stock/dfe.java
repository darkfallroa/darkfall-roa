// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;
import spenefett.util.SFGamelogicInfo;

public class dfe {
    private static final String vmj = "SFDynamicLootInfo";
    private static final String vmk = "SFDynamicLootAreaInfo";
    private static final String vml = "ResourceType";
    private static final String vmm = "AmountInWorld";
    private static final String vmn = "LootAliveTime";
    private static final String vmo = "MinimumTimeBetweenLoot";
    private static final String vmp = "Constraint";
    private static final String vmq = "MinDepth";
    private static final String vmr = "MaxDepth";
    private static final String vms = "Floater";
    private static final String vmt = "X1";
    private static final String vmu = "X2";
    private static final String vmv = "Z1";
    private static final String vmw = "Z2";
    private static final String vmx = "MinElevation";
    private static final String vmy = "MaxElevation";
    private static final String vmz = "MaxAngle";
    private static final nmk vna = new nmk(0, 1);

    public List ihz() {
        ArrayList arrayList = ner.rzj();
        String string = "xml-files/server/dynamicloot/dynamiclootinfo.xml";
        string.toLowerCase();
        Document document = null;
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, vna);
        }
        catch (acf acf2) {
            assert (false);
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(vmk);
        if (nodeList.getLength() == 0) {
            return arrayList;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            NamedNodeMap namedNodeMap = node.getAttributes();
            String string2 = namedNodeMap.getNamedItem("AreaName").getNodeValue();
            dfd dfd2 = null;
            dfd2 = new dfd();
            dfd2.aqm(string2);
            Float f = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmt).getNodeValue()));
            Float f2 = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmu).getNodeValue()));
            Float f3 = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmv).getNodeValue()));
            Float f4 = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmw).getNodeValue()));
            dfd2.ake(f.floatValue());
            dfd2.akf(f2.floatValue());
            dfd2.akg(f3.floatValue());
            dfd2.akh(f4.floatValue());
            dfd2.bvq(Integer.parseInt(namedNodeMap.getNamedItem(vmz).getNodeValue()));
            Float f5 = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmx).getNodeValue()));
            Float f6 = Float.valueOf(Float.parseFloat(namedNodeMap.getNamedItem(vmy).getNodeValue()));
            dfd2.akm(f5.floatValue());
            dfd2.akn(f6.floatValue());
            arrayList.add(dfd2);
        }
        return arrayList;
    }

    public List iia() {
        ArrayList arrayList = ner.rzj();
        String string = "xml-files/server/dynamicloot/dynamiclootinfo.xml";
        string.toLowerCase();
        Document document = null;
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, vna);
        }
        catch (acf acf2) {
            assert (false);
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(vmk);
        if (nodeList.getLength() == 0) {
            return arrayList;
        }
        NodeList nodeList2 = document.getElementsByTagName(vmj);
        if (nodeList2.getLength() == 0) {
            return arrayList;
        }
        dfd dfd2 = null;
        for (int i = 0; i < nodeList2.getLength(); ++i) {
            Node node = nodeList2.item(i);
            dfd2 = new dfd();
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = namedNodeMap.getNamedItem(vml);
            assert (node2 != null);
            int n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
            assert (n > 0);
            dfd2.bvo(n);
            node2 = namedNodeMap.getNamedItem(vmm);
            assert (node2 != null);
            int n2 = Integer.parseInt(node2.getNodeValue());
            assert (n2 >= 0);
            dfd2.bvp(n2);
            node2 = namedNodeMap.getNamedItem(vmn);
            assert (node2 != null);
            float f = Float.parseFloat(node2.getNodeValue());
            assert (f > 0.0f);
            dfd2.akj(f);
            node2 = namedNodeMap.getNamedItem(vmo);
            assert (node2 != null);
            float f2 = Float.parseFloat(node2.getNodeValue());
            assert (f2 > 0.0f);
            dfd2.akl(f2);
            node2 = namedNodeMap.getNamedItem(vmq);
            if (node2 != null) {
                dfd2.aix(Float.parseFloat(node2.getNodeValue()));
            }
            if ((node2 = namedNodeMap.getNamedItem(vmr)) != null) {
                dfd2.aiy(Float.parseFloat(node2.getNodeValue()));
            }
            if ((node2 = namedNodeMap.getNamedItem(vms)) != null) {
                dfd2.ann(Boolean.parseBoolean(node2.getNodeValue()));
            }
            node2 = namedNodeMap.getNamedItem(vmp);
            assert (node2 != null);
            String string2 = node2.getNodeValue();
            for (int j = 0; j < nodeList.getLength(); ++j) {
                Node node3 = nodeList.item(j);
                NamedNodeMap namedNodeMap2 = node3.getAttributes();
                String string3 = namedNodeMap2.getNamedItem("AreaName").getNodeValue();
                if (!string3.equals(string2)) continue;
                dfd2.aqm(string3);
                Float f3 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmt).getNodeValue()));
                Float f4 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmu).getNodeValue()));
                Float f5 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmv).getNodeValue()));
                Float f6 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmw).getNodeValue()));
                dfd2.ake(f3.floatValue());
                dfd2.akf(f4.floatValue());
                dfd2.akg(f5.floatValue());
                dfd2.akh(f6.floatValue());
                dfd2.bvq(Integer.parseInt(namedNodeMap2.getNamedItem(vmz).getNodeValue()));
                Float f7 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmx).getNodeValue()));
                Float f8 = Float.valueOf(Float.parseFloat(namedNodeMap2.getNamedItem(vmy).getNodeValue()));
                dfd2.akm(f7.floatValue());
                dfd2.akn(f8.floatValue());
            }
            SFDynamicLootConstraint sFDynamicLootConstraint = SFDynamicLootConstraint.getDynamicLootConstraintFromString(node2.getNodeValue());
            assert (sFDynamicLootConstraint != null);
            dfd2.aaa(sFDynamicLootConstraint);
            arrayList.add(dfd2);
        }
        return arrayList;
    }
}

