// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdy
implements ChangeListener {
    final /* synthetic */ int bzql;
    final /* synthetic */ pdt bzqm;

    pdy(pdt pdt2, int n) {
        this.bzqm = pdt2;
        this.bzql = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        afu afu2 = this.bzqm.ajmn.gvx().adb(this.bzql);
        afu2.aak(this.bzqm.bzqa.cod());
    }
}

