// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ays
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gzf bqr;

    ays(gzf gzf2) {
        this.bqr = gzf2;
    }

    @Override
    public final boolean cO() {
        if (!s && !gzf.a(this.bqr)) {
            throw new AssertionError();
        }
        this.bqr.hPn.bH(true);
        return true;
    }

    static {
        s = !gzf.class.desiredAssertionStatus();
    }
}

