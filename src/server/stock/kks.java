// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class kks
extends eqn {
    private static final boolean kzg = false;

    public kks(bcs bcs2) {
        super(bcs2, null, "MAIN_MENU", 277, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byE;
        bol bol2 = new bol(this.Ud, null, SFPoint.ZERO);
        SFSize sFSize = bol2.getSize().h(fkr2.ggb.iWk.Tl.bIy());
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgf, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new kfn(eab.eUu), new pi(true), new kwl(this.hasAttribute(256)));
        egc2.y(bol2);
        egc2.aBU();
        return egc2;
    }
}

