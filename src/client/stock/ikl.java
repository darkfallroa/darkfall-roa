// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ikl
implements ndk {
    static final /* synthetic */ boolean aqrg;
    final /* synthetic */ ikk aqrh;

    ikl(ikk ikk2) {
        this.aqrh = ikk2;
    }

    @Override
    public final void observeEvent() {
        if (!aqrg && !this.aqrh.Initialized) {
            throw new AssertionError();
        }
    }

    static {
        aqrg = !ikk.class.desiredAssertionStatus();
    }
}

