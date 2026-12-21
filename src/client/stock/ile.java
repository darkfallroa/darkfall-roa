// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ile
implements ndk {
    static final /* synthetic */ boolean aqty;
    final /* synthetic */ ila aqtz;

    ile(ila ila2) {
        this.aqtz = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqty && !this.aqtz.Initialized) {
            throw new AssertionError();
        }
        this.aqtz.nco();
        this.aqtz.lzz();
    }

    static {
        aqty = !ila.class.desiredAssertionStatus();
    }
}

