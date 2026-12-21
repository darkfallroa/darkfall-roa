// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class htu
implements ndk {
    static final /* synthetic */ boolean aomu;
    final /* synthetic */ htr aomv;

    htu(htr htr2) {
        this.aomv = htr2;
    }

    @Override
    public final void observeEvent() {
        if (!aomu && !this.aomv.amkw) {
            throw new AssertionError();
        }
        this.aomv.mne();
    }

    static {
        aomu = !htr.class.desiredAssertionStatus();
    }
}

