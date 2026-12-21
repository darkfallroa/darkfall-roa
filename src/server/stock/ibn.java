// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class ibn
implements TreeSelectionListener {
    final /* synthetic */ jah dB;

    ibn(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void valueChanged(TreeSelectionEvent treeSelectionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)treeSelectionEvent.getPath().getLastPathComponent();
        cl cl2 = (cl)defaultMutableTreeNode.getUserObject();
        if (cl2 == null) {
            return;
        }
        this.dB.a(cl2);
    }
}

