// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

class pe
implements ActionListener {
    final /* synthetic */ fup JZ;

    pe(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JButton jButton = (JButton)actionEvent.getSource();
        for (int i2 = 0; i2 < fup.a(this.JZ).size(); ++i2) {
            if (fup.a(this.JZ).get(i2) != jButton) continue;
            this.JZ.iG(i2);
            return;
        }
    }
}

