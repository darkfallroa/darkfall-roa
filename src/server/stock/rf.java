// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rf
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jnf LM;

    rf(jnf jnf2) {
        this.LM = jnf2;
    }

    @Override
    public final void w() {
        if (!s && jnf.f(this.LM) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)jnf.f(this.LM).bTL();
        ehs ehs2 = (ehs)hcl2.aHR();
        jnf.g((jnf)this.LM).bAJ.sC().pi(!hcl2.boj());
        jnf.a(this.LM, null);
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == jnf.bSE()) {
            if (ehs2.fmP.isInitialized()) {
                ehs2.fmP.remove();
            }
            jnf.h(this.LM).cN().a(ehs2.fmP.aZr());
        } else {
            eio eio2;
            if (ehs2.fmP.isInitialized()) {
                ehs2.fmP.b(ehs2.fmQ);
                ehs2.fmP.x(ehs2.fmR);
            }
            if (ehs2.fmQ instanceof eio && (eio2 = (eio)ehs2.fmQ).isInitialized()) {
                eio2.fhC.aDx();
            }
        }
    }

    static {
        s = !jnf.class.desiredAssertionStatus();
    }
}

