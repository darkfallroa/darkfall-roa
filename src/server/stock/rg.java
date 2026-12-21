// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jnf LM;

    rg(jnf jnf2) {
        this.LM = jnf2;
    }

    @Override
    public final void w() {
        if (!s && jnf.f(this.LM) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)jnf.f(this.LM).bTL();
        cay cay2 = (cay)hcl2.aHR();
        jnf.i((jnf)this.LM).bAJ.sC().pi(!hcl2.boj());
        jnf.a(this.LM, null);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == jnf.bSE()) {
            jnf.j(this.LM).cN().a(cay2.KN, cay2.dvQ, cay2.dvR);
        }
    }

    static {
        s = !jnf.class.desiredAssertionStatus();
    }
}

