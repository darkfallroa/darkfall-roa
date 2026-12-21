// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ifl
implements ndk {
    static final /* synthetic */ boolean apzj;
    final /* synthetic */ ifj apzk;

    ifl(ifj ifj2) {
        this.apzk = ifj2;
    }

    @Override
    public final void observeEvent() {
        if (!apzj && !this.apzk.Initialized) {
            throw new AssertionError();
        }
        this.apzk.psm();
    }

    static {
        apzj = !ifj.class.desiredAssertionStatus();
    }
}

