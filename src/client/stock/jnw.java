// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnw
implements lmg {
    static final /* synthetic */ boolean avdc;
    final /* synthetic */ jnv avdd;

    jnw(jnv jnv2) {
        this.avdd = jnv2;
    }

    @Override
    public final void aaa(lmk lmk2, float f) {
        if (!avdc && lmk2 != lll.bdbz) {
            throw new AssertionError();
        }
        int n = f < 0.0f ? -1 : 1;
        this.avdd.dco(n);
    }

    static {
        avdc = !jnv.class.desiredAssertionStatus();
    }
}

