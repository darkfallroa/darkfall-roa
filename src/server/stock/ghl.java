// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ghl
implements ActionListener {
    final /* synthetic */ bnn aCG;

    ghl(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bnn.w(this.aCG);
    }
}

