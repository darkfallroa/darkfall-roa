// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class nkd
extends nfp {
    private final nhy btxp = nhy.btjl;

    public final void dyj(int n) {
        for (nds nds2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    nds2.cwl(n);
                }
                catch (Throwable throwable) {
                    this.btxp.aac(throwable);
                }
                continue;
            }
            nds2.cwl(n);
        }
    }
}

