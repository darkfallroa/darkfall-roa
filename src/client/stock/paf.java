// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class paf
implements ActionListener {
    final /* synthetic */ JDialog bzhh;

    paf(ozk ozk2, JDialog jDialog) {
        this.bzhh = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhh.dispose();
    }
}

