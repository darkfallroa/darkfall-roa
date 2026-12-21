// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class pmc
extends AbstractAction {
    final /* synthetic */ plv capn;

    pmc(plv plv2, String string) {
        this.capn = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capn.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            acy acy2 = (acy)treePath.getLastPathComponent();
            this.capn.aab(treePath, acy2);
        }
    }
}

