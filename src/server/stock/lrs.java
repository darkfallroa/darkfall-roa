// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lrs
implements ActionListener {
    final /* synthetic */ keg krC;

    lrs(keg keg2) {
        this.krC = keg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        keg.a(this.krC, actionEvent);
    }
}

