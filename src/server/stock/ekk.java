// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ekk
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gwf fpF;

    ekk(gwf gwf2) {
        this.fpF = gwf2;
    }

    @Override
    public final void w() {
        if (!s && !gwf.a(this.fpF)) {
            throw new AssertionError();
        }
        if (!s && gwf.g(this.fpF) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)gwf.g(this.fpF).bTL();
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == gwf.c(this.fpF)) {
            this.fpF.bja();
        }
        gwf.a(this.fpF, null);
    }

    static {
        s = !gwf.class.desiredAssertionStatus();
    }
}

