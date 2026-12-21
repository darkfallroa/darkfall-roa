// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fek
extends eqn {
    private final hbe Ou;
    private final hbe fZt;
    private final ljj[] Ue;
    private final ljj fZu;
    private final hcz Uf;
    private ljj fZv;

    public fek(bcs bcs2, String string, hbe hbe2, hbe hbe3, ljj[] ljjArray, ljj ljj2, hcz hcz2) {
        super(bcs2, null, "GENERIC_CONFIRMATION_" + string, 308, null);
        this.Ou = hbe2;
        this.fZt = hbe3;
        this.Ue = ljjArray;
        this.fZu = ljj2;
        this.Uf = hcz2;
    }

    public final ljj aOa() {
        return this.fZv;
    }

    @Override
    protected egc jT() {
        assert (!this.aGQ());
        SFSize sFSize = fek.a(this.Ud, this.Ou, this.fZt, this.Ue);
        SFPoint sFPoint = this.Ud.iqK.Se().getPointToCenter(sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, this.Ud.byE, new kfn(this.Ou), new coz(new kjb(this)), new pi(true), new kwl(this.hasAttribute(256)));
        hcl hcl2 = new hcl((hnf)this.Ud, (String)null, SFPoint.ZERO, this.Ud.kEQ, this.Ou.h(), this.fZt.h(), this.Ue, null, false, this, this.Ue[0], this.fZu, new gsu(this, egc2), this.Ud.kCZ.auO);
        egc2.y(hcl2);
        return egc2;
    }

    @Override
    protected void aC(boolean bl2) {
        if (!bl2) {
            this.Uf.w();
        }
        super.aC(bl2);
    }

    private static SFSize a(bcs bcs2, hbe hbe2, hbe hbe3, ljj[] ljjArray) {
        SFSize sFSize = hcl.a(bcs2, hbe2.h(), hbe3.h(), bcs2.kEQ, ljjArray, null, bcs2.kCZ.auO);
        sFSize = sFSize.h(bcs2.byE.ggb.iWk.Tl.bIy());
        return sFSize;
    }
}

