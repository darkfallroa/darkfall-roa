// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class izu
implements ndk {
    static final /* synthetic */ boolean asxp;
    final /* synthetic */ izt asxq;

    izu(izt izt2) {
        this.asxq = izt2;
    }

    @Override
    public final void observeEvent() {
        if (!asxp && !this.asxq.Initialized) {
            throw new AssertionError();
        }
        hry hry2 = (hry)this.asxq.prk();
        if (hry2 == null) {
            return;
        }
        if (this.asxq.bave.abc(hry2)) {
            this.asxq.aaz(hry2);
        }
    }

    static {
        asxp = !izt.class.desiredAssertionStatus();
    }
}

