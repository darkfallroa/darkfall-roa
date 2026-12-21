// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class eqe
implements ActionListener {
    final /* synthetic */ fup JZ;

    eqe(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = fup.j(this.JZ).getSelectedIndex();
        if (n2 == -1) {
            return;
        }
        this.JZ.cGQ = -1;
        fup.k(this.JZ);
        if (this.JZ.cGQ != -1) {
            fup.g((fup)this.JZ)[n2] = this.JZ.cGQ;
            alv alv2 = (alv)fup.c(this.JZ).uk(4104);
            alv2.aHq = (int[])fup.g(this.JZ).clone();
            fup.c(this.JZ).a(alv2, null, null);
            fup.j(this.JZ).updateUI();
            fup.j(this.JZ).repaint();
        }
    }
}

