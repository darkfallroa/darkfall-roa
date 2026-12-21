// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sdb
implements ndk {
    final /* synthetic */ int cupn;
    final /* synthetic */ boolean cupo;
    final /* synthetic */ qyy cupp;

    sdb(qyy qyy2, int n, boolean bl) {
        this.cupp = qyy2;
        this.cupn = n;
        this.cupo = bl;
    }

    @Override
    public final void observeEvent() {
        if (this.cupn == qyy.abl(this.cupp.ckbo.mfz()) == this.cupo) {
            this.cupp.fpd(this.cupn);
        }
    }
}

