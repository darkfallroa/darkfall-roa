// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcf
implements ActionListener {
    final /* synthetic */ pbs bzld;

    pcf(pbs pbs2) {
        this.bzld = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzld.afq(actionEvent);
    }
}

