// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class mxs
extends AbstractAction {
    final /* synthetic */ mxq boas;

    mxs(mxq mxq2, String string) {
        this.boas = mxq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boas.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            mys mys2 = (mys)treePath.getLastPathComponent();
            nhv.aav(1, "SFXMLEffectTreeView", "actionPerformed() Removing node " + mys2.getName() + " and its descendants.");
            if (mys2.isNodeAncestor(this.boas.bolk)) {
                this.boas.boli.removeNodeFromParent(mys2);
            } else {
                int n = this.boas.caw.arm(mys2.getName());
                ngx ngx2 = this.boas.caw.dxj(n);
                this.boas.caw.aaj(ngx2);
                this.boas.boli.removeNodeFromParent(mys2);
                this.boas.bolk.add(mys2);
                this.boas.boli.reload(this.boas.bolk);
            }
        }
    }
}

