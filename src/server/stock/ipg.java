// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class ipg
extends AbstractAction {
    final /* synthetic */ bgy jbi;

    ipg(bgy bgy2, String string) {
        this.jbi = bgy2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.jbi.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this.jbi, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n2 == 1) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        dkh.c(1, "SFXMLFunctionTreeView", "actionPerformed() Removing node " + og2.getName() + " and its descendants.");
        int n3 = this.jbi.Oz.getType(og2.getName());
        fcv fcv2 = this.jbi.Oz.pi(n3);
        this.jbi.Oz.g(fcv2);
        this.jbi.imw.removeNodeFromParent(og2);
        this.jbi.Wu.jR(og2.getName());
    }
}

