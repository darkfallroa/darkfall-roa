// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kwi
implements ndk {
    static final /* synthetic */ boolean banv;
    final /* synthetic */ kwh banw;

    kwi(kwh kwh2) {
        this.banw = kwh2;
    }

    @Override
    public final void observeEvent() {
        if (!banv && !this.banw.Initialized) {
            throw new AssertionError();
        }
        this.banw.pqb();
    }

    static {
        banv = !kwh.class.desiredAssertionStatus();
    }
}

