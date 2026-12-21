// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class job
implements lmh {
    static final /* synthetic */ boolean avdm;
    final /* synthetic */ jnv avdn;

    job(jnv jnv2) {
        this.avdn = jnv2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avdm && lml2 != lll.bdce) {
            throw new AssertionError();
        }
        if (bl) {
            this.avdn.dcn(1);
        }
    }

    static {
        avdm = !jnv.class.desiredAssertionStatus();
    }
}

