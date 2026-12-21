// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class par
implements ActionListener {
    final /* synthetic */ JDialog bzhy;

    par(pap pap2, JDialog jDialog) {
        this.bzhy = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhy.dispose();
    }
}

