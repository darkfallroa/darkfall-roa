// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bzj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ijz dqB;

    bzj(ijz ijz2) {
        this.dqB = ijz2;
    }

    @Override
    public final void w() {
        if (!s && !ijz.a(this.dqB)) {
            throw new AssertionError();
        }
        if (!s && ijz.c(this.dqB) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)ijz.c(this.dqB).bTL();
        lbv lbv2 = (lbv)hcl2.aHR();
        this.dqB.cM().bAJ.sD().pi(!hcl2.boj());
        ijz.a(this.dqB, null);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == ijz.bwV()) {
            ijz.c(this.dqB, lbv2.fgo);
        }
    }

    static {
        s = !ijz.class.desiredAssertionStatus();
    }
}

