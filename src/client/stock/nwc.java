// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class nwc
extends JTree {
    protected static final nhv bwbo = nhv.sgx();

    public nwc() {
        this((Document)null);
    }

    public nwc(Document document) {
        super(new nwd());
        this.setRootVisible(false);
        this.aat(document);
    }

    public void aat(Document document) {
        ((nwd)this.getModel()).aat(document);
        this.expandRow(0);
    }

    public Document tej() {
        return ((nwd)this.getModel()).tej();
    }

    public Node aej(Object object) {
        return ((nwd)this.getModel()).aej(object);
    }

    public void aaa(Node node, DefaultMutableTreeNode defaultMutableTreeNode) {
        ((nwd)this.getModel()).aab(node, defaultMutableTreeNode);
        this.treeDidChange();
    }

    public void tek() {
        ((nwd)this.getModel()).tek();
    }
}

