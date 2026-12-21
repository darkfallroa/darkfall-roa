// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class pgi
implements ActionListener {
    final /* synthetic */ JDialog caak;

    pgi(pfv pfv2, JDialog jDialog) {
        this.caak = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caak.dispose();
    }
}

