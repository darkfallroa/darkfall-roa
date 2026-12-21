// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gke
implements ActionListener {
    final /* synthetic */ bkz abr;

    gke(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dkh.c(0, this.getClass().getSimpleName(), "playStateButton_ActionPerformed() : Sending AnimationStartMessage!");
        jgp jgp2 = (jgp)bkz.h(this.abr).g(7425);
        jgp2.hD(bkz.c(this.abr).getGUID());
        jgp2.l(bvd.cUO);
        jgp2.jzv = 65566;
        bkz.h(this.abr).a(jgp2);
    }
}

