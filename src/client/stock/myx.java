// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class myx
extends AbstractAction {
    final /* synthetic */ myv boea;

    myx(myv myv2, String string) {
        this.boea = myv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boea.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            ngx ngx2;
            mys mys2 = (mys)treePath.getLastPathComponent();
            this.boea.boli.removeNodeFromParent(mys2);
            int n = this.boea.bnxs.agj(mys2.getName());
            if (n > 0 && (ngx2 = this.boea.nhu.dxj(n)) != null) {
                this.boea.nhu.aaj(ngx2);
            }
        }
    }
}

