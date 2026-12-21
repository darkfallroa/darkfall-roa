// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jny
implements lmh {
    static final /* synthetic */ boolean avdg;
    final /* synthetic */ jnv avdh;

    jny(jnv jnv2) {
        this.avdh = jnv2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avdg && lml2 != lll.bdcc) {
            throw new AssertionError();
        }
        if (bl) {
            this.avdh.dco(1);
        }
    }

    static {
        avdg = !jnv.class.desiredAssertionStatus();
    }
}

