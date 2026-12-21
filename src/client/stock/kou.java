// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kou
implements ndk {
    static final /* synthetic */ boolean azly;
    final /* synthetic */ koq azlz;

    kou(koq koq2) {
        this.azlz = koq2;
    }

    @Override
    public final void observeEvent() {
        if (!azly && !this.azlz.Initialized) {
            throw new AssertionError();
        }
        if (!this.azlz.mbt() || !this.azlz.mbs()) {
            this.azlz.mbr();
        }
        this.azlz.close();
    }

    static {
        azly = !koq.class.desiredAssertionStatus();
    }
}

