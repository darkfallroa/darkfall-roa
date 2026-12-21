// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class how
extends nfp {
    private static final nhy amkb = nhy.btjl;

    public final void cxc(int n) {
        for (lfk lfk2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    lfk2.cys(n);
                }
                catch (Throwable throwable) {
                    amkb.aac(throwable);
                }
                continue;
            }
            lfk2.cys(n);
        }
    }
}

