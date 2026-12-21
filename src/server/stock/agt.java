// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class agt
extends AbstractAction {
    final /* synthetic */ cpx avn;

    agt(cpx cpx2, String string) {
        this.avn = cpx2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = cpx.a(this.avn).getSelectionModel().getSelectionPath();
        if (treePath != null) {
            alq alq2 = (alq)treePath.getLastPathComponent();
            alq alq3 = alq2.zj();
            if (alq3 != null) {
                this.avn.a(alq3, alq3.ze());
            } else {
                dkh.print("Classnode is null");
            }
        }
    }
}

