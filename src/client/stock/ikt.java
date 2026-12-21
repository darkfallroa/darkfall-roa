// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ikt
implements ndk {
    private final iku aqrt;
    static final /* synthetic */ boolean aqru;
    final /* synthetic */ ikk aqrv;

    public ikt(ikk ikk2, iku iku2) {
        this.aqrv = ikk2;
        this.aqrt = iku2;
    }

    @Override
    public final void observeEvent() {
        if (!aqru && !this.aqrv.Initialized) {
            throw new AssertionError();
        }
        hsc hsc2 = this.aqrv.mtw();
        if (hsc2 == null) {
            this.aqrv.bay(nfb.brbg.fjh());
            return;
        }
        this.aqrv.aqqw = this.aqrt;
        this.aqrv.aak(hsc2);
    }

    static {
        aqru = !ikk.class.desiredAssertionStatus();
    }
}

