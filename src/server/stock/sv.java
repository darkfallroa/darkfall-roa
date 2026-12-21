// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class sv {
    private dux Oz = hsj.bvH();

    public Object d(String string, int n2) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, new hhc(0, 2, 0));
            NodeList nodeList = document.getElementsByTagName("SFFunctionObject");
            if (nodeList.getLength() == 0) {
                throw new iyg("SFFile '" + string + "' contains no '" + "SFFunctionObject" + "' node.");
            }
            if (n2 == this.Oz.getType("f_Spawn Resource") || n2 == this.Oz.getType("f_Spawn Weapon") || n2 == this.Oz.getType("f_Spawn Ammunition")) {
                return this.p(nodeList.item(0));
            }
            return null;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private Object p(Node node) {
        List list = jqv.h("SFResourceName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFResourceName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            nArray[i2] = keo.es((Node)list.get(i2));
            if (nArray[i2] > 0) continue;
            throw new fwd("'SFResourceName' node " + i2 + " has invalid value.");
        }
        return nArray;
    }

    private Node j(Document document) {
        NodeList nodeList = document.getElementsByTagName("SFFunctionObject");
        if (nodeList.getLength() == 1) {
            return nodeList.item(0);
        }
        return null;
    }

    private boolean a(String string, Node node) {
        String string2 = this.d(string, node);
        return string2 != null && string2.equalsIgnoreCase("true");
    }

    private float b(String string, Node node) {
        String string2 = this.d(string, node);
        if (string2 != null) {
            return new Float(string2).floatValue();
        }
        return -1.0f;
    }

    private int c(String string, Node node) {
        String string2 = this.d(string, node);
        if (string2 != null) {
            return new Integer(string2);
        }
        return -1;
    }

    private String d(String string, Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 != null) {
            return node2.getNodeValue();
        }
        return null;
    }
}

