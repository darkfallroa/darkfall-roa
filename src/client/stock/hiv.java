// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hiv
implements ndk {
    static final /* synthetic */ boolean alfz;
    final /* synthetic */ hiq alga;

    hiv(hiq hiq2) {
        this.alga = hiq2;
    }

    @Override
    public final void observeEvent() {
        if (!alfz && !this.alga.Initialized) {
            throw new AssertionError();
        }
        boolean bl = this.alga.owp();
        if (bl) {
            this.alga.alfk.owt();
        }
    }

    static {
        alfz = !hiq.class.desiredAssertionStatus();
    }
}

