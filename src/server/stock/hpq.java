// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpq
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hsr iuD;

    hpq(hsr hsr2) {
        this.iuD = hsr2;
    }

    @Override
    public final void w() {
        if (!s && !hsr.b(this.iuD)) {
            throw new AssertionError();
        }
        if (!s && hsr.d(this.iuD) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)hsr.d(this.iuD).bTL();
        idr idr2 = (idr)hcl2.aHR();
        this.iuD.cM().bAJ.sD().pi(!hcl2.boj());
        hsr.a(this.iuD, null);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == hsr.bwV()) {
            hsr.b(this.iuD, idr2.fgo);
        }
    }

    static {
        s = !hsr.class.desiredAssertionStatus();
    }
}

