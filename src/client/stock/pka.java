// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pka
implements ActionListener {
    final /* synthetic */ pjx cajm;

    pka(pjx pjx2) {
        this.cajm = pjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cajm.agb(actionEvent);
    }
}

