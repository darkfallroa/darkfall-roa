// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ghf
implements ActionListener {
    final /* synthetic */ bnn aCG;

    ghf(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bnn.i(this.aCG);
    }
}

