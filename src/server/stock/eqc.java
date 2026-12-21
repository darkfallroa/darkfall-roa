// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

class eqc
implements ActionListener {
    final /* synthetic */ JComboBox fvq;
    final /* synthetic */ fup JZ;

    eqc(fup fup2, JComboBox jComboBox) {
        this.JZ = fup2;
        this.fvq = jComboBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JComboBox jComboBox = this.fvq;
        int n2 = jComboBox.getSelectedIndex();
        fup.d(this.JZ).dI(n2);
        fup.b(this.JZ);
    }
}

