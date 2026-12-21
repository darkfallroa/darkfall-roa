// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class gvx
extends JTree {
    protected static final dkh Ua = dkh.aqz();

    public gvx() {
        this((Document)null);
    }

    public gvx(Document document) {
        super(new iab());
        this.setRootVisible(false);
        this.setDocument(document);
    }

    public void setDocument(Document document) {
        ((iab)this.getModel()).setDocument(document);
        this.expandRow(0);
    }

    public Document getDocument() {
        return ((iab)this.getModel()).getDocument();
    }

    public Node getNode(Object object) {
        return ((iab)this.getModel()).getNode(object);
    }

    public void a(Node node, DefaultMutableTreeNode defaultMutableTreeNode) {
        ((iab)this.getModel()).b(node, defaultMutableTreeNode);
        this.treeDidChange();
    }

    public void bkR() {
        iab.a((iab)this.getModel());
    }
}

