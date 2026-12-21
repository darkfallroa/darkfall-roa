// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ghp
implements ActionListener {
    final /* synthetic */ bnn aCG;

    ghp(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jpk jpk2 = (jpk)bnn.k(this.aCG);
        jpk2.dI(bnn.l(this.aCG).getSelectedIndex());
        bnn.i(this.aCG);
    }
}

