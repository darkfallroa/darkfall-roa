// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class haj
extends AbstractAction {
    final /* synthetic */ dsq hQd;

    haj(dsq dsq2, String string) {
        this.hQd = dsq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.hQd.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this.hQd, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n2 == 1) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        int n3 = this.hQd.dXA.getType(og2.getName());
        fcv fcv2 = this.hQd.dXA.pi(n3);
        this.hQd.dXA.g(fcv2);
        this.hQd.imw.removeNodeFromParent(og2);
    }
}

