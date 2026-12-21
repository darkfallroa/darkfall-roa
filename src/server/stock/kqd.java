// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers$Type;

public class kqd
extends flv {
    private static final djs Out = djs.esX;

    public final void c(IObserverForMarkers$Type iObserverForMarkers$Type, iqm iqm2) {
        for (jzp jzp2 : this.aQP()) {
            if (hip.icW) {
                try {
                    jzp2.b(iObserverForMarkers$Type, iqm2);
                }
                catch (Throwable throwable) {
                    Out.a(throwable);
                }
                continue;
            }
            jzp2.b(iObserverForMarkers$Type, iqm2);
        }
    }
}

