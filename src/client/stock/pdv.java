// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdv
implements ChangeListener {
    final /* synthetic */ aga bzqf;
    final /* synthetic */ pdt bzqg;

    pdv(pdt pdt2, aga aga2) {
        this.bzqg = pdt2;
        this.bzqf = aga2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bzqf.aak(this.bzqg.bzpx.cod());
    }
}

