// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkb
implements ActionListener {
    final /* synthetic */ pjx cajn;

    pkb(pjx pjx2) {
        this.cajn = pjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cajn.aga(actionEvent);
    }
}

