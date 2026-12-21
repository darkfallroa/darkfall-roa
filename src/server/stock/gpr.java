// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gpr
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eis fBw;

    gpr(eis eis2) {
        this.fBw = eis2;
    }

    @Override
    public final void w() {
        if (!s && !eis.d(this.fBw)) {
            throw new AssertionError();
        }
        if (eis.e(this.fBw) != null) {
            this.fBw.aDw();
        } else {
            this.fBw.aDv();
        }
    }

    static {
        s = !eis.class.desiredAssertionStatus();
    }
}

