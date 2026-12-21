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

class nwd
extends DefaultTreeModel
implements Serializable {
    private Document bwbp;
    private Hashtable bwbq = new Hashtable();

    public nwd() {
        this((Document)null);
    }

    public nwd(Document document) {
        super(new DefaultMutableTreeNode());
        this.aat(document);
    }

    public synchronized void aat(Document document) {
        this.bwbp = document;
        ((DefaultMutableTreeNode)this.getRoot()).removeAllChildren();
        this.bwbq.clear();
        this.tek();
        this.fireTreeStructureChanged(this, new Object[]{this.getRoot()}, new int[0], new Object[0]);
    }

    public Document tej() {
        return this.bwbp;
    }

    public Node aej(Object object) {
        return (Node)this.bwbq.get(object);
    }

    void tek() {
        if (this.bwbp == null) {
            return;
        }
        NodeList nodeList = this.bwbp.getChildNodes();
        int n = nodeList != null ? nodeList.getLength() : 0;
        MutableTreeNode mutableTreeNode = (MutableTreeNode)this.getRoot();
        block4: for (int i = 0; i < n; ++i) {
            Node node = nodeList.item(i);
            switch (node.getNodeType()) {
                case 9: {
                    mutableTreeNode = this.aaa(node, mutableTreeNode);
                    continue block4;
                }
                case 1: {
                    this.aab(node, mutableTreeNode);
                    continue block4;
                }
            }
        }
    }

    private MutableTreeNode aaa(String string, MutableTreeNode mutableTreeNode) {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(string);
        this.insertNodeInto(defaultMutableTreeNode, mutableTreeNode, mutableTreeNode.getChildCount());
        return defaultMutableTreeNode;
    }

    private MutableTreeNode aaa(Node node, MutableTreeNode mutableTreeNode) {
        MutableTreeNode mutableTreeNode2 = this.aaa("<" + node.getNodeName() + ">", mutableTreeNode);
        this.bwbq.put(mutableTreeNode2, node);
        return mutableTreeNode2;
    }

    public void aab(Node node, DefaultMutableTreeNode defaultMutableTreeNode) {
        nhv.aav(0, this.getClass().getName(), "UpdateNode called");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        stringBuilder.append(node.getNodeName());
        NamedNodeMap namedNodeMap = node.getAttributes();
        int n = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        for (int i = 0; i < n; ++i) {
            Node node2 = namedNodeMap.item(i);
            stringBuilder.append(' ');
            stringBuilder.append(node2.getNodeName());
            stringBuilder.append("=\"");
            stringBuilder.append(node2.getNodeValue());
            stringBuilder.append('\"');
        }
        stringBuilder.append('>');
        defaultMutableTreeNode.setUserObject(stringBuilder);
        this.bwbq.put(defaultMutableTreeNode, node);
    }

    private MutableTreeNode aab(Node node, MutableTreeNode mutableTreeNode) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        stringBuilder.append(node.getNodeName());
        NamedNodeMap namedNodeMap = node.getAttributes();
        int n = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        for (int i = 0; i < n; ++i) {
            object = namedNodeMap.item(i);
            stringBuilder.append(' ');
            stringBuilder.append(object.getNodeName());
            stringBuilder.append("=\"");
            stringBuilder.append(object.getNodeValue());
            stringBuilder.append('\"');
        }
        stringBuilder.append('>');
        MutableTreeNode mutableTreeNode2 = this.aaa(stringBuilder.toString(), mutableTreeNode);
        this.bwbq.put(mutableTreeNode2, node);
        object = node.getChildNodes();
        int n2 = object != null ? object.getLength() : 0;
        block6: for (int i = 0; i < n2; ++i) {
            Node node2 = object.item(i);
            switch (node2.getNodeType()) {
                case 4: {
                    this.aad(node2, mutableTreeNode2);
                    continue block6;
                }
                case 3: {
                    this.aac(node2, mutableTreeNode2);
                    continue block6;
                }
                case 1: {
                    this.aab(node2, mutableTreeNode2);
                }
            }
        }
        return mutableTreeNode2;
    }

    private MutableTreeNode aac(Node node, MutableTreeNode mutableTreeNode) {
        String string = node.getNodeValue().trim();
        if (string.length() > 0) {
            MutableTreeNode mutableTreeNode2 = this.aaa(string, mutableTreeNode);
            this.bwbq.put(mutableTreeNode2, node);
            return mutableTreeNode2;
        }
        return null;
    }

    private MutableTreeNode aad(Node node, MutableTreeNode mutableTreeNode) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(node.getNodeValue());
        if (stringBuilder.length() > 0) {
            MutableTreeNode mutableTreeNode2 = this.aaa(stringBuilder.toString(), mutableTreeNode);
            this.bwbq.put(mutableTreeNode2, node);
            return mutableTreeNode2;
        }
        return null;
    }
}

