// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForNotificationsMarket;
import spenefett.util.SFDarkfallConfig;

public class hov
extends nfp {
    private static final nhy amka = nhy.btjl;

    public final void aaa(SFIObserverForNotificationsMarket.Type type, boolean bl) {
        for (SFIObserverForNotificationsMarket sFIObserverForNotificationsMarket : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    sFIObserverForNotificationsMarket.aab(type, bl);
                }
                catch (Throwable throwable) {
                    amka.aac(throwable);
                }
                continue;
            }
            sFIObserverForNotificationsMarket.aab(type, bl);
        }
    }
}

