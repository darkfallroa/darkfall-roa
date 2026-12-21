// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psg
implements ActionListener {
    final /* synthetic */ psb cblf;

    psg(psb psb2) {
        this.cblf = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblf.agy(actionEvent);
    }
}

