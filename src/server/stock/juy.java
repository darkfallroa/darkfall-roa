// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class juy
extends eqn {
    public juy(bcs bcs2) {
        super(bcs2, null, "OPTIONS_INPUT", 286, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        kjb kjb2 = new kjb(this);
        SFSize sFSize = this.Ud.byg.kgV;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgU, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.kgW, this.Ud.byg.kgX), new kfn(eab.eSi), new coz(kjb2), new pi(true), new kwl(this.hasAttribute(256)));
        kzw kzw2 = new kzw((hnf)this.Ud, (String)null, SFPoint.ZERO, egc2.bWC(), this.Ud.kEA, true, true, true, true, (hcz)kjb2, eab.eVF.h());
        egc2.y(kzw2);
        hmy hmy2 = new hmy(kzw2, this.Ud.bAu, false);
        kzw2.a(hmy2);
        String string = null;
        this.Ud.byg.getClass();
        bwl bwl2 = new bwl(this.Ud, string, SFPoint.ZERO, 396, (gyt)hmy2.bsD());
        kzw2.a(bwl2);
        return egc2;
    }
}

