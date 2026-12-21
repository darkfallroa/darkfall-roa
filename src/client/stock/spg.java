// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class spg
implements hgd {
    final /* synthetic */ ovg cysy;

    spg(ovg ovg2) {
        this.cysy = ovg2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        mtv mtv2 = (mtv)sFResponseBase;
        for (int i = 0; i < mtv2.rpy().length; ++i) {
            int n = mtv2.rpy()[i];
            if (n >= 2000) {
                n -= 2000;
            }
            if (n >= 1000) {
                n -= 1000;
            }
            this.cysy.byvv.add(n);
        }
        --this.cysy.bywa;
        if (this.cysy.bywa == 0) {
            this.cysy.byvf.updateUI();
        }
    }
}

