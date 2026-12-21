// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gpw
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eis fBw;

    gpw(eis eis2) {
        this.fBw = eis2;
    }

    @Override
    public final void w() {
        if (!s && !eis.d(this.fBw)) {
            throw new AssertionError();
        }
        eis.h(this.fBw);
    }

    static {
        s = !eis.class.desiredAssertionStatus();
    }
}

