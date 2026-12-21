// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lqd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ixe lqV;

    lqd(ixe ixe2) {
        this.lqV = ixe2;
    }

    @Override
    public final void w() {
        if (!s && !ixe.a(this.lqV)) {
            throw new AssertionError();
        }
        if (ixe.b(this.lqV).isStarted()) {
            ixe.b(this.lqV).stop();
        }
        if (ixe.d(this.lqV).isStarted()) {
            ixe.d(this.lqV).stop();
        }
        double d2 = this.lqV.fvt.JP.auk();
        ixe.a(this.lqV, this.lqV.jkT.coI() - d2);
        if (ixe.e(this.lqV) > 0.0) {
            ixe.d(this.lqV).aM(ixe.e(this.lqV));
        }
    }

    static {
        s = !ixe.class.desiredAssertionStatus();
    }
}

