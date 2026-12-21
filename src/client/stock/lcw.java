// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcw
implements ndk {
    static final /* synthetic */ boolean bbkg;
    final /* synthetic */ lcs bbkh;

    lcw(lcs lcs2) {
        this.bbkh = lcs2;
    }

    @Override
    public final void observeEvent() {
        if (!bbkg && !this.bbkh.Initialized) {
            throw new AssertionError();
        }
        this.bbkh.puf();
    }

    static {
        bbkg = !lcs.class.desiredAssertionStatus();
    }
}

