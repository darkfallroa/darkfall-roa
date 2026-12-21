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

public class pvt
extends nzd {
    private pvq cbqs = null;
    private Node cbqt = null;

    public pvt(pvq pvq2, Node node) {
        this.cbqs = pvq2;
        this.cbqt = node;
        this.setTitle("Edit XML Node <" + this.cbqt.getNodeName() + ">");
        this.setSize(300, 300);
        nhv.aav(0, this.getClass().getName(), "SFXMLNodeEditorDialog created!");
        this.bwhv.setLayout(new FlowLayout());
        this.ufq();
    }

    private void ufq() {
        NamedNodeMap namedNodeMap = this.cbqt.getAttributes();
        Node node = null;
        nym nym2 = null;
        nym2 = new nym(this.cbqt.getNodeName(), this.cbqt.getNodeName());
        this.bwhv.add(nym2);
        for (int i = 0; i < namedNodeMap.getLength(); ++i) {
            node = namedNodeMap.item(i);
            nym2 = new nym(node.getNodeName(), node.getNodeValue());
            this.bwhv.add(nym2);
        }
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        this.tgg();
        this.cbqs.ufm();
        this.dispose();
    }

    @Override
    protected void aao(ActionEvent actionEvent) {
        this.tgg();
        this.cbqs.ufm();
        this.dispose();
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        this.cbqs.ufm();
        this.dispose();
    }

    @Override
    protected void tgg() {
        Component[] componentArray = this.bwhv.getComponents();
        nym nym2 = null;
        for (int i = 0; i < componentArray.length; ++i) {
            int n;
            if (!(componentArray[i] instanceof nym)) continue;
            nym2 = (nym)componentArray[i];
            NamedNodeMap namedNodeMap = this.cbqt.getAttributes();
            Node node = null;
            if (nym2.tem().equals(this.cbqt.getNodeName())) {
                nhv.aav(4, this.getClass().getName(), "Cannot rename Node. Not implemented!");
                nhv.aav(0, "spenefett.worldbuilder.gui.darkfall.xml.SFXMLNodeEditorDialog", "OkButton_actionPerformed() Setting NodeType[" + this.cbqt.getNodeType() + "] value!");
                n = namedNodeMap.getLength();
                String[] stringArray = new String[n];
                String[] stringArray2 = new String[n];
                for (int j = 0; j < n; ++j) {
                    node = namedNodeMap.item(j);
                    stringArray[i] = node.getNodeName();
                    stringArray2[i] = node.getNodeValue();
                }
                Node node2 = this.aaa(this.cbqt.getOwnerDocument(), nym2.ter(), stringArray, stringArray2);
                this.aaa(this.cbqt, node2);
                continue;
            }
            for (n = 0; n < namedNodeMap.getLength(); ++n) {
                node = namedNodeMap.item(n);
                if (!nym2.tem().equals(node.getNodeName())) continue;
                nhv.aav(0, this.getClass().getName(), "Found Matching Label!");
                node.setNodeValue(nym2.ter());
            }
        }
    }

    private Node aaa(Document document, String string, String[] stringArray, String[] stringArray2) {
        Element element = document.createElement(string);
        for (int i = 0; i < stringArray.length; ++i) {
            element.setAttribute(stringArray[i], stringArray2[i]);
        }
        return element;
    }

    private void aaa(Node node, Node node2) {
        Node node3 = node.getParentNode();
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2.appendChild(nodeList.item(0));
            }
        }
        if (node3 != null) {
            node3.replaceChild(node2, node);
        }
    }
}

