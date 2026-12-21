// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class dqu
extends hfa {
    private final iza eAg;
    private final amp eAh;
    private final iza eAi;
    private final bfc eAj;
    private final bfc eAk;
    private final bfc eAl;
    private final iza eAm;
    private final iza eAn;
    private final iza eAo;
    private final iza eAp;
    private final iza eAq;
    private final bfc eAr;
    private final bfc eAs;
    private final bfc eAt;
    private final bfc eAu;
    private final bfc eAv;
    private final bfc eAw;
    private final bfc eAx;
    private final gxf eAy;
    private final bfc eAz;
    private final acs eAA;
    private final hcz eAB = new cqm(this);
    private final hcz eAC = new cql(this);
    private final hcz eAD = new cqt(this);
    private boolean Initialized;

    public dqu(bcs bcs2, String string, SFPoint sFPoint, int n2, acs acs2) {
        this(bcs2, string, sFPoint, n2, bcs2.kEz, acs2);
    }

    private dqu(bcs bcs2, String string, SFPoint sFPoint, int n2, tu tu2, acs acs2) {
        super((hnf)bcs2, string, sFPoint, new SFSize(n2, 1000), tu2);
        this.eAA = acs2;
        int n3 = tu2.Rc.X;
        int n4 = tu2.Rc.Y;
        int n5 = 20;
        int n6 = 10;
        int n7 = n5 + n6;
        int n8 = 140;
        int n9 = this.getWidth() - (tu2.Rc.X * 2 + n8 + tu2.Rd.X);
        this.eAg = new iza(this.fvt, null, new SFPoint(n3, n4), new SFSize(n8, n5), bcs2.baf, acs2.sx(), false, 2, 100.0);
        this.c(this.eAg);
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSA.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAh = new amp(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.kER, bcs2.kEO, 200, acs2.sA());
        this.c(this.eAh);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSB.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAi = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sB(), false, 2, 0.1);
        this.c(this.eAi);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSC.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        hkf hkf2 = bcs2.gkd;
        this.eAj = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sC(), eab.eSD.h());
        this.c(this.eAj);
        n3 = tu2.Rc.X;
        this.eAk = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sD(), eab.eSE.h());
        this.c(this.eAk);
        n3 = tu2.Rc.X;
        this.eAl = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sE(), eab.eSF.h());
        this.c(this.eAl);
        n3 = tu2.Rc.X;
        this.eAm = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sF(), false, 2, 0.1);
        this.c(this.eAm);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSH.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAn = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sG(), false, 2, 0.1);
        this.c(this.eAn);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSI.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAo = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sH(), false, 2, 0.01);
        this.c(this.eAo);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSJ.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAp = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sI(), false, 2, 0.01);
        this.c(this.eAp);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSK.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAq = new iza(this.fvt, null, new SFPoint(n3, n4 += n7), new SFSize(n8, n5), bcs2.baf, acs2.sJ(), false, 2, 0.01);
        this.c(this.eAq);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eSL.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.eAr = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sK(), eab.eSM.h());
        this.c(this.eAr);
        n3 = tu2.Rc.X;
        this.eAs = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sL(), eab.eSN.h());
        this.c(this.eAs);
        n3 = tu2.Rc.X;
        this.eAt = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sM(), eab.eSO.h());
        this.c(this.eAt);
        n3 = tu2.Rc.X;
        this.eAu = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sN(), eab.eSR.h());
        this.c(this.eAu);
        n3 = tu2.Rc.X;
        this.eAv = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - bcs2.gkd.ftk.ang.W, n4 += n7), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n9, n5), bcs2.gkd, acs2.sy(), "Display FPS");
        this.c(this.eAv);
        n3 = tu2.Rc.X;
        this.eAw = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - bcs2.gkd.ftk.ang.W, n4 += n7), new SFSize(bcs2.gkd.ftk.ang.W + bcs2.gkd.inz + n9, n5), bcs2.gkd, acs2.sz(), "Display Ping");
        this.c(this.eAw);
        n3 = tu2.Rc.X;
        this.eAx = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sO(), eab.eSS.h());
        this.c(this.eAx);
        n3 = tu2.Rc.X;
        this.eAz = new bfc(this.fvt, null, new SFPoint(tu2.Rc.X + n8 - hkf2.ftk.ang.W, n4 += n7), new SFSize(hkf2.ftk.ang.W + hkf2.inz + n9, n5), hkf2, acs2.sQ(), eab.eSU.h());
        this.c(this.eAz);
        n3 = tu2.Rc.X;
        this.eAy = new gxf(this.fvt, null, new SFPoint(tu2.Rc.X, n4 += n7), new SFSize(n8, n5), ((bcs)this.fvt).baf, acs2.sP(), false);
        this.c(this.eAy);
        dck2 = new dck(this.fvt, null, new SFPoint(n3 += n8 + tu2.Rd.X, n4), new SFSize(n9, n5), bcs2.kDF, eab.eST.h());
        this.c(dck2);
        n3 = tu2.Rc.X;
        this.aJ(n2, n4 += n7);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oY();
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

    private void oY() {
    }

    private void d(boolean bl2) {
        this.eAA.sH().gO().a(bl2, this.eAB);
        this.eAA.sI().gO().a(bl2, this.eAC);
        this.eAA.sJ().gO().a(bl2, this.eAD);
    }

    static /* synthetic */ acs a(dqu dqu2) {
        return dqu2.eAA;
    }
}

