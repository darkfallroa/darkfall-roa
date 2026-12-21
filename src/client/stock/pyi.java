// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class pyi {
    private nhv ajf = nhv.sgx();
    private lqo cbuo;
    private Document abh;

    public boolean acy(lqo lqo2) {
        this.cbuo = lqo2;
        try {
            this.abh = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, "spenefett.worldbuilder.io.xml.SFXMLFileShaderUpdater", "parseFile() : Exception: " + String.valueOf(acn2));
            return false;
        }
        return true;
    }

    public void adr(String string, String string2) {
        if (this.abh != null) {
            Node node = lrq.aaa("Shaders", this.abh);
            if (node != null) {
                if ((node = lrq.aaa(string, node)) != null) {
                    if ((node = lrq.aaa("GlobalShader", node)) != null) {
                        String string3 = lrq.aay(node);
                        Node node2 = this.amy(node);
                        node2.setNodeValue(string2);
                        nhv.aav(0, this.getClass().getName(), "Found Global Shader [" + string3 + "] for Version [" + string + "]");
                    } else {
                        nhv.aav(5, this.getClass().getName(), "No GlobalShader found");
                    }
                } else {
                    nhv.aav(5, this.getClass().getName(), "No shader with version [" + string + "] found");
                }
            } else {
                nhv.aav(5, this.getClass().getName(), "No Shaders node found");
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not update shader. Doc for SFFile [" + String.valueOf(this.cbuo) + "] is null!");
        }
    }

    public Node amy(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            nhv.aav(5, this.getClass().getName(), "Did not find SFString Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void uhb() {
        if (this.cbuo != null && this.cbuo.exists() && this.abh != null) {
            lrr.aaa(this.abh, this.cbuo);
        }
    }
}

