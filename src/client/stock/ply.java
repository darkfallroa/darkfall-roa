// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class ply
extends AbstractAction {
    final /* synthetic */ plv capj;

    ply(plv plv2, String string) {
        this.capj = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capj.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            acy acy2 = (acy)treePath.getLastPathComponent();
            acy acy3 = acy2.aci();
            if (acy3 != null) {
                this.capj.aaa(acy3, acy3.acc());
            } else {
                nhv.brk("Classnode is null");
            }
        }
    }
}

