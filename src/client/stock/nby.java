// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class nby
extends AbstractAction {
    final /* synthetic */ nbu boma;

    nby(nbu nbu2, String string) {
        this.boma = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boma.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            mys mys2 = (mys)treePath.getLastPathComponent();
            this.boma.aaa(treePath, mys2);
        }
    }
}

