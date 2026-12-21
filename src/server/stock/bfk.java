// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

class bfk
extends DefaultTreeCellRenderer {
    final /* synthetic */ hjq coB;

    bfk(hjq hjq2) {
        this.coB = hjq2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        TreePath treePath = this.coB.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            og og2 = (og)treePath.getLastPathComponent();
            this.setToolTipText(og2.getToolTipText());
        } else {
            this.setToolTipText(null);
        }
        return this;
    }
}

