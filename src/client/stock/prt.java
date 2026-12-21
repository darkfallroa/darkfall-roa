// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class prt
implements ActionListener {
    final /* synthetic */ prr cbfd;

    prt(prr prr2) {
        this.cbfd = prr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbfd.dispose();
    }
}

