// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

class oqr
implements ActionListener {
    final /* synthetic */ JTextField byij;
    final /* synthetic */ oqq byik;

    oqr(oqq oqq2, JTextField jTextField) {
        this.byik = oqq2;
        this.byij = jTextField;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byik.bwk(this.byij.getText());
    }
}

