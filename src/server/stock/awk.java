// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class awk {
    private dkh Ua = dkh.aqz();
    private jtz bmI;
    private Document pf;

    public boolean x(jtz jtz2) {
        this.bmI = jtz2;
        try {
            this.pf = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, "spenefett.worldbuilder.io.xml.SFXMLFileShaderUpdater", "parseFile() : Exception: " + kfc2);
            return false;
        }
        return true;
    }

    public void h(String string, String string2) {
        if (this.pf != null) {
            Node node = jqv.c("Shaders", this.pf);
            if (node != null) {
                if ((node = jqv.f(string, node)) != null) {
                    if ((node = jqv.f("GlobalShader", node)) != null) {
                        String string3 = jqv.dJ(node);
                        Node node2 = this.y(node);
                        node2.setNodeValue(string2);
                        dkh.c(0, this.getClass().getName(), "Found Global Shader [" + string3 + "] for Version [" + string + "]");
                    } else {
                        dkh.c(5, this.getClass().getName(), "No GlobalShader found");
                    }
                } else {
                    dkh.c(5, this.getClass().getName(), "No shader with version [" + string + "] found");
                }
            } else {
                dkh.c(5, this.getClass().getName(), "No Shaders node found");
            }
        } else {
            dkh.c(5, this.getClass().getName(), "Could not update shader. Doc for SFFile [" + this.bmI + "] is null!");
        }
    }

    public Node y(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            dkh.c(5, this.getClass().getName(), "Did not find SFString Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void FQ() {
        if (this.bmI != null && this.bmI.exists() && this.pf != null) {
            gbw.b(this.pf, this.bmI);
        }
    }
}

