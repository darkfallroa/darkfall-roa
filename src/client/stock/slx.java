// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class slx
implements ndk {
    static final /* synthetic */ boolean cwzs;
    final /* synthetic */ int cwzt;
    final /* synthetic */ kup cwzu;

    slx(kup kup2, int n) {
        this.cwzu = kup2;
        this.cwzt = n;
    }

    @Override
    public final void observeEvent() {
        if (!cwzs && !this.cwzu.Initialized) {
            throw new AssertionError();
        }
        this.cwzu.aaa(this.cwzu.bagl[this.cwzt]);
    }

    static {
        cwzs = !kup.class.desiredAssertionStatus();
    }
}

