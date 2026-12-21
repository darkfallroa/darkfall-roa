// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class gca
extends eqn {
    public gca(bcs bcs2) {
        super(bcs2, null, "OPTIONS_DEBUG", 286, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        kjb kjb2 = new kjb(this);
        SFSize sFSize = this.Ud.byg.khu;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kht, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.khv, this.Ud.byg.khw), new kfn(eab.eSn), new coz(kjb2), new pi(true), new kwl(this.hasAttribute(256)));
        kzw kzw2 = new kzw((hnf)this.Ud, (String)null, SFPoint.ZERO, egc2.bWC(), this.Ud.kEA, true, true, true, true, (hcz)kjb2, eab.eVJ.h());
        egc2.y(kzw2);
        hmy hmy2 = new hmy(kzw2, this.Ud.cN().aHE, false);
        kzw2.a(hmy2);
        String string = null;
        this.Ud.byg.getClass();
        hfd hfd2 = new hfd(this.Ud, string, SFPoint.ZERO, 364, (kqn)hmy2.bsD());
        kzw2.a(hfd2);
        return egc2;
    }
}

