// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class nfr
extends nfp {
    private final nhy bszs = nhy.btjl;

    public final void abt(Object object) {
        for (ndq ndq2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    ndq2.aay(object);
                }
                catch (Throwable throwable) {
                    this.bszs.aac(throwable);
                }
                continue;
            }
            ndq2.aay(object);
        }
    }
}

