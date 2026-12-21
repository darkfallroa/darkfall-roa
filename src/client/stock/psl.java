// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psl
implements ActionListener {
    final /* synthetic */ psb cblk;

    psl(psb psb2) {
        this.cblk = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblk.ahi(actionEvent);
    }
}

