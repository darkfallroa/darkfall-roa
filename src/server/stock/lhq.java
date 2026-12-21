// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class lhq
extends eqn {
    public lhq(bcs bcs2) {
        super(bcs2, null, "VITALSTATS", 311, fti.gSL);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = lhq.q(this.Ud);
        SFSize sFSize = this.Ud.byg.kek.ang;
        sFSize = sFSize.h(lhq.q((bcs)this.Ud).ggb.iWk.Tl.bIy());
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgt, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new pi(true), new ahq(true), new kwl(this.hasAttribute(256)));
        bcn bcn2 = new bcn(this.Ud, (String)null, SFPoint.ZERO, this.Ud.byg.kek.ang);
        egc2.y(bcn2);
        return egc2;
    }

    private static fkr q(bcs bcs2) {
        return bcs2.byC;
    }
}

