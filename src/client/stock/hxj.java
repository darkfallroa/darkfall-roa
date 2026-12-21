// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hxj
implements ndk {
    static final /* synthetic */ boolean apae;
    final /* synthetic */ hxi apaf;

    hxj(hxi hxi2) {
        this.apaf = hxi2;
    }

    @Override
    public final void observeEvent() {
        if (!apae && !this.apaf.Initialized) {
            throw new AssertionError();
        }
        this.apaf.close();
    }

    static {
        apae = !hxi.class.desiredAssertionStatus();
    }
}

