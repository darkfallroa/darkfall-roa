// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lpi
implements ndf {
    final /* synthetic */ lpe begu;

    lpi(lpe lpe2) {
        this.begu = lpe2;
    }

    public final void aaa(lqb lqb2) {
        lop lop2 = (lop)this.begu.befp.get(lqb2.qks());
        if (lqb2.lrj() != 0) {
            if (lqb2.lrj() == -2147024726) {
                return;
            }
            int n = 5;
            if (lqb2.lrj() == -2147024891) {
                n = 4;
            }
            return;
        }
        this.begu.befo.btqb.aah(lps.aax(this.begu.befo.btqa, lqb2.qks()));
        lop2.qjv();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqb)object);
    }
}

