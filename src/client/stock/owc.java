// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class owc
implements ActionListener {
    final /* synthetic */ ovg bywv;

    owc(ovg ovg2) {
        this.bywv = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(this.bywv.bwdk, "Are you sure you want to save the terrain mesh? Original file can only be recovered from network.") == 0) {
            this.bywv.tsj();
        }
    }
}

