// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ike
implements ndk {
    static final /* synthetic */ boolean aqqc;
    final /* synthetic */ ijx aqqd;

    ike(ijx ijx2) {
        this.aqqd = ijx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqqc && !this.aqqd.Initialized) {
            throw new AssertionError();
        }
        this.aqqd.mtx();
    }

    static {
        aqqc = !ijx.class.desiredAssertionStatus();
    }
}

