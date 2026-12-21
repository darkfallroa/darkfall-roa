// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

class npi
extends nfp {
    npi() {
    }

    public final void dzz(int n) {
        for (npk npk2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    npk2.dzx(n);
                }
                catch (Throwable throwable) {
                    now.bveg.aac(throwable);
                }
                continue;
            }
            npk2.dzx(n);
        }
    }
}

