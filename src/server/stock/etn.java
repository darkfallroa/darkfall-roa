// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;

class etn
extends AbstractAction {
    final /* synthetic */ hjq coB;

    etn(hjq hjq2, String string) {
        this.coB = hjq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath;
        if (hjq.a(this.coB) == null) {
            hjq.a(this.coB, new kwe(this.coB, this.coB.Wu.getLocation()));
        }
        if (!hjq.a(this.coB).isVisible()) {
            hjq.a(this.coB).setVisible(true);
        }
        if ((treePath = this.coB.dSS.getSelectionModel().getSelectionPath()) == null) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        fcv fcv2 = og2.lj();
        dux dux2 = og2.lk();
        if (fcv2 == null || dux2 == null) {
            return;
        }
        if (this.coB instanceof dsq) {
            hjq.a(this.coB).setTitle("Action ContentDialog");
        } else if (this.coB instanceof lnr) {
            hjq.a(this.coB).setTitle("Effect ContentDialog");
        } else if (this.coB instanceof bgy) {
            hjq.a(this.coB).setTitle("Function ContentDialog");
        } else if (this.coB instanceof dgu) {
            hjq.a(this.coB).setTitle("Resource ContentDialog");
        } else if (this.coB instanceof epf) {
            hjq.a(this.coB).setTitle("Skill ContentDialog");
        } else {
            hjq.a(this.coB).setTitle("TreeView ContentDialog");
        }
        hjq.a(this.coB).a(og2, fcv2, dux2);
    }
}

