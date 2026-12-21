// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class imq
implements ndk {
    static final /* synthetic */ boolean aqzj;
    final /* synthetic */ iml aqzk;

    imq(iml iml2) {
        this.aqzk = iml2;
    }

    @Override
    public final void observeEvent() {
        if (!aqzj && !this.aqzk.Initialized) {
            throw new AssertionError();
        }
        this.aqzk.mtx();
    }

    static {
        aqzj = !iml.class.desiredAssertionStatus();
    }
}

