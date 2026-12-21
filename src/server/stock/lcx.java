// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class lcx
implements ActionListener {
    final /* synthetic */ hok feG;

    lcx(hok hok2) {
        this.feG = hok2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        og og2;
        TreePath treePath = hok.a(this.feG).getSelectionPath();
        if (treePath != null && (og2 = (og)treePath.getLastPathComponent()) != null) {
            cex cex2 = (cex)og2.lj();
            if (cex2 == null) {
                return;
            }
            if (hok.b(this.feG) || og2.isLeaf()) {
                dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + cex2.getType());
                String string = cex2.getName();
                this.feG.itl.aT(string);
                if (hok.c(this.feG)) {
                    if (hok.d(this.feG)) {
                        JOptionPane.showMessageDialog(this.feG, "ResourceType Selected: " + string);
                    }
                    this.feG.dispose();
                }
                dkh.c(0, this.getClass().getName(), "mouseClicked() : Value is: " + cex2.getDescription());
            }
        }
    }
}

