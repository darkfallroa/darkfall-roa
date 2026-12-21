// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kua {
    public eqi kKK;
    private final hcz dZ = new fvf(this);
    final /* synthetic */ exl kKL;

    public kua(exl exl2, eqi eqi2) {
        this.kKL = exl2;
        this.kKK = eqi2;
        this.d(true);
    }

    public void destroy() {
        this.d(false);
        this.kKL.q(this.kKK);
        this.kKK = null;
    }

    private void d(boolean bl2) {
        this.kKK.aFO().a(bl2, this.dZ);
    }
}

