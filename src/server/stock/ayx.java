// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ayx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gzf bqr;

    ayx(gzf gzf2) {
        this.bqr = gzf2;
    }

    @Override
    public final void w() {
        if (!s && !gzf.a(this.bqr)) {
            throw new AssertionError();
        }
        this.bqr.bmz();
    }

    static {
        s = !gzf.class.desiredAssertionStatus();
    }
}

