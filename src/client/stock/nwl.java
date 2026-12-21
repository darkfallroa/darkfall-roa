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

public class nwl
extends DefaultTreeModel {
    private Node bwcs;
    private Hashtable bwbq = new Hashtable();
    private Hashtable bwct = new Hashtable();

    public nwl() {
        this((Node)null);
    }

    public nwl(Node node) {
        super(new DefaultMutableTreeNode());
        if (node != null) {
            this.amp(node);
        }
    }

    public synchronized void amp(Node node) {
        this.bwcs = node;
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.getRoot();
        defaultMutableTreeNode.removeAllChildren();
        this.bwbq.clear();
        this.bwct.clear();
        this.aae(node, defaultMutableTreeNode);
        this.fireTreeStructureChanged(this, new Object[]{this.getRoot()}, new int[0], new Object[0]);
    }

    public Node tep() {
        return this.bwcs;
    }

    public Node aej(Object object) {
        return (Node)this.bwbq.get(object);
    }

    public Hashtable teq() {
        return this.bwbq;
    }

    public TreeNode aek(Object object) {
        Object v = this.bwct.get(object);
        return (TreeNode)v;
    }

    private void aae(Node node, MutableTreeNode mutableTreeNode) {
        if (node == null) {
            return;
        }
        MutableTreeNode mutableTreeNode2 = this.aaf(node, mutableTreeNode);
        NodeList nodeList = node.getChildNodes();
        int n = nodeList != null ? nodeList.getLength() : 0;
        for (int i = 0; i < n; ++i) {
            Node node2 = nodeList.item(i);
            this.aae(node2, mutableTreeNode2);
        }
    }

    private MutableTreeNode aaa(String string, MutableTreeNode mutableTreeNode) {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(string);
        this.insertNodeInto(defaultMutableTreeNode, mutableTreeNode, mutableTreeNode.getChildCount());
        return defaultMutableTreeNode;
    }

    public MutableTreeNode aaf(Node node, MutableTreeNode mutableTreeNode) {
        MutableTreeNode mutableTreeNode2 = this.aaa(nwk.amq(node), mutableTreeNode);
        this.bwbq.put(mutableTreeNode2, node);
        this.bwct.put(node, mutableTreeNode2);
        return mutableTreeNode2;
    }
}

