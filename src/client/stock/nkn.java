// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nkn
implements ndk {
    static final /* synthetic */ boolean btyo;
    final /* synthetic */ nkm btyp;

    nkn(nkm nkm2) {
        this.btyp = nkm2;
    }

    @Override
    public final void observeEvent() {
        if (!this.btyp.ypm) {
            return;
        }
        if (!btyo && !(this.btyp.btyk.ryj() >= this.btyp.TimeStarted)) {
            throw new AssertionError();
        }
        this.btyp.pxl();
    }

    static {
        btyo = !nkm.class.desiredAssertionStatus();
    }
}

