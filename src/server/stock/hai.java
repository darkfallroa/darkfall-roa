// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class hai
extends AbstractAction {
    final /* synthetic */ dsq hQd;

    hai(dsq dsq2, String string) {
        this.hQd = dsq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.hQd.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.hQd.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.hQd, "Enter ActionName", "Add Action", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.hQd.dXA.contains(string = string.trim())) {
            return;
        }
        og og3 = new og(1, this.hQd.dXA.getType(string), string);
        og2.add(og3);
        this.hQd.imw.reload(og2);
        int n2 = this.hQd.dXA.getType(og2.getName());
        fcv fcv2 = this.hQd.dXA.pi(n2);
        fdk fdk2 = new fdk();
        fdk2.setName(string);
        fdk2.setType(this.hQd.dXA.awg());
        fdk2.ix(true);
        fdk2.iy(true);
        fdk2.iz(false);
        fdk2.av(0.5);
        fdk2.iA(false);
        this.hQd.dXA.a(fcv2, fdk2, null);
    }
}

