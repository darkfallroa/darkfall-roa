// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psz
implements ActionListener {
    final /* synthetic */ psb cblz;

    psz(psb psb2) {
        this.cblz = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblz.cbkr.setVisible(true);
    }
}

