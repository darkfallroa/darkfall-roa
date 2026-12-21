// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hid
implements ndk {
    static final /* synthetic */ boolean alby;
    final /* synthetic */ hib albz;

    hid(hib hib2) {
        this.albz = hib2;
    }

    @Override
    public final void observeEvent() {
        if (!alby && !this.albz.Initialized) {
            throw new AssertionError();
        }
        this.albz.albd = null;
    }

    static {
        alby = !hib.class.desiredAssertionStatus();
    }
}

