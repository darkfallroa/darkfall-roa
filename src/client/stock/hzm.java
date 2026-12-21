// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hzm
implements ndk {
    static final /* synthetic */ boolean apgw;
    final /* synthetic */ hzl apgx;

    hzm(hzl hzl2) {
        this.apgx = hzl2;
    }

    @Override
    public final void observeEvent() {
        if (!apgw && !this.apgx.Initialized) {
            throw new AssertionError();
        }
        hsc hsc2 = this.apgx.mtw();
        if (hsc2 == null) {
            return;
        }
        this.apgx.aai(hsc2);
    }

    static {
        apgw = !hzl.class.desiredAssertionStatus();
    }
}

