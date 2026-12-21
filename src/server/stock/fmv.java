// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class fmv
extends AbstractAction {
    final /* synthetic */ epf ghL;

    fmv(epf epf2, String string) {
        this.ghL = epf2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.ghL.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            og og2 = (og)treePath.getLastPathComponent();
            if (og2.isNodeAncestor(this.ghL.imy)) {
                this.ghL.imw.removeNodeFromParent(og2);
                this.ghL.Wu.jT(og2.getName());
            } else {
                int n2 = this.ghL.Xl.getType(og2.getName());
                fcv fcv2 = this.ghL.Xl.pi(n2);
                this.ghL.Xl.g(fcv2);
                this.ghL.imw.removeNodeFromParent(og2);
                this.ghL.imy.add(og2);
                this.ghL.imw.reload(this.ghL.imy);
            }
        }
    }
}

