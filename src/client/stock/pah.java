// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class pah
implements TreeSelectionListener {
    final /* synthetic */ ozk bzhj;

    pah(ozk ozk2) {
        this.bzhj = ozk2;
    }

    @Override
    public void valueChanged(TreeSelectionEvent treeSelectionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)treeSelectionEvent.getPath().getLastPathComponent();
        pbj pbj2 = (pbj)defaultMutableTreeNode.getUserObject();
        if (pbj2 == null) {
            return;
        }
        this.bzhj.aaa(pbj2);
    }
}

