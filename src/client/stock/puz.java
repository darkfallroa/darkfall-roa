// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class puz
implements ActionListener {
    final /* synthetic */ puw cbpk;

    puz(puw puw2) {
        this.cbpk = puw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbpk.byf(JOptionPane.showInputDialog(this.cbpk.cboz, (Object)"SFFile Name"));
        this.cbpk.cboz.rescanCurrentDirectory();
    }
}

