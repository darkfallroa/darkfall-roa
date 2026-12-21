// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.Hashtable;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.MutableTreeNode;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

class iab
extends DefaultTreeModel
implements Serializable {
    private Document iHN;
    private Hashtable iHO = new Hashtable();

    public iab() {
        this((Document)null);
    }

    public iab(Document document) {
        super(new DefaultMutableTreeNode());
        this.setDocument(document);
    }

    public synchronized void setDocument(Document document) {
        this.iHN = document;
        ((DefaultMutableTreeNode)this.getRoot()).removeAllChildren();
        this.iHO.clear();
        this.bkR();
        this.fireTreeStructureChanged(this, new Object[]{this.getRoot()}, new int[0], new Object[0]);
    }

    public Document getDocument() {
        return this.iHN;
    }

    public Node getNode(Object object) {
        return (Node)this.iHO.get(object);
    }

    private void bkR() {
        if (this.iHN == null) {
            return;
        }
        NodeList nodeList = this.iHN.getChildNodes();
        int n2 = nodeList != null ? nodeList.getLength() : 0;
        MutableTreeNode mutableTreeNode = (MutableTreeNode)this.getRoot();
        block4: for (int i2 = 0; i2 < n2; ++i2) {
            Node node = nodeList.item(i2);
            switch (node.getNodeType()) {
                case 9: {
                    mutableTreeNode = this.a(node, mutableTreeNode);
                    continue block4;
                }
                case 1: {
                    this.b(node, mutableTreeNode);
                    continue block4;
                }
            }
        }
    }

    private MutableTreeNode a(String string, MutableTreeNode mutableTreeNode) {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(string);
        this.insertNodeInto(defaultMutableTreeNode, mutableTreeNode, mutableTreeNode.getChildCount());
        return defaultMutableTreeNode;
    }

    private MutableTreeNode a(Node node, MutableTreeNode mutableTreeNode) {
        MutableTreeNode mutableTreeNode2 = this.a("<" + node.getNodeName() + '>', mutableTreeNode);
        this.iHO.put(mutableTreeNode2, node);
        return mutableTreeNode2;
    }

    public void b(Node node, DefaultMutableTreeNode defaultMutableTreeNode) {
        dkh.c(0, this.getClass().getName(), "UpdateNode called");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        stringBuilder.append(node.getNodeName());
        NamedNodeMap namedNodeMap = node.getAttributes();
        int n2 = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = namedNodeMap.item(i2);
            stringBuilder.append(' ');
            stringBuilder.append(node2.getNodeName());
            stringBuilder.append("=\"");
            stringBuilder.append(node2.getNodeValue());
            stringBuilder.append('\"');
        }
        stringBuilder.append('>');
        defaultMutableTreeNode.setUserObject(stringBuilder);
        this.iHO.put(defaultMutableTreeNode, node);
    }

    private MutableTreeNode b(Node node, MutableTreeNode mutableTreeNode) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        stringBuilder.append(node.getNodeName());
        NamedNodeMap namedNodeMap = node.getAttributes();
        int n2 = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            object = namedNodeMap.item(i2);
            stringBuilder.append(' ');
            stringBuilder.append(object.getNodeName());
            stringBuilder.append("=\"");
            stringBuilder.append(object.getNodeValue());
            stringBuilder.append('\"');
        }
        stringBuilder.append('>');
        MutableTreeNode mutableTreeNode2 = this.a(stringBuilder.toString(), mutableTreeNode);
        this.iHO.put(mutableTreeNode2, node);
        object = node.getChildNodes();
        int n3 = object != null ? object.getLength() : 0;
        block6: for (int i3 = 0; i3 < n3; ++i3) {
            Node node2 = object.item(i3);
            switch (node2.getNodeType()) {
                case 4: {
                    this.d(node2, mutableTreeNode2);
                    continue block6;
                }
                case 3: {
                    this.c(node2, mutableTreeNode2);
                    continue block6;
                }
                case 1: {
                    this.b(node2, mutableTreeNode2);
                }
            }
        }
        return mutableTreeNode2;
    }

    private MutableTreeNode c(Node node, MutableTreeNode mutableTreeNode) {
        String string = node.getNodeValue().trim();
        if (string.length() > 0) {
            MutableTreeNode mutableTreeNode2 = this.a(string, mutableTreeNode);
            this.iHO.put(mutableTreeNode2, node);
            return mutableTreeNode2;
        }
        return null;
    }

    private MutableTreeNode d(Node node, MutableTreeNode mutableTreeNode) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(node.getNodeValue());
        if (stringBuilder.length() > 0) {
            MutableTreeNode mutableTreeNode2 = this.a(stringBuilder.toString(), mutableTreeNode);
            this.iHO.put(mutableTreeNode2, node);
            return mutableTreeNode2;
        }
        return null;
    }

    static /* synthetic */ void a(iab iab2) {
        iab2.bkR();
    }
}

