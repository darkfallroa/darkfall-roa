// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class dxf
extends eqn {
    public final baz eJv;

    public dxf(bcs bcs2, baz baz2) {
        super(bcs2, null, baz2.buq, 286, baz2.buw);
        this.eJv = baz2;
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        SFSize sFSize = this.eJv.bus;
        SFPoint sFPoint = this.Ud.e(this.eJv.bur, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.keh, this.Ud.byg.kei), new kfn(this.eJv.but), new coz(new kjb(this)), new pi(true), new kwl(this.hasAttribute(256)));
        ijt ijt2 = new ijt(this.Ud, null, SFPoint.ZERO, SFSize.llm, this.eJv.buu, this.eJv.buv);
        egc2.y(ijt2);
        return egc2;
    }
}

