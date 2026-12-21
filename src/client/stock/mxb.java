// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class mxb
extends AbstractAction {
    final /* synthetic */ mwz bnxe;

    mxb(mwz mwz2, String string) {
        this.bnxe = mwz2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bnxe.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this.bnxe, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n == 1) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        int n2 = this.bnxe.bdwa.arm(mys2.getName());
        ngx ngx2 = this.bnxe.bdwa.dxj(n2);
        this.bnxe.bdwa.aaj(ngx2);
        this.bnxe.boli.removeNodeFromParent(mys2);
    }
}

