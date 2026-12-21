// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class gdu
extends AbstractAction {
    final /* synthetic */ cfh hgd;

    gdu(cfh cfh2, String string) {
        this.hgd = cfh2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.hgd.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            fcv fcv2;
            og og2 = (og)treePath.getLastPathComponent();
            this.hgd.imw.removeNodeFromParent(og2);
            int n2 = this.hgd.Wu.aB(og2.getName());
            if (n2 > 0 && (fcv2 = cfh.b(this.hgd).pi(n2)) != null) {
                cfh.b(this.hgd).g(fcv2);
            }
        }
    }
}

