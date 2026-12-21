// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnr
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jrv jLp;

    jnr(jrv jrv2) {
        this.jLp = jrv2;
    }

    public void a(afj afj2) {
        if (!s && jrv.a(this.jLp) != null) {
            throw new AssertionError();
        }
        jrv.a(this.jLp, afj2.apb);
        jrv.b(this.jLp).aKM();
    }

    static {
        s = !jrv.class.desiredAssertionStatus();
    }
}

