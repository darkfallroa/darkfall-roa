// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class nkf
extends nfp {
    private final nhy btxr = nhy.btjl;

    public final void ajz(int n, int n2) {
        for (ndt ndt2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    ndt2.agn(n, n2);
                }
                catch (Throwable throwable) {
                    this.btxr.aac(throwable);
                }
                continue;
            }
            ndt2.agn(n, n2);
        }
    }
}

