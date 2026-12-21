// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kke
implements ndk {
    static final /* synthetic */ boolean ayvh;
    final /* synthetic */ kkd ayvi;

    kke(kkd kkd2) {
        this.ayvi = kkd2;
    }

    @Override
    public final void observeEvent() {
        if (!ayvh && !this.ayvi.Initialized) {
            throw new AssertionError();
        }
        this.ayvi.nii();
    }

    static {
        ayvh = !kkd.class.desiredAssertionStatus();
    }
}

