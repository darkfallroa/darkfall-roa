// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bhg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gze csp;

    bhg(gze gze2) {
        this.csp = gze2;
    }

    public void a(dku dku2) {
        if (dku2.dCo instanceof gyt) {
            gze.b(this.csp).i(dku2.dCo);
        } else if (dku2.dCo instanceof lzf) {
            gze.a(this.csp, true);
            gze.c(this.csp).i(dku2.dCo);
            gze.a(this.csp, false);
        } else if (!s) {
            throw new AssertionError();
        }
    }

    static {
        s = !gze.class.desiredAssertionStatus();
    }
}

