// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class xd
extends eqn {
    public xd(bcs bcs2) {
        super(bcs2, null, "COLORCHOOSER", 0, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byC;
        int n2 = hsj.ixV.size();
        int n3 = (n2 + 4 - 1) / 4;
        SFSize sFSize = new SFSize(kcc.kba.W * 4, kcc.kba.H * n3);
        SFSize sFSize2 = sFSize.h(fkr2.ggb.iWk.Tl.bIy());
        egc egc2 = new egc(this.Ud, (String)null, SFPoint.ZERO, sFSize2, fkr2, new et(sFSize2, sFSize2));
        gwg gwg2 = new gwg(this.Ud, (String)null, SFPoint.ZERO, sFSize);
        egc2.y(gwg2);
        return egc2;
    }
}

