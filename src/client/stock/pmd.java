// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class pmd
extends AbstractAction {
    final /* synthetic */ plv capo;

    pmd(plv plv2, String string) {
        this.capo = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.capo.bolh.getSelectionModel().getSelectionPath();
        if (treePath != null) {
            boolean bl = !this.capo.caoz.acd();
            TreePath treePath2 = new TreePath(this.capo.caoz);
            this.capo.aaa(treePath2, this.capo.caoz, bl);
            this.capo.caoy.reload(this.capo.caoz);
        }
    }
}

