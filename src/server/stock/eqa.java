// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class eqa
implements ActionListener {
    final /* synthetic */ fup JZ;

    eqa(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(fup.c(this.JZ), "Are you sure you want to save the terrain mesh? Original file can only be recovered from network.") == 0) {
            iai iai2 = (iai)fup.c(this.JZ).uk(4101);
            fup.c(this.JZ).a(iai2, null, null);
        }
    }
}

