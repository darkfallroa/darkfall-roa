// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnp
implements ndf {
    static final /* synthetic */ boolean avbr;
    final /* synthetic */ jno avbs;

    jnp(jno jno2) {
        this.avbs = jno2;
    }

    public void aab(gkc gkc2) {
        if (!avbr && this.avbs.avbk != null) {
            throw new AssertionError();
        }
        if (!avbr && gkc2.vqx == -1) {
            throw new AssertionError();
        }
        hsa hsa2 = hsa.cxo(gkc2.vqx);
        this.avbs.aaa(gkc2.aej(), hsa2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((gkc)object);
    }

    static {
        avbr = !jno.class.desiredAssertionStatus();
    }
}

