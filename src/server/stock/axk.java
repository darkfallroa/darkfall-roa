// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class axk
implements ActionListener {
    final /* synthetic */ JDialog boj;
    final /* synthetic */ iav bok;

    axk(iav iav2, JDialog jDialog) {
        this.bok = iav2;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.boj.dispose();
    }
}

