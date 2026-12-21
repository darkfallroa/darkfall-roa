// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class dtl
implements ActionListener {
    final /* synthetic */ egm eoF;

    dtl(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(egm.h(this.eoF), "Do you want to clear All?") == 0) {
            egm.i(this.eoF);
        }
    }
}

