// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iuz
implements ndk {
    static final /* synthetic */ boolean asfj;
    final /* synthetic */ iuy asfk;

    iuz(iuy iuy2) {
        this.asfk = iuy2;
    }

    @Override
    public final void observeEvent() {
        if (!asfj && !this.asfk.Initialized) {
            throw new AssertionError();
        }
        this.asfk.nng();
    }

    static {
        asfj = !iuy.class.desiredAssertionStatus();
    }
}

