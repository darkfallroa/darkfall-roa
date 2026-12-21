// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class myl
extends AbstractAction {
    final /* synthetic */ myj bocf;

    myl(myj myj2, String string) {
        this.bocf = myj2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bocf.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this.bocf, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n == 1) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        nhv.aav(1, "SFXMLFunctionTreeView", "actionPerformed() Removing node " + mys2.getName() + " and its descendants.");
        int n2 = this.bocf.nht.arm(mys2.getName());
        ngx ngx2 = this.bocf.nht.dxj(n2);
        this.bocf.nht.aaj(ngx2);
        this.bocf.boli.removeNodeFromParent(mys2);
        this.bocf.bnxs.bov(mys2.getName());
    }
}

