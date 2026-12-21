// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bwl
extends hfa {
    private final gyt dby;
    private final iza dbz;
    private final iza dbA;
    private final bfc dbB;
    private final iza dbC;
    private final bfc dbD;
    private final iza dbE;
    private final iza dbF;
    private final iza dbG;
    private final hcz dbH = new bwj(this);
    private final hcz dbI = new bwh(this);
    private final hcz dbJ = new bwf(this);
    private boolean Initialized;

    public bwl(bcs bcs2, String string, SFPoint sFPoint, int n2, gyt gyt2) {
        this(bcs2, string, sFPoint, n2, bcs2.kEz, gyt2);
    }

    private bwl(bcs bcs2, String string, SFPoint sFPoint, int n2, tu tu2, gyt gyt2) {
        super((hnf)bcs2, string, sFPoint, new SFSize(n2, 1000), tu2);
        this.dby = gyt2;
        int n3 = 20;
        int n4 = 10;
        int n5 = 140;
        int n6 = this.getWidth() - (tu2.Rc.X * 2 + n5 + tu2.Rd.X);
        int n7 = tu2.Rc.X;
        int n8 = tu2.Rc.Y;
        this.dbz = new iza(this.fvt, null, new SFPoint(n7, n8), new SFSize(n5, n3), this.cM().baf, gyt2.blU(), false, 5, 1.0E-5);
        this.c(this.dbz);
        dck dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSr.h());
        this.c(dck2);
        n7 = tu2.Rc.X;
        this.dbA = new iza(this.fvt, null, new SFPoint(n7, n8 += n3 + n4), new SFSize(n5, n3), this.cM().baf, gyt2.blV(), false, 5, 1.0E-5);
        this.c(this.dbA);
        dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSs.h());
        this.c(dck2);
        n7 = tu2.Rc.X;
        hkf hkf2 = this.cM().gkd;
        this.dbB = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n5 - hkf2.ftk.ang.W, n8 += n3 + n4), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n6, n3), hkf2, gyt2.blX(), eab.eSt.h());
        this.c(this.dbB);
        n7 += n5 + tu2.Rd.X;
        n7 = tu2.Rc.X;
        this.dbC = new iza(this.fvt, null, new SFPoint(n7, n8 += n3 + n4), new SFSize(n5, n3), this.cM().baf, gyt2.blY(), false, 5, 1.0E-5);
        this.c(this.dbC);
        dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSu.h());
        this.c(dck2);
        n7 = tu2.Rc.X;
        this.dbD = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n5 - hkf2.ftk.ang.W, n8 += n3 + n4), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n6, n3), hkf2, gyt2.blW(), eab.eSv.h());
        this.c(this.dbD);
        n7 = tu2.Rc.X;
        this.dbE = new iza(this.fvt, null, new SFPoint(n7, n8 += n3 + n4), new SFSize(n5, n3), this.cM().baf, gyt2.blZ(), false, 5, 1.0E-5);
        this.c(this.dbE);
        dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSw.h());
        this.c(dck2);
        n7 = tu2.Rc.X;
        this.dbF = new iza(this.fvt, null, new SFPoint(n7, n8 += n3 + n4), new SFSize(n5, n3), this.cM().baf, gyt2.bma(), false, 5, 1.0E-5);
        this.c(this.dbF);
        dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSx.h());
        this.c(dck2);
        n7 = tu2.Rc.X;
        this.dbG = new iza(this.fvt, null, new SFPoint(n7, n8 += n3 + n4), new SFSize(n5, n3), this.cM().baf, gyt2.bmb(), false, 5, 1.0E-5);
        this.c(this.dbG);
        dck2 = new dck(this.fvt, null, new SFPoint(n7 += n5 + tu2.Rd.X, n8), new SFSize(n6, n3), this.cM().kDF, eab.eSy.h());
        this.c(dck2);
        this.aJ(n2, (n8 += n3) + tu2.Rc.Y);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        super.nh();
        this.oY();
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    protected void oY() {
    }

    private void d(boolean bl2) {
        this.dby.blU().gO().a(bl2, this.dbH);
        this.dby.blZ().gO().a(bl2, this.dbI);
        this.dby.bma().gO().a(bl2, this.dbJ);
    }

    static /* synthetic */ gyt a(bwl bwl2) {
        return bwl2.dby;
    }
}

