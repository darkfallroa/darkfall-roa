// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ild
implements ndk {
    static final /* synthetic */ boolean aqtw;
    final /* synthetic */ ila aqtx;

    ild(ila ila2) {
        this.aqtx = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqtw && !this.aqtx.Initialized) {
            throw new AssertionError();
        }
        this.aqtx.ncj();
    }

    static {
        aqtw = !ila.class.desiredAssertionStatus();
    }
}

