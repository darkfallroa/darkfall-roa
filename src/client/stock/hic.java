// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hic
implements ndk {
    static final /* synthetic */ boolean albw;
    final /* synthetic */ hib albx;

    hic(hib hib2) {
        this.albx = hib2;
    }

    @Override
    public final void observeEvent() {
        if (!albw && !this.albx.Initialized) {
            throw new AssertionError();
        }
    }

    static {
        albw = !hib.class.desiredAssertionStatus();
    }
}

