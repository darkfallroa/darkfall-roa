// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psf
implements ActionListener {
    final /* synthetic */ psb cble;

    psf(psb psb2) {
        this.cble = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cble.ahd(actionEvent);
    }
}

