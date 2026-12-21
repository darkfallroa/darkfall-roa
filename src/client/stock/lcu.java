// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcu
implements ndn {
    static final /* synthetic */ boolean bbkc;
    final /* synthetic */ lcs bbkd;

    lcu(lcs lcs2) {
        this.bbkd = lcs2;
    }

    @Override
    public final boolean lwu() {
        if (!bbkc && !this.bbkd.Initialized) {
            throw new AssertionError();
        }
        this.bbkd.ptx();
        return true;
    }

    static {
        bbkc = !lcs.class.desiredAssertionStatus();
    }
}

