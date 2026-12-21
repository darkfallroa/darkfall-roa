// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class eua
extends AbstractAction {
    final /* synthetic */ hjq coB;

    eua(hjq hjq2, String string) {
        this.coB = hjq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.coB.dSS.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            og og2 = (og)treePath.getLastPathComponent();
            this.coB.a(treePath, og2);
        }
    }
}

