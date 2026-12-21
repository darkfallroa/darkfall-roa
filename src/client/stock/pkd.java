// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pkd
implements ActionListener {
    final /* synthetic */ pjx cajp;

    pkd(pjx pjx2) {
        this.cajp = pjx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cajp.age(actionEvent);
    }
}

