// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForItems$Type;

public class huk
extends flv {
    private static final djs Out = djs.esX;

    public final void b(IObserverForItems$Type iObserverForItems$Type, lqj lqj2) {
        for (cpz cpz2 : this.aQP()) {
            if (hip.icW) {
                try {
                    cpz2.a(iObserverForItems$Type, lqj2);
                }
                catch (Throwable throwable) {
                    Out.a(throwable);
                }
                continue;
            }
            cpz2.a(iObserverForItems$Type, lqj2);
        }
    }
}

