// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ksf
implements ndk {
    final /* synthetic */ leg cerl;
    final /* synthetic */ int azzd;
    final /* synthetic */ krv azze;

    ksf(krv krv2, leg leg2, int n) {
        this.azze = krv2;
        this.cerl = leg2;
        this.azzd = n;
    }

    @Override
    public void observeEvent() {
        if (this.azze.azuh != null) {
            int n = (int)this.cerl.pvh().oub();
            this.azze.azuh.ahh(this.azzd, n);
        }
    }
}

