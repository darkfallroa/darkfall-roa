// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class nbz
extends AbstractAction {
    final /* synthetic */ nbu bomb;

    nbz(nbu nbu2, String string) {
        this.bomb = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bomb.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            mys mys2 = (mys)treePath.getLastPathComponent();
            this.bomb.aab(treePath, mys2);
        }
    }
}

