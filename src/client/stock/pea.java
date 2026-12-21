// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pea
implements ActionListener {
    final /* synthetic */ afs bzqp;
    final /* synthetic */ pdt bzqq;

    pea(pdt pdt2, afs afs2) {
        this.bzqq = pdt2;
        this.bzqp = afs2;
    }

    @Override
    public final void actionPerformed(ActionEvent actionEvent) {
        this.bzqp.acc(this.bzqq.bzqb.tfp());
    }
}

