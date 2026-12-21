// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkf
implements ActionListener {
    final /* synthetic */ pjx cajr;

    pkf(pjx pjx2) {
        this.cajr = pjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cajr.agc(actionEvent);
    }
}

