// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

class nce
extends DefaultTreeCellRenderer {
    final /* synthetic */ nbu bomg;

    nce(nbu nbu2) {
        this.bomg = nbu2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        TreePath treePath = this.bomg.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            mys mys2 = (mys)treePath.getLastPathComponent();
            this.setToolTipText(mys2.rwk());
        } else {
            this.setToolTipText(null);
        }
        return this;
    }
}

