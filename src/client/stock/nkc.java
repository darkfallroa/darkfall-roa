// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class nkc
extends nfp {
    private final nhy btxo = nhy.btjl;

    public final void dyi(int n) {
        for (ndr ndr2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    ndr2.cwl(n);
                }
                catch (Throwable throwable) {
                    this.btxo.aac(throwable);
                }
                continue;
            }
            ndr2.cwl(n);
        }
    }
}

