// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pce
implements ActionListener {
    final /* synthetic */ pbs bzlc;

    pce(pbs pbs2) {
        this.bzlc = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzlc.afp(actionEvent);
    }
}

