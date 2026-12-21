// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eho
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ewm fmL;

    eho(ewm ewm2) {
        this.fmL = ewm2;
    }

    @Override
    public final void w() {
        if (!s && !ewm.a(this.fmL)) {
            throw new AssertionError();
        }
        this.fmL.aJP();
    }

    static {
        s = !ewm.class.desiredAssertionStatus();
    }
}

