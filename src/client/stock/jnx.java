// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnx
implements lmh {
    static final /* synthetic */ boolean avde;
    final /* synthetic */ jnv avdf;

    jnx(jnv jnv2) {
        this.avdf = jnv2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avde && lml2 != lll.bdcb) {
            throw new AssertionError();
        }
        if (bl) {
            this.avdf.dco(-1);
        }
    }

    static {
        avde = !jnv.class.desiredAssertionStatus();
    }
}

