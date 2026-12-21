// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hrg
implements ndk {
    static final /* synthetic */ boolean anzy;
    final /* synthetic */ hrf anzz;

    hrg(hrf hrf2) {
        this.anzz = hrf2;
    }

    @Override
    public final void observeEvent() {
        if (!anzy && !this.anzz.Initialized) {
            throw new AssertionError();
        }
        this.anzz.mhj();
    }

    static {
        anzy = !hrf.class.desiredAssertionStatus();
    }
}

