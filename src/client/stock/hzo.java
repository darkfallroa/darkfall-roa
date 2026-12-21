// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hzo
implements ndk {
    static final /* synthetic */ boolean apgz;
    final /* synthetic */ hzl apha;

    hzo(hzl hzl2) {
        this.apha = hzl2;
    }

    @Override
    public final void observeEvent() {
        if (!apgz && !this.apha.Initialized) {
            throw new AssertionError();
        }
        this.apha.mtx();
    }

    static {
        apgz = !hzl.class.desiredAssertionStatus();
    }
}

