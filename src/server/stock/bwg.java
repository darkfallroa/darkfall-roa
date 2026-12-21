// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bwg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bzp dah;

    bwg(bzp bzp2) {
        this.dah = bzp2;
    }

    @Override
    public final void w() {
        if (!s && !bzp.a(this.dah)) {
            throw new AssertionError();
        }
        gft gft2 = bzp.b(this.dah);
        if (gft2 == null) {
            // empty if block
        }
        bzp.c(this.dah).pv(gft2 == null);
        bzp.a(this.dah, gft2);
    }

    static {
        s = !bzp.class.desiredAssertionStatus();
    }
}

