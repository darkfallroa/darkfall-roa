// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class npf
implements npk {
    static final /* synthetic */ boolean bvfe;
    final /* synthetic */ npd bvff;

    npf(npd npd2) {
        this.bvff = npd2;
    }

    @Override
    public final void dzx(int n) {
        if (!bvfe && !this.bvff.sra()) {
            throw new AssertionError();
        }
        this.bvff.eao(n);
    }

    static {
        bvfe = !npd.class.desiredAssertionStatus();
    }
}

