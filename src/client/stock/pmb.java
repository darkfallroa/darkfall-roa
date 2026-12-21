// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class pmb
extends AbstractAction {
    final /* synthetic */ plv capm;

    pmb(plv plv2, String string) {
        this.capm = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capm.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            acy acy2 = (acy)treePath.getLastPathComponent();
            this.capm.aaa(treePath, acy2);
        }
    }
}

