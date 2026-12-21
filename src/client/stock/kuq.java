// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kuq
implements ndk {
    static final /* synthetic */ boolean bahf;
    final /* synthetic */ kup bahg;

    kuq(kup kup2) {
        this.bahg = kup2;
    }

    @Override
    public final void observeEvent() {
        if (!bahf && !this.bahg.Initialized) {
            throw new AssertionError();
        }
        this.bahg.aaa(this.bahg.bagl[0]);
    }

    static {
        bahf = !kup.class.desiredAssertionStatus();
    }
}

