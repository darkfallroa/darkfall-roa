// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eta
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bax fAp;

    eta(bax bax2) {
        this.fAp = bax2;
    }

    @Override
    public final void w() {
        if (!s && !bax.a(this.fAp)) {
            throw new AssertionError();
        }
        if (!bax.b(this.fAp)) {
            bax.a(this.fAp, bax.c(this.fAp).Uy().Dq());
        }
    }

    static {
        s = !bax.class.desiredAssertionStatus();
    }
}

