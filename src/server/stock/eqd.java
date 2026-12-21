// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

class eqd
implements ActionListener {
    final /* synthetic */ fup JZ;

    eqd(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        boolean bl2 = true;
        if (fup.i(this.JZ).isSelected()) {
            bl2 = false;
            fup.a(this.JZ, 4);
        } else {
            fup.a(this.JZ, 0);
        }
        ((JButton)fup.a(this.JZ).get(1)).setEnabled(bl2);
        ((JButton)fup.a(this.JZ).get(3)).setEnabled(bl2);
        ((JButton)fup.a(this.JZ).get(5)).setEnabled(bl2);
        fup.b(this.JZ);
    }
}

