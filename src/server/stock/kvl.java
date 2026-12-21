// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kvl
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jwv kLr;

    kvl(jwv jwv2) {
        this.kLr = jwv2;
    }

    @Override
    public final void w() {
        if (!s && !jwv.a(this.kLr)) {
            throw new AssertionError();
        }
        if (!s && jwv.b(this.kLr) == null) {
            throw new AssertionError();
        }
        jwv.a(this.kLr, false);
        jwv.a(this.kLr, null);
    }

    static {
        s = !jwv.class.desiredAssertionStatus();
    }
}

