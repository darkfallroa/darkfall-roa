// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hgl
implements ChangeListener {
    final /* synthetic */ bfr hXc;

    hgl(bfr bfr2) {
        this.hXc = bfr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bfr.b(this.hXc).d(bfr.a(this.hXc).getColor());
        bfr.c(this.hXc).setColor(bfr.a(this.hXc).getColor());
        bfr.d(this.hXc).setBackground(bfr.a(this.hXc).getColor());
    }
}

