// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kot
implements ndk {
    static final /* synthetic */ boolean azlw;
    final /* synthetic */ koq azlx;

    kot(koq koq2) {
        this.azlx = koq2;
    }

    @Override
    public final void observeEvent() {
        if (!azlw && !this.azlx.Initialized) {
            throw new AssertionError();
        }
        this.azlx.mbq();
    }

    static {
        azlw = !koq.class.desiredAssertionStatus();
    }
}

