// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class lrd
extends eqn {
    public lrd(bcs bcs2) {
        super(bcs2, null, "PLAYERSTATS", 276, fti.gSH);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byE;
        SFSize sFSize = this.Ud.byg.kex.ang;
        sFSize = sFSize.h(fkr2.ggb.iWk.Tl.bIy());
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgC, sFSize);
        kjb kjb2 = new kjb(this);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new kfn(eab.eYu), new coz(kjb2), new pi(true), new kwl(this.hasAttribute(256)));
        iss iss2 = new iss(this.Ud, (String)null, SFPoint.ZERO, this.Ud.byg.kex.ang);
        egc2.y(iss2);
        return egc2;
    }
}

