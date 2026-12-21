// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class epm
implements ActionListener {
    final /* synthetic */ JDialog boj;
    final /* synthetic */ fup JZ;

    epm(fup fup2, JDialog jDialog) {
        this.JZ = fup2;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boj.dispose();
    }
}

