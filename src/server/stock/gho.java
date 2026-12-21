// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gho
implements ActionListener {
    final /* synthetic */ bnn aCG;

    gho(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (int i2 = 0; i2 < bnn.v(this.aCG).length; ++i2) {
            eix eix2 = (eix)bnn.d(this.aCG).uk(4100);
            eix2.c(bnn.v(this.aCG)[i2]);
            bnn.d(this.aCG).a(eix2, null, null);
        }
    }
}

