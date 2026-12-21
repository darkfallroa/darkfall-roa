// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

class nph
extends nfp {
    nph() {
    }

    public final void dzy(int n) {
        for (npj npj2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    npj2.dzw(n);
                }
                catch (Throwable throwable) {
                    now.bveg.aac(throwable);
                }
                continue;
            }
            npj2.dzw(n);
        }
    }
}

