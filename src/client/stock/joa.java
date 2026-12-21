// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class joa
implements lmh {
    static final /* synthetic */ boolean avdk;
    final /* synthetic */ jnv avdl;

    joa(jnv jnv2) {
        this.avdl = jnv2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avdk && lml2 != lll.bdcd) {
            throw new AssertionError();
        }
        if (bl) {
            this.avdl.dcn(-1);
        }
    }

    static {
        avdk = !jnv.class.desiredAssertionStatus();
    }
}

