// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psr
implements ActionListener {
    final /* synthetic */ psb cblq;

    psr(psb psb2) {
        this.cblq = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblq.aem(actionEvent);
    }
}

