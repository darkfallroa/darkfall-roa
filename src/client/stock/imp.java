// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class imp
implements ndk {
    static final /* synthetic */ boolean aqzh;
    final /* synthetic */ iml aqzi;

    imp(iml iml2) {
        this.aqzi = iml2;
    }

    @Override
    public final void observeEvent() {
        if (!aqzh && !this.aqzi.Initialized) {
            throw new AssertionError();
        }
        this.aqzi.nbn();
        this.aqzi.mrg();
        this.aqzi.mtx();
    }

    static {
        aqzh = !iml.class.desiredAssertionStatus();
    }
}

