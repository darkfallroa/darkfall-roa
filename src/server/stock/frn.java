// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class frn
implements ActionListener {
    final /* synthetic */ JDialog boj;
    final /* synthetic */ jah dB;

    frn(jah jah2, JDialog jDialog) {
        this.dB = jah2;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boj.dispose();
    }
}

