// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdx
implements ChangeListener {
    final /* synthetic */ int bzqj;
    final /* synthetic */ pdt bzqk;

    pdx(pdt pdt2, int n) {
        this.bzqk = pdt2;
        this.bzqj = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        afu afu2 = this.bzqk.ajmn.gvx().adb(this.bzqj);
        afu2.aak(this.bzqk.bzpz.cod());
    }
}

