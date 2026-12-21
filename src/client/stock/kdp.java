// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdp
implements ndk {
    static final /* synthetic */ boolean axsv;
    final /* synthetic */ kdn axsw;

    kdp(kdn kdn2) {
        this.axsw = kdn2;
    }

    @Override
    public final void observeEvent() {
        if (!axsv && !this.axsw.Initialized) {
            throw new AssertionError();
        }
        if (!this.axsw.axrn) {
            this.axsw.axrl = this.axsw.axsk.pvj().mvl();
        }
    }

    static {
        axsv = !kdn.class.desiredAssertionStatus();
    }
}

