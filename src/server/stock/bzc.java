// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bzc
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ guw abP;

    bzc(guw guw2) {
        this.abP = guw2;
    }

    @Override
    public final void w() {
        if (!s && !guw.b(this.abP)) {
            throw new AssertionError();
        }
        if (!s && guw.d(this.abP) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)guw.d(this.abP).bTL();
        eee eee2 = (eee)hcl2.aHR();
        this.abP.cM().bAJ.sD().pi(!hcl2.boj());
        guw.a(this.abP, null);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == guw.bkM()) {
            guw.b(this.abP, eee2.fgo);
        }
        guw.a(this.abP, null);
    }

    static {
        s = !guw.class.desiredAssertionStatus();
    }
}

