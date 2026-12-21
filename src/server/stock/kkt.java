// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kkt
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ecp kyY;

    kkt(ecp ecp2) {
        this.kyY = ecp2;
    }

    @Override
    public final void w() {
        if (!s && !ecp.a(this.kyY)) {
            throw new AssertionError();
        }
        ecp.a(this.kyY, false);
        ecp.b(this.kyY, false);
    }

    static {
        s = !ecp.class.desiredAssertionStatus();
    }
}

