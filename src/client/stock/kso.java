// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kso
implements ndk {
    final /* synthetic */ boolean cerq;
    final /* synthetic */ int cerr;
    final /* synthetic */ boolean cers;
    final /* synthetic */ krv cert;

    kso(krv krv2, boolean bl, int n, boolean bl2) {
        this.cert = krv2;
        this.cerq = bl;
        this.cerr = n;
        this.cers = bl2;
    }

    @Override
    public void observeEvent() {
        if (this.cerq && this.cert.azuh != null) {
            this.cert.azuh.abf(this.cerr, !this.cers);
        }
    }
}

