// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kci
implements ndk {
    static final /* synthetic */ boolean axoh;
    final /* synthetic */ kcg axoi;

    kci(kcg kcg2) {
        this.axoi = kcg2;
    }

    @Override
    public final void observeEvent() {
        if (!axoh && this.axoi.axnx.skp()) {
            throw new AssertionError();
        }
        if (!axoh && this.axoi.alhi == null) {
            throw new AssertionError();
        }
        this.axoi.pbj();
    }

    static {
        axoh = !kcg.class.desiredAssertionStatus();
    }
}

