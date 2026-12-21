// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psn
implements ActionListener {
    final /* synthetic */ psb cblm;

    psn(psb psb2) {
        this.cblm = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblm.aha(actionEvent);
    }
}

