// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hle
implements ndn {
    static final /* synthetic */ boolean alqw;
    final /* synthetic */ hla alqx;

    hle(hla hla2) {
        this.alqx = hla2;
    }

    @Override
    public final boolean lwu() {
        if (!alqw && !this.alqx.Initialized) {
            throw new AssertionError();
        }
        int n = this.alqx.alqc.pca();
        if (n == -1) {
            return true;
        }
        lmi lmi2 = this.alqx.alqb.cxa(n);
        this.alqx.alpx.aaa(lmi2, null);
        return true;
    }

    static {
        alqw = !hla.class.desiredAssertionStatus();
    }
}

