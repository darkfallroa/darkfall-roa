// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class eba
extends eqn {
    private final hcz cQu = new arz(this);

    public eba(bcs bcs2) {
        super(bcs2, null, "CRAFTING", 372, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byE;
        egc egc2 = new egc(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, fkr2, new kfn(eab.eUI), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        aut aut2 = new aut(this.Ud, (String)null, SFPoint.ZERO, this.Ud.bAx.bXl(), this.Ud.bAx.Iu());
        egc2.y(aut2);
        SFSize sFSize = aut2.getSize();
        sFSize = sFSize.h(egc2.aBW().ggb.iWk.Tl.bIy());
        egc2.e(sFSize);
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgF, sFSize);
        egc2.x(sFPoint);
        return egc2;
    }

    static /* synthetic */ bcs a(eba eba2) {
        return eba2.Ud;
    }
}

