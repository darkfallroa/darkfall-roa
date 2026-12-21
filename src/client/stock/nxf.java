// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class nxf
implements ActionListener {
    final /* synthetic */ JDialog bwep;

    nxf(nxb nxb2, JDialog jDialog) {
        this.bwep = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwep.dispose();
    }
}

