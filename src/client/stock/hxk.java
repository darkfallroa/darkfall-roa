// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hxk
implements ndk {
    static final /* synthetic */ boolean apag;
    final /* synthetic */ hxi apah;

    hxk(hxi hxi2) {
        this.apah = hxi2;
    }

    @Override
    public final void observeEvent() {
        if (!apag && !this.apah.Initialized) {
            throw new AssertionError();
        }
        this.apah.mqt();
    }

    static {
        apag = !hxi.class.desiredAssertionStatus();
    }
}

