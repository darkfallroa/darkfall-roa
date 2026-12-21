// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class cug
implements ActionListener {
    final /* synthetic */ JDialog boj;
    final /* synthetic */ fva dZW;

    cug(fva fva2, JDialog jDialog) {
        this.dZW = fva2;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boj.dispose();
    }
}

