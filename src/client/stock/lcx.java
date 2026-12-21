// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcx
implements ndn {
    static final /* synthetic */ boolean bbki;
    final /* synthetic */ lcs bbkj;

    lcx(lcs lcs2) {
        this.bbkj = lcs2;
    }

    @Override
    public final boolean lwu() {
        if (!bbki && !this.bbkj.Initialized) {
            throw new AssertionError();
        }
        if (!this.bbkj.ptv()) {
            this.bbkj.pts();
        }
        return true;
    }

    static {
        bbki = !lcs.class.desiredAssertionStatus();
    }
}

