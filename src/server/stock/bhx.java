// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bhx {
    public static void a(String string, ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            return;
        }
        if (arrayList2 == null) {
            return;
        }
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/aac/" + string);
        }
        catch (kfc kfc2) {
            dkh.c(5, "SFAnimationAACParser", "Document Parse Exception: " + kfc2);
            return;
        }
        bhx.a(document, kqo.qK(string), arrayList, arrayList2);
    }

    private static void a(Document document, String string, ArrayList arrayList, ArrayList arrayList2) {
        Node node = jqv.f("SFAnimationAACTemplate", document);
        if (node == null) {
            dkh.c(5, "SFAnimationAACParser", "SFANIMATIONAAC_TEMPLATE [" + string + "] is invalid!");
            assert (false);
            return;
        }
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Object object;
            Node node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("StateGroup") && (object = bhx.D(node2)) != null) {
                arrayList.add(object);
            }
            if (!node2.getNodeName().equals("MaterialGroup") || (object = bhx.C(node2)) == null) continue;
            arrayList2.add(object);
        }
    }

    private static gnd C(Node node) {
        NodeList nodeList;
        NamedNodeMap namedNodeMap = node.getAttributes();
        gnd gnd2 = new gnd();
        Node node2 = namedNodeMap.getNamedItem("Category");
        if (node2 != null) {
            gnd2.huq = node2.getNodeValue();
        }
        if ((node2 = namedNodeMap.getNamedItem("Type")) != null) {
            gnd2.Type = Integer.parseInt(node2.getNodeValue());
        }
        if ((nodeList = node.getChildNodes()).getLength() < 1) {
            return null;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node3 = nodeList.item(i2);
            if (!node3.getNodeName().equals("Sound") || (node2 = (namedNodeMap = node3.getAttributes()).getNamedItem("Name")) == null) continue;
            gnd2.hur.add(node2.getNodeValue());
        }
        return gnd2;
    }

    private static cig D(Node node) {
        NodeList nodeList;
        NamedNodeMap namedNodeMap = node.getAttributes();
        cig cig2 = new cig();
        Node node2 = namedNodeMap.getNamedItem("Left");
        if (node2 != null) {
            cig2.dFF = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Right")) != null) {
            cig2.dFG = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Left2")) != null) {
            cig2.dFH = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Right2")) != null) {
            cig2.dFI = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Probability")) != null) {
            cig2.dFJ = Integer.parseInt(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Type")) != null) {
            cig2.Type = Integer.parseInt(node2.getNodeValue());
        }
        if ((nodeList = node.getChildNodes()).getLength() < 1) {
            return null;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            int n2;
            Node node3 = nodeList.item(i2);
            if (!node3.getNodeName().equals("Set") || (node2 = (namedNodeMap = node3.getAttributes()).getNamedItem("Name")) == null || (n2 = byg.eL(node2.getNodeValue())) < 0) continue;
            n2 = byg.kt(n2);
            cig2.dFE.add(new Integer(n2));
        }
        return cig2;
    }
}

