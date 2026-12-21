// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hzq
implements ndk {
    static final /* synthetic */ boolean aphc;
    final /* synthetic */ hzl aphd;

    hzq(hzl hzl2) {
        this.aphd = hzl2;
    }

    @Override
    public final void observeEvent() {
        if (!aphc && !this.aphd.Initialized) {
            throw new AssertionError();
        }
        hsc hsc2 = this.aphd.mtw();
        if (hsc2 == null) {
            return;
        }
        this.aphd.aai(hsc2);
    }

    static {
        aphc = !hzl.class.desiredAssertionStatus();
    }
}

