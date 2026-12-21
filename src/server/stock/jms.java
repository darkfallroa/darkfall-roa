// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jms
implements ActionListener {
    final /* synthetic */ bnn aCG;

    jms(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = bnn.a(this.aCG).getSelectedIndex();
        if (n2 == -1) {
            return;
        }
        this.aCG.cGQ = -1;
        bnn.b(this.aCG);
        if (this.aCG.cGQ != -1) {
            Object object;
            if (n2 >= bnn.c(this.aCG).length) {
                object = new int[n2 + 1];
                for (int i2 = 0; i2 < ((int[])object).length; ++i2) {
                    object[i2] = i2 < bnn.c(this.aCG).length ? bnn.c(this.aCG)[i2] : 0;
                }
                bnn.a(this.aCG, object);
            }
            bnn.c((bnn)this.aCG)[n2] = this.aCG.cGQ;
            object = (alv)bnn.d(this.aCG).uk(4104);
            object.aHq = (int[])bnn.c(this.aCG).clone();
            bnn.d(this.aCG).a((jad)object, null, null);
            bnn.a(this.aCG).updateUI();
            bnn.a(this.aCG).repaint();
        }
    }
}

