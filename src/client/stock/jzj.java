// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jzj
implements lmh {
    static final /* synthetic */ boolean axdj;
    final /* synthetic */ jzh axdk;

    jzj(jzh jzh2) {
        this.axdk = jzh2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!axdj && !this.axdk.Initialized) {
            throw new AssertionError();
        }
        if (!axdj && lml2 != lll.bddz) {
            throw new AssertionError();
        }
        if (bl) {
            this.axdk.otf();
        }
    }

    static {
        axdj = !jzh.class.desiredAssertionStatus();
    }
}

