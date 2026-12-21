// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class ahh
extends AbstractAction {
    final /* synthetic */ cpx avn;

    ahh(cpx cpx2, String string) {
        this.avn = cpx2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = cpx.a(this.avn).getSelectionModel().getSelectionPath();
        if (treePath != null) {
            boolean bl2 = !cpx.c(this.avn).zf();
            TreePath treePath2 = new TreePath(cpx.c(this.avn));
            cpx.a(this.avn, treePath2, cpx.c(this.avn), bl2);
            cpx.d(this.avn).reload(cpx.c(this.avn));
        }
    }
}

