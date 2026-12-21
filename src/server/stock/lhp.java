// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class lhp
extends AbstractAction {
    final /* synthetic */ dgu iQD;

    lhp(dgu dgu2, String string) {
        this.iQD = dgu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.iQD.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            int n2 = JOptionPane.showConfirmDialog(this.iQD, "Do you really want to delete the resource", "Deletion confirmation", 0);
            if (n2 == 1) {
                return;
            }
            og og2 = (og)treePath.getLastPathComponent();
            dkh.c(1, "SFXMLResourceTreeView", "actionPerformed() Removing node " + og2.getName() + " and its descendants.");
            if (og2.isNodeAncestor(this.iQD.imy)) {
                this.iQD.imw.removeNodeFromParent(og2);
                this.iQD.Wu.jS(og2.getName());
            } else {
                int n3 = this.iQD.ResourceTree.getType(og2.getName());
                fcv fcv2 = this.iQD.ResourceTree.pi(n3);
                this.iQD.ResourceTree.g(fcv2);
                this.iQD.imw.removeNodeFromParent(og2);
                this.iQD.imy.add(og2);
                this.iQD.imw.reload(this.iQD.imy);
            }
        }
    }
}

