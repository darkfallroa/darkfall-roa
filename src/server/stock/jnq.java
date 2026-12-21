// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnq
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jrv jLp;

    jnq(jrv jrv2) {
        this.jLp = jrv2;
    }

    public void a(hzm hzm2) {
        if (!s && !kax.bz(hzm2)) {
            throw new AssertionError();
        }
        if (!s && jrv.a(this.jLp) == null) {
            throw new AssertionError();
        }
        jrv.a(this.jLp, null);
        jrv.b(this.jLp).aKM();
    }

    static {
        s = !jrv.class.desiredAssertionStatus();
    }
}

