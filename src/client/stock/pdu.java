// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdu
implements ChangeListener {
    final /* synthetic */ afu bzqd;
    final /* synthetic */ pdt bzqe;

    pdu(pdt pdt2, afu afu2) {
        this.bzqe = pdt2;
        this.bzqd = afu2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bzqd.aak(this.bzqe.bzpx.cod());
    }
}

