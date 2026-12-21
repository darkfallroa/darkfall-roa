// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gyj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lfp hNB;

    gyj(lfp lfp2) {
        this.hNB = lfp2;
    }

    @Override
    public final void w() {
        if (!s && !lfp.a(this.hNB).isStarted()) {
            throw new AssertionError();
        }
        this.hNB.uq();
        double d2 = lfp.a(this.hNB).atZ();
        if (d2 > lfp.b(this.hNB)) {
            this.hNB.stop();
            this.hNB.clg();
        }
    }

    static {
        s = !lfp.class.desiredAssertionStatus();
    }
}

