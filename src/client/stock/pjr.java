// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class pjr
implements ActionListener {
    final /* synthetic */ JDialog caiu;

    pjr(pjl pjl2, JDialog jDialog) {
        this.caiu = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caiu.dispose();
    }
}

