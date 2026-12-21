// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class nbj
extends AbstractAction {
    final /* synthetic */ nbh bokh;

    nbj(nbh nbh2, String string) {
        this.bokh = nbh2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bokh.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            mys mys2 = (mys)treePath.getLastPathComponent();
            if (mys2.isNodeAncestor(this.bokh.bolk)) {
                this.bokh.boli.removeNodeFromParent(mys2);
                this.bokh.bnxs.box(mys2.getName());
            } else {
                int n = this.bokh.kps.arm(mys2.getName());
                ngx ngx2 = this.bokh.kps.dxj(n);
                this.bokh.kps.aaj(ngx2);
                this.bokh.boli.removeNodeFromParent(mys2);
                this.bokh.bolk.add(mys2);
                this.bokh.boli.reload(this.bokh.bolk);
            }
        }
    }
}

