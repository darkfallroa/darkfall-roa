// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnz
implements lmg {
    static final /* synthetic */ boolean avdi;
    final /* synthetic */ jnv avdj;

    jnz(jnv jnv2) {
        this.avdj = jnv2;
    }

    @Override
    public final void aaa(lmk lmk2, float f) {
        if (!avdi && lmk2 != lll.bdca) {
            throw new AssertionError();
        }
        int n = f < 0.0f ? -1 : 1;
        this.avdj.dcn(n);
    }

    static {
        avdi = !jnv.class.desiredAssertionStatus();
    }
}

