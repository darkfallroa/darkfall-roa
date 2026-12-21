// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers;
import spenefett.util.SFDarkfallConfig;

public class hou
extends nfp {
    private static final nhy amjz = nhy.btjl;

    public final void aab(IObserverForMarkers.Type type, huc huc2) {
        for (IObserverForMarkers iObserverForMarkers : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    iObserverForMarkers.aaa(type, huc2);
                }
                catch (Throwable throwable) {
                    amjz.aac(throwable);
                }
                continue;
            }
            iObserverForMarkers.aaa(type, huc2);
        }
    }
}

