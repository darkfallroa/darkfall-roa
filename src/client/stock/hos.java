// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForItems;
import spenefett.util.SFDarkfallConfig;

public class hos
extends nfp {
    private static final nhy Out = nhy.btjl;

    public final void aab(IObserverForItems.Type type, hrv hrv2) {
        for (IObserverForItems iObserverForItems : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    iObserverForItems.aaa(type, hrv2);
                }
                catch (Throwable throwable) {
                    Out.aac(throwable);
                }
                continue;
            }
            iObserverForItems.aaa(type, hrv2);
        }
    }
}

