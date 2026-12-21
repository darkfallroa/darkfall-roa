// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bao
extends dqj {
    private ahg bsN = null;
    private Node bsO = null;

    public bao(ahg ahg2, Node node) {
        this.bsN = ahg2;
        this.bsO = node;
        this.setTitle("Edit XML Node <" + this.bsO.getNodeName() + ">");
        this.setSize(300, 300);
        dkh.c(0, this.getClass().getName(), "SFXMLNodeEditorDialog created!");
        this.ezQ.setLayout(new FlowLayout());
        this.HC();
    }

    private void HC() {
        NamedNodeMap namedNodeMap = this.bsO.getAttributes();
        Node node = null;
        gzz gzz2 = null;
        gzz2 = new gzz(this.bsO.getNodeName(), this.bsO.getNodeName());
        this.ezQ.add(gzz2);
        for (int i2 = 0; i2 < namedNodeMap.getLength(); ++i2) {
            node = namedNodeMap.item(i2);
            gzz2 = new gzz(node.getNodeName(), node.getNodeValue());
            this.ezQ.add(gzz2);
        }
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        this.qx();
        this.bsN.vU();
        this.dispose();
    }

    @Override
    protected void f(ActionEvent actionEvent) {
        this.qx();
        this.bsN.vU();
        this.dispose();
    }

    @Override
    protected void g(ActionEvent actionEvent) {
        this.bsN.vU();
        this.dispose();
    }

    @Override
    protected void qx() {
        Component[] componentArray = this.ezQ.getComponents();
        gzz gzz2 = null;
        for (int i2 = 0; i2 < componentArray.length; ++i2) {
            int n2;
            if (!(componentArray[i2] instanceof gzz)) continue;
            gzz2 = (gzz)componentArray[i2];
            NamedNodeMap namedNodeMap = this.bsO.getAttributes();
            Node node = null;
            if (gzz2.aW().equals(this.bsO.getNodeName())) {
                dkh.c(4, this.getClass().getName(), "Cannot rename Node. Not implemented!");
                dkh.c(0, "spenefett.worldbuilder.gui.darkfall.xml.SFXMLNodeEditorDialog", "OkButton_actionPerformed() Setting NodeType[" + this.bsO.getNodeType() + "] value!");
                n2 = namedNodeMap.getLength();
                String[] stringArray = new String[n2];
                String[] stringArray2 = new String[n2];
                for (int i3 = 0; i3 < n2; ++i3) {
                    node = namedNodeMap.item(i3);
                    stringArray[i2] = node.getNodeName();
                    stringArray2[i2] = node.getNodeValue();
                }
                Node node2 = this.a(this.bsO.getOwnerDocument(), gzz2.ait(), stringArray, stringArray2);
                this.a(this.bsO, node2);
                continue;
            }
            for (n2 = 0; n2 < namedNodeMap.getLength(); ++n2) {
                node = namedNodeMap.item(n2);
                if (!gzz2.aW().equals(node.getNodeName())) continue;
                dkh.c(0, this.getClass().getName(), "Found Matching Label!");
                node.setNodeValue(gzz2.ait());
            }
        }
    }

    private Node a(Document document, String string, String[] stringArray, String[] stringArray2) {
        Element element = document.createElement(string);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            element.setAttribute(stringArray[i2], stringArray2[i2]);
        }
        return element;
    }

    private void a(Node node, Node node2) {
        Node node3 = node.getParentNode();
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2.appendChild(nodeList.item(0));
            }
        }
        if (node3 != null) {
            node3.replaceChild(node2, node);
        }
    }
}

