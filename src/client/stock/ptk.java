// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class ptk
implements ActionListener {
    final /* synthetic */ JDialog cbmm;

    ptk(psb psb2, JDialog jDialog) {
        this.cbmm = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbmm.dispose();
    }
}

