// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

class kkm
implements ActionListener {
    final /* synthetic */ JTextField kyW;
    final /* synthetic */ awf apo;

    kkm(awf awf2, JTextField jTextField) {
        this.apo = awf2;
        this.kyW = jTextField;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        awf.a(this.apo, this.kyW.getText());
    }
}

