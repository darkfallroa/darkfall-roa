// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qmh
implements ndf {
    final /* synthetic */ jyy cftr;

    qmh(jyy jyy2) {
        this.cftr = jyy2;
    }

    public void aad(ewx ewx2) {
        if (ewx2.agn == 0 && this.cftr.awhc != null) {
            this.cftr.awhc.observeEvent();
        }
        this.cftr.mfp();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((ewx)object);
    }
}

