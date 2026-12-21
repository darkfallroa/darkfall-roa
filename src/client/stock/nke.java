// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.IObserverTableHeaderButton$SortOrder;
import spenefett.util.SFDarkfallConfig;

public class nke
extends nfp {
    private final nhy btxq = nhy.btjl;

    public final void aab(int n, IObserverTableHeaderButton$SortOrder iObserverTableHeaderButton$SortOrder) {
        for (IObserverTableHeaderButton iObserverTableHeaderButton : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    iObserverTableHeaderButton.aaa(n, iObserverTableHeaderButton$SortOrder);
                }
                catch (Throwable throwable) {
                    this.btxq.aac(throwable);
                }
                continue;
            }
            iObserverTableHeaderButton.aaa(n, iObserverTableHeaderButton$SortOrder);
        }
    }
}

