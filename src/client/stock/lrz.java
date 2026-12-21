// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lrz {
    private SFListItemTree nht = SFGamelogicInfo.sbw();

    public Object abe(String string, int n) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, new nmk(0, 2, 0));
            NodeList nodeList = document.getElementsByTagName("SFFunctionObject");
            if (nodeList.getLength() == 0) {
                throw new acf("SFFile '" + string + "' contains no 'SFFunctionObject' node.");
            }
            if (n == this.nht.arm("f_Spawn Resource") || n == this.nht.arm("f_Spawn Weapon") || n == this.nht.arm("f_Spawn Ammunition")) {
                return this.abs(nodeList.item(0));
            }
            return null;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private Object abs(Node node) {
        List list = lrq.aac("SFResourceName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFResourceName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            nArray[i] = lxn.aix((Node)list.get(i));
            if (nArray[i] > 0) continue;
            throw new aci("'SFResourceName' node " + i + " has invalid value.");
        }
        return nArray;
    }

    private Node aae(Document document) {
        NodeList nodeList = document.getElementsByTagName("SFFunctionObject");
        if (nodeList.getLength() == 1) {
            return nodeList.item(0);
        }
        return null;
    }

    private boolean aaf(String string, Node node) {
        String string2 = this.aai(string, node);
        return string2 != null && string2.equalsIgnoreCase("true");
    }

    private float aag(String string, Node node) {
        String string2 = this.aai(string, node);
        if (string2 != null) {
            return new Float(string2).floatValue();
        }
        return -1.0f;
    }

    private int aah(String string, Node node) {
        String string2 = this.aai(string, node);
        if (string2 != null) {
            return new Integer(string2);
        }
        return -1;
    }

    private String aai(String string, Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 != null) {
            return node2.getNodeValue();
        }
        return null;
    }
}

