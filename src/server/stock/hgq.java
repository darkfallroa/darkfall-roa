// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hgq
implements ChangeListener {
    final /* synthetic */ bfr hXc;

    hgq(bfr bfr2) {
        this.hXc = bfr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bfr.b(this.hXc).me(bfr.e(this.hXc).getValue());
        bfr.f(this.hXc).setText(Integer.toString(bfr.e(this.hXc).getValue()));
    }
}

