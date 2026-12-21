// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hgp
implements ChangeListener {
    final /* synthetic */ bfr hXc;

    hgp(bfr bfr2) {
        this.hXc = bfr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bfr.b(this.hXc).dL(bfr.g(this.hXc).getValue());
        bfr.h(this.hXc).setText(Integer.toString(bfr.g(this.hXc).getValue()));
    }
}

