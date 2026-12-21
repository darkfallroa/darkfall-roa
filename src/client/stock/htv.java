// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class htv
implements ndk {
    static final /* synthetic */ boolean aomw;
    final /* synthetic */ htr aomx;

    htv(htr htr2) {
        this.aomx = htr2;
    }

    @Override
    public final void observeEvent() {
        if (!aomw && !this.aomx.amkw) {
            throw new AssertionError();
        }
        this.aomx.mnc();
    }

    static {
        aomw = !htr.class.desiredAssertionStatus();
    }
}

