// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdo
implements ndk {
    static final /* synthetic */ boolean axst;
    final /* synthetic */ kdn axsu;

    kdo(kdn kdn2) {
        this.axsu = kdn2;
    }

    @Override
    public final void observeEvent() {
        if (!axst && !this.axsu.Initialized) {
            throw new AssertionError();
        }
        this.axsu.bal(false);
        this.axsu.Initialized = false;
    }

    static {
        axst = !kdn.class.desiredAssertionStatus();
    }
}

