// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcv
implements ndk {
    static final /* synthetic */ boolean bbke;
    final /* synthetic */ lcs bbkf;

    lcv(lcs lcs2) {
        this.bbkf = lcs2;
    }

    @Override
    public final void observeEvent() {
        if (!bbke && !this.bbkf.Initialized) {
            throw new AssertionError();
        }
        this.bbkf.bgp(false);
    }

    static {
        bbke = !lcs.class.desiredAssertionStatus();
    }
}

