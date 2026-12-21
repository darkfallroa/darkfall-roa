// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class piz
implements ActionListener {
    final /* synthetic */ JDialog cahv;

    piz(pix pix2, JDialog jDialog) {
        this.cahv = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cahv.dispose();
    }
}

