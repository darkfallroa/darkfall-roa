// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kus
implements ndk {
    static final /* synthetic */ boolean bahj;
    final /* synthetic */ kup bahk;

    kus(kup kup2) {
        this.bahk = kup2;
    }

    @Override
    public final void observeEvent() {
        if (!bahj && !this.bahk.Initialized) {
            throw new AssertionError();
        }
        this.bahk.aaa(this.bahk.bagl[2]);
    }

    static {
        bahj = !kup.class.desiredAssertionStatus();
    }
}

