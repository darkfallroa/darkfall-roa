// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psc
implements ActionListener {
    final /* synthetic */ psb cblb;

    psc(psb psb2) {
        this.cblb = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblb.ahf(actionEvent);
    }
}

