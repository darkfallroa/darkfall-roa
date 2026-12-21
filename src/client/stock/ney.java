// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ney
implements ActionListener {
    final /* synthetic */ nev bphn;

    ney(nev nev2) {
        this.bphn = nev2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.bphn.bphb) {
            this.bphn.aag(actionEvent);
        }
    }
}

