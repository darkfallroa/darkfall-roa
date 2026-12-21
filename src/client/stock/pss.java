// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pss
implements ActionListener {
    final /* synthetic */ psb cblr;

    pss(psb psb2) {
        this.cblr = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblr.agz(actionEvent);
    }
}

