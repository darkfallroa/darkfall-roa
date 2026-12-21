// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class iyk
implements jzp {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bub jlZ;

    iyk(bub bub2) {
        this.jlZ = bub2;
    }

    @Override
    public final void b(IObserverForMarkers$Type iObserverForMarkers$Type, iqm iqm2) {
        if (!s && !bub.a(this.jlZ)) {
            throw new AssertionError();
        }
        this.jlZ.a(iObserverForMarkers$Type, iqm2);
    }

    static {
        s = !bub.class.desiredAssertionStatus();
    }
}

