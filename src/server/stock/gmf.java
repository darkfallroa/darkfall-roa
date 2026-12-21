// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class gmf
extends eqn {
    public gmf(bcs bcs2) {
        super(bcs2, null, "OPTIONS_BINDINGS", 286, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        kjb kjb2 = new kjb(this);
        SFSize sFSize = this.Ud.byg.kgR;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgQ, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.kgS, this.Ud.byg.kgT), new kfn(eab.eSj), new coz(kjb2), new pi(true), new kwl(this.hasAttribute(256)));
        btg btg2 = new btg(this.Ud, (String)null, egc2.bWB(), egc2.bWC(), this.Ud.bAv, kjb2);
        egc2.y(btg2);
        return egc2;
    }
}

