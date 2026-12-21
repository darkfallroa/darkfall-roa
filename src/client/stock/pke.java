// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pke
implements ActionListener {
    final /* synthetic */ pjx cajq;

    pke(pjx pjx2) {
        this.cajq = pjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cajq.agd(actionEvent);
    }
}

