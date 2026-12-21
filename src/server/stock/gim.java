// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class gim
implements ActionListener {
    final /* synthetic */ bnn aCG;

    gim(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(bnn.d(this.aCG), "Are you sure you want to save the terrain mesh? Original file can only be recovered from network.") == 0) {
            bnn.x(this.aCG);
        }
    }
}

