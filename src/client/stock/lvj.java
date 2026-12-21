// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lvj {
    public static void aaa(String string, ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            return;
        }
        if (arrayList2 == null) {
            return;
        }
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/aac/" + string);
        }
        catch (acn acn2) {
            nhv.aav(5, "SFAnimationAACParser", "Document Parse Exception: " + String.valueOf(acn2));
            return;
        }
        lvj.aaa(document, lqq.bfc(string), arrayList, arrayList2);
    }

    private static void aaa(Document document, String string, ArrayList arrayList, ArrayList arrayList2) {
        Node node = lrq.aaa("SFAnimationAACTemplate", (Node)document);
        if (node == null) {
            nhv.aav(5, "SFAnimationAACParser", "SFANIMATIONAAC_TEMPLATE [" + string + "] is invalid!");
            assert (false);
            return;
        }
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Object object;
            Node node2 = nodeList.item(i);
            if (node2.getNodeName().equals("StateGroup") && (object = lvj.agq(node2)) != null) {
                arrayList.add(object);
            }
            if (!node2.getNodeName().equals("MaterialGroup") || (object = lvj.agp(node2)) == null) continue;
            arrayList2.add(object);
        }
    }

    private static nms agp(Node node) {
        NodeList nodeList;
        NamedNodeMap namedNodeMap = node.getAttributes();
        nms nms2 = new nms();
        Node node2 = namedNodeMap.getNamedItem("Category");
        if (node2 != null) {
            nms2.buev = node2.getNodeValue();
        }
        if ((node2 = namedNodeMap.getNamedItem("Type")) != null) {
            nms2.Type = Integer.parseInt(node2.getNodeValue());
        }
        if ((nodeList = node.getChildNodes()).getLength() < 1) {
            return null;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("Sound") || (node2 = (namedNodeMap = node3.getAttributes()).getNamedItem("Name")) == null) continue;
            nms2.buew.add(node2.getNodeValue());
        }
        return nms2;
    }

    private static nmt agq(Node node) {
        NodeList nodeList;
        NamedNodeMap namedNodeMap = node.getAttributes();
        nmt nmt2 = new nmt();
        Node node2 = namedNodeMap.getNamedItem("Left");
        if (node2 != null) {
            nmt2.buez = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Right")) != null) {
            nmt2.bufa = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Left2")) != null) {
            nmt2.bufb = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Right2")) != null) {
            nmt2.bufc = Float.parseFloat(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Probability")) != null) {
            nmt2.bufd = Integer.parseInt(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("Type")) != null) {
            nmt2.Type = Integer.parseInt(node2.getNodeValue());
        }
        if ((nodeList = node.getChildNodes()).getLength() < 1) {
            return null;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            int n;
            Node node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("Set") || (node2 = (namedNodeMap = node3.getAttributes()).getNamedItem("Name")) == null || (n = nnk.btt(node2.getNodeValue())) < 0) continue;
            n = nnk.dzj(n);
            nmt2.buey.add(new Integer(n));
        }
        return nmt2;
    }
}

