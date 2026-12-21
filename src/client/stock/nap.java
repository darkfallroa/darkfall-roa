// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class nap
extends AbstractAction {
    final /* synthetic */ nan boiy;

    nap(nan nan2, String string) {
        this.boiy = nan2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boiy.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            int n = JOptionPane.showConfirmDialog(this.boiy, "Do you really want to delete the resource", "Deletion confirmation", 0);
            if (n == 1) {
                return;
            }
            mys mys2 = (mys)treePath.getLastPathComponent();
            nhv.aav(1, "SFXMLResourceTreeView", "actionPerformed() Removing node " + mys2.getName() + " and its descendants.");
            if (mys2.isNodeAncestor(this.boiy.bolk)) {
                this.boiy.boli.removeNodeFromParent(mys2);
                this.boiy.bnxs.bow(mys2.getName());
            } else {
                int n2 = this.boiy.ResourceTree.arm(mys2.getName());
                ngx ngx2 = this.boiy.ResourceTree.dxj(n2);
                this.boiy.ResourceTree.aaj(ngx2);
                this.boiy.boli.removeNodeFromParent(mys2);
                this.boiy.bolk.add(mys2);
                this.boiy.boli.reload(this.boiy.bolk);
            }
        }
    }
}

