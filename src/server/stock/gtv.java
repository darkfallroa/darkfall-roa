// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gtv
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kvr hFJ;

    gtv(kvr kvr2) {
        this.hFJ = kvr2;
    }

    @Override
    public final void w() {
        if (!s && !kvr.b(this.hFJ)) {
            throw new AssertionError();
        }
        boolean bl2 = this.hFJ.cM().bAJ.sv().bat().getValue();
        this.hFJ.dE(bl2);
    }

    static {
        s = !kvr.class.desiredAssertionStatus();
    }
}

