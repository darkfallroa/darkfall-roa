// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreeNode;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class jww
extends DefaultTreeModel {
    private Node jTG;
    private Hashtable iHO = new Hashtable();
    private Hashtable jTH = new Hashtable();

    public jww() {
        this((Node)null);
    }

    public jww(Node node) {
        super(new DefaultMutableTreeNode());
        if (node != null) {
            this.bg(node);
        }
    }

    public synchronized void bg(Node node) {
        this.jTG = node;
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.getRoot();
        defaultMutableTreeNode.removeAllChildren();
        this.iHO.clear();
        this.jTH.clear();
        this.e(node, defaultMutableTreeNode);
        this.fireTreeStructureChanged(this, new Object[]{this.getRoot()}, new int[0], new Object[0]);
    }

    public Node getRootNode() {
        return this.jTG;
    }

    public Node getNode(Object object) {
        return (Node)this.iHO.get(object);
    }

    public Hashtable bVF() {
        return this.iHO;
    }

    public TreeNode P(Object object) {
        Object v2 = this.jTH.get(object);
        return (TreeNode)v2;
    }

    private void e(Node node, MutableTreeNode mutableTreeNode) {
        if (node == null) {
            return;
        }
        MutableTreeNode mutableTreeNode2 = this.f(node, mutableTreeNode);
        NodeList nodeList = node.getChildNodes();
        int n2 = nodeList != null ? nodeList.getLength() : 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = nodeList.item(i2);
            this.e(node2, mutableTreeNode2);
        }
    }

    private MutableTreeNode a(String string, MutableTreeNode mutableTreeNode) {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(string);
        this.insertNodeInto(defaultMutableTreeNode, mutableTreeNode, mutableTreeNode.getChildCount());
        return defaultMutableTreeNode;
    }

    public MutableTreeNode f(Node node, MutableTreeNode mutableTreeNode) {
        MutableTreeNode mutableTreeNode2 = this.a(dwx.toString(node), mutableTreeNode);
        this.iHO.put(mutableTreeNode2, node);
        this.jTH.put(node, mutableTreeNode2);
        return mutableTreeNode2;
    }
}

