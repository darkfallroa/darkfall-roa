// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class azg
implements ActionListener {
    final /* synthetic */ xg brq;

    azg(xg xg2) {
        this.brq = xg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        xg.g(this.brq).aXz();
        if (xg.b(this.brq)) {
            xg.g(this.brq).aXu();
            int n2 = JOptionPane.showConfirmDialog(this.brq, "Do you want to save SpecialEffects as well", "Save specialeffects confirmation", 0);
            if (n2 == 0) {
                xg.g(this.brq).n(hsj.bvN());
            }
        }
    }
}

