// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psq
implements ActionListener {
    final /* synthetic */ psb cblp;

    psq(psb psb2) {
        this.cblp = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cblp.acn(actionEvent);
    }
}

