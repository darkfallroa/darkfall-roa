// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ksl
implements ndk {
    final /* synthetic */ boolean cerm;
    final /* synthetic */ int azzr;
    final /* synthetic */ cet azzs;
    final /* synthetic */ krv azzt;

    ksl(krv krv2, boolean bl, int n, cet cet2) {
        this.azzt = krv2;
        this.cerm = bl;
        this.azzr = n;
        this.azzs = cet2;
    }

    @Override
    public void observeEvent() {
        if (this.cerm) {
            this.azzt.aaa(this.azzr, this.azzs, 1);
        }
    }
}

