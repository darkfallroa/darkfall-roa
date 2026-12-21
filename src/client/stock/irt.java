// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers;
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class irt
implements IObserverForMarkers {
    static final /* synthetic */ boolean arsq;
    final /* synthetic */ irm arsr;

    irt(irm irm2) {
        this.arsr = irm2;
    }

    @Override
    public final void aaa(IObserverForMarkers$Type iObserverForMarkers$Type, huc huc2) {
        if (!arsq && !this.arsr.Initialized) {
            throw new AssertionError();
        }
        this.arsr.aac(iObserverForMarkers$Type, huc2);
    }

    static {
        arsq = !irm.class.desiredAssertionStatus();
    }
}

