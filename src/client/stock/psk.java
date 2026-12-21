// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psk
implements ActionListener {
    final /* synthetic */ psb cblj;

    psk(psb psb2) {
        this.cblj = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblj.ahl(actionEvent);
    }
}

