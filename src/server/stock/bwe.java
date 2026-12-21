// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bwe
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bzp dah;

    bwe(bzp bzp2) {
        this.dah = bzp2;
    }

    @Override
    public final void w() {
        if (!s && !bzp.a(this.dah)) {
            throw new AssertionError();
        }
        if (!s && bzp.d(this.dah) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)bzp.d(this.dah).bTL();
        kij kij2 = (kij)hcl2.aHR();
        this.dah.cM().bAJ.sD().pi(!hcl2.boj());
        bzp.a(this.dah, null);
    }

    static {
        s = !bzp.class.desiredAssertionStatus();
    }
}

