// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qgn
implements ndk {
    final /* synthetic */ int ceqi;
    final /* synthetic */ qgm ceqj;

    qgn(qgm qgm2, int n) {
        this.ceqj = qgm2;
        this.ceqi = n;
    }

    @Override
    public void observeEvent() {
        if (this.ceqi == this.ceqj.cept) {
            return;
        }
        this.ceqj.eil(this.ceqi);
    }
}

