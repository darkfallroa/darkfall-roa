// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihz
implements ndk {
    static final /* synthetic */ boolean aqjb;
    final /* synthetic */ ihv aqjc;

    ihz(ihv ihv2) {
        this.aqjc = ihv2;
    }

    @Override
    public final void observeEvent() {
        if (!aqjb && !this.aqjc.Initialized) {
            throw new AssertionError();
        }
        if (this.aqjc.axfv.ozx() != null) {
            this.aqjc.axfv.ozs();
        }
        this.aqjc.aqiv.slb().aaa(false, this.aqjc.aqiu);
        this.aqjc.aqiv = null;
    }

    static {
        aqjb = !ihv.class.desiredAssertionStatus();
    }
}

