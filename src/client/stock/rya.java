// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rya
implements ndk {
    final /* synthetic */ ryc ctdb;
    final /* synthetic */ int ctdc;
    final /* synthetic */ rxy ctdd;

    rya(rxy rxy2, ryc ryc2, int n) {
        this.ctdd = rxy2;
        this.ctdb = ryc2;
        this.ctdc = n;
    }

    @Override
    public final void observeEvent() {
        Object object = this.ctdb.ctde;
        this.ctdd.afl(object);
        if (this.ctdb.ctdk != null) {
            this.ctdb.ctdk.aag(object, this.ctdc);
        }
    }
}

