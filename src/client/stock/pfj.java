// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class pfj
implements ActionListener {
    final /* synthetic */ JDialog bzxl;

    pfj(pev pev2, JDialog jDialog) {
        this.bzxl = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzxl.dispose();
    }
}

