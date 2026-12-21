// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hts
implements ndk {
    static final /* synthetic */ boolean aomr;
    final /* synthetic */ htr aoms;

    hts(htr htr2) {
        this.aoms = htr2;
    }

    @Override
    public final void observeEvent() {
        if (!aomr && !this.aoms.amkw) {
            throw new AssertionError();
        }
        if (this.aoms.aoml != null) {
            this.aoms.mmk();
        } else {
            this.aoms.mmi();
        }
    }

    static {
        aomr = !htr.class.desiredAssertionStatus();
    }
}

