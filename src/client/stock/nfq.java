// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class nfq
extends nfp {
    private static final nhy bszr = nhy.btjl;

    public final boolean sbd() {
        for (ndn ndn2 : this.sbb()) {
            if (SFDarkfallConfig.bpim) {
                try {
                    if (!ndn2.lwu()) continue;
                    return true;
                }
                catch (Throwable throwable) {
                    bszr.aac(throwable);
                    continue;
                }
            }
            if (!ndn2.lwu()) continue;
            return true;
        }
        return false;
    }
}

