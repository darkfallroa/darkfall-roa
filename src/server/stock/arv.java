// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class arv
extends AbstractAction {
    final /* synthetic */ lnr tb;

    arv(lnr lnr2, String string) {
        this.tb = lnr2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.tb.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            og og2 = (og)treePath.getLastPathComponent();
            dkh.c(1, "SFXMLEffectTreeView", "actionPerformed() Removing node " + og2.getName() + " and its descendants.");
            if (og2.isNodeAncestor(this.tb.imy)) {
                this.tb.imw.removeNodeFromParent(og2);
            } else {
                int n2 = this.tb.si.getType(og2.getName());
                fcv fcv2 = this.tb.si.pi(n2);
                this.tb.si.g(fcv2);
                this.tb.imw.removeNodeFromParent(og2);
                this.tb.imy.add(og2);
                this.tb.imw.reload(this.tb.imy);
            }
        }
    }
}

