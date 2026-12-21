// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eth
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bax fAp;

    eth(bax bax2) {
        this.fAp = bax2;
    }

    @Override
    public final void w() {
        if (!s && !bax.a(this.fAp)) {
            throw new AssertionError();
        }
        bax.a(this.fAp, false);
        bax.b(this.fAp, false);
    }

    static {
        s = !bax.class.desiredAssertionStatus();
    }
}

