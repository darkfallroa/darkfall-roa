// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bom
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ atf cIr;

    bom(atf atf2) {
        this.cIr = atf2;
    }

    @Override
    public final void w() {
        if (!s && !atf.a(this.cIr)) {
            throw new AssertionError();
        }
        if (!s && atf.g(this.cIr) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)atf.g(this.cIr).bTL();
        boolean bl2 = hcl2.boj();
        atf.h((atf)this.cIr).bAJ.sE().pi(!bl2);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == atf.i(this.cIr)) {
            p p2 = (p)hcl2.aHR();
            atf.j(this.cIr).a(p2.I, null);
            atf.j(this.cIr).a(p2.J, p2.F);
        }
        atf.b(this.cIr, null);
    }

    static {
        s = !atf.class.desiredAssertionStatus();
    }
}

