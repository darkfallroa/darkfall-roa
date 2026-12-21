// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class gjh
implements jlq {
    final /* synthetic */ bnn aCG;

    gjh(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        gkc gkc2 = (gkc)sFResponseBase;
        for (int i2 = 0; i2 < gkc2.bfe().length; ++i2) {
            int n2 = gkc2.bfe()[i2];
            if (n2 >= 2000) {
                n2 -= 2000;
            }
            if (n2 >= 1000) {
                n2 -= 1000;
            }
            bnn.f(this.aCG).add(n2);
        }
        --this.aCG.cGR;
        if (this.aCG.cGR == 0) {
            bnn.j(this.aCG).updateUI();
        }
    }
}

