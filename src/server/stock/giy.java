// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class giy
implements ActionListener {
    final /* synthetic */ JDialog boj;
    final /* synthetic */ bnn aCG;

    giy(bnn bnn2, JDialog jDialog) {
        this.aCG = bnn2;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boj.dispose();
    }
}

