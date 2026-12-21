// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jxt
implements ndk {
    static final /* synthetic */ boolean awdp;
    final /* synthetic */ jxr awdq;

    jxt(jxr jxr2) {
        this.awdq = jxr2;
    }

    @Override
    public final void observeEvent() {
        if (!awdp && !this.awdq.amkw) {
            throw new AssertionError();
        }
        this.awdq.osj();
    }

    static {
        awdp = !jxr.class.desiredAssertionStatus();
    }
}

