// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hod
implements ndk {
    static final /* synthetic */ boolean amcv;
    final /* synthetic */ hob amcw;

    hod(hob hob2) {
        this.amcw = hob2;
    }

    @Override
    public final void observeEvent() {
        if (!amcv && !this.amcw.Initialized) {
            throw new AssertionError();
        }
        this.amcw.psm();
    }

    static {
        amcv = !hob.class.desiredAssertionStatus();
    }
}

