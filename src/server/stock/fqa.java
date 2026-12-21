// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class fqa
extends eqn {
    public fqa(bcs bcs2) {
        super(bcs2, null, "INSPECTOR", 284, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        SFSize sFSize = this.Ud.byg.kcf;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgB, sFSize);
        kjb kjb2 = new kjb(this);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.kcg, this.Ud.byg.kch), new kfn(new lns("Inspector")), new coz(kjb2), new pi(true), new kwl(this.hasAttribute(256)));
        chm chm2 = new chm(this.Ud.kEy, this.Ud.Tq, this.Ud.kEN, this.Ud.kDZ, this.Ud.kCZ.aun, this.Ud.kCZ.arq, 16, this.Ud.kDk, this.Ud.kDk, this.Ud.dEB, this.Ud.kCZ.arq, this.Ud.dED, this.Ud.dEE, 250, 170, 150, 600);
        sFSize = sFSize.i(fkr2.ggb.iWk.Tl.bIy());
        cez cez2 = new cez(this.Ud, null, SFPoint.ZERO, sFSize, chm2, kjb2, this.Ud.cN().aHL.iIJ);
        egc2.y(cez2);
        return egc2;
    }
}

