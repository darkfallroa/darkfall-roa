// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForItemsMarket;
import spenefett.util.SFDarkfallConfig;

public class hot
extends nfp {
    private static final nhy amjy = nhy.btjl;

    public final void aaa(SFIObserverForItemsMarket.Type type, ipi ipi2) {
        for (SFIObserverForItemsMarket sFIObserverForItemsMarket : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    sFIObserverForItemsMarket.aab(type, ipi2);
                }
                catch (Throwable throwable) {
                    amjy.aac(throwable);
                }
                continue;
            }
            sFIObserverForItemsMarket.aab(type, ipi2);
        }
    }
}

