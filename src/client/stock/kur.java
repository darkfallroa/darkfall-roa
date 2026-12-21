// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kur
implements ndk {
    static final /* synthetic */ boolean bahh;
    final /* synthetic */ kup bahi;

    kur(kup kup2) {
        this.bahi = kup2;
    }

    @Override
    public final void observeEvent() {
        if (!bahh && !this.bahi.Initialized) {
            throw new AssertionError();
        }
        this.bahi.aaa(this.bahi.bagl[1]);
    }

    static {
        bahh = !kup.class.desiredAssertionStatus();
    }
}

