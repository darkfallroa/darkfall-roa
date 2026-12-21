// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cts
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ayc dZN;

    cts(ayc ayc2) {
        this.dZN = ayc2;
    }

    @Override
    public final void w() {
        if (!s && !ayc.a(this.dZN)) {
            throw new AssertionError();
        }
        ayc.e(this.dZN);
    }

    static {
        s = !ayc.class.desiredAssertionStatus();
    }
}

