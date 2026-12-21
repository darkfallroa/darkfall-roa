// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gig
implements ActionListener {
    final /* synthetic */ bnn aCG;

    gig(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bnn.z(this.aCG);
    }
}

