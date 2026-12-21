// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hsr
extends hfa {
    private static final SFSize boY = new SFSize(0, 4);
    private static final int boZ = 450;
    private static final ljj bbT = new ljj(eab.eRi);
    private static final ljj bbU = new ljj(eab.eRj, true);
    private final ArrayList iys = new ArrayList();
    private final ArrayList iyt = new ArrayList();
    private final SFGUID dri;
    private final ids on;
    private final gh iyu;
    private final att bpd;
    private final boolean iyv = true;
    private final hcz drm = new hpo(this);
    private final hcz drj = new hpq(this);
    private final hcz iyw = new hpp(this);
    private final hcz Wg = new hps(this);
    private final hcz bpi = new hpr(this);
    private final hcz bpj = new hpv(this);
    private final hcz bpk = new hpw(this);
    private final hcz ox = new hpx(this);
    private boolean Initialized;
    private kca drn;
    private final cvv oz;
    private final gto hJM;
    private final aqn iyx;
    private final ge bbj = new ge();
    private py bjP;

    private static tu b(bcs bcs2) {
        return new tu(bcs2.bzq, SFPoint.ZERO, SFPoint.ZERO, SFSize.llm);
    }

    public hsr(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super((hnf)bcs2, "But component", sFPoint, sFSize, hsr.b(bcs2));
        assert (sFGUID != null);
        this.dri = sFGUID;
        int n2 = hsr.boY.W;
        int n3 = hsr.boY.H;
        bbn bbn2 = new bbn(bcs2.kEN, 16, bcs2.kDk, bcs2.kDk, bcs2.kDe, bcs2.kDk, agd.atA);
        this.iyx = new aqn(bcs2.aLF, bcs2.Tq, bbn2, bcs2.kDZ);
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, 0), SFSize.llm, this.iyx.Tq);
        n3 += this.oz.getHeight();
        n3 += hsr.boY.H;
        this.hJM = new gto(this.cM(), (String)null, SFPoint.ZERO, SFSize.llm, this.iyx.aLG, this.bbj);
        this.oz.akR().bPe().a(this.hJM);
        this.c(this.oz);
        this.i(this.oz);
        this.bpd = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.c(this.bpd);
        this.on = new ids(bcs2, null, new SFPoint(0, 496), new SFSize(sFSize.W - 1 - 2 * hsr.boY.W, 40), bcs2.kEy);
        this.c(this.on);
        this.iyu = new bua(bcs2, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eRR.h());
        this.iyu.eB().a(true, this.drm);
        this.iyu.pv(true);
        this.on.c(this.iyu);
        n2 = 220;
        n3 = 8;
        dck dck2 = new dck(bcs2, null, new SFPoint(n2, n3 + 4), new SFSize(55, 16), bcs2.kDP, eab.eVR.h());
        this.on.c(dck2);
        this.bjP = new ikt(this, this.fvt, null, new SFPoint(n2 + 58, n3), new SFSize(54, 24), bcs2.kEI, 1.0, 500.0, 1.0, 0, 1.0);
        this.on.c(this.bjP);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        if (this.iys.isEmpty()) {
            Collection collection = this.cN().aHM.axh().arS();
            this.iys.clear();
            for (lqj lqj2 : collection) {
                if (!(lqj2 instanceof clk)) continue;
                this.iys.add(lqj2);
                this.iyt.add(lqj2.hWb);
            }
        }
        this.layout();
        this.ZZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.drn != null) {
            this.ZY();
        }
        this.d(false);
        super.B();
        this.iys.clear();
        this.iyt.clear();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        super.cL();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        aur aur2 = (aur)this.hJM.Ah();
        if (aur2 == null) {
            return;
        }
        clk clk2 = this.h(aur2);
        if (clk2 != null) {
            LinkedList linkedList = new LinkedList();
            this.Xm().a(clk2, clk2.hWb, linkedList);
            this.fvt.a(clk2.hWb.kS(), linkedList);
            return;
        }
        super.cK();
    }

    private clk bwT() {
        aur aur2 = (aur)this.hJM.getSelectedItem();
        if (aur2 == null) {
            return null;
        }
        if (!this.bbj.c(aur2)) {
            return null;
        }
        clk clk2 = this.h(aur2);
        if (clk2 == null) {
            return null;
        }
        return clk2;
    }

    private final clk h(aur aur2) {
        for (lqj lqj2 : this.cN().aHM.axh().arS()) {
            if (!(lqj2 instanceof clk) || !lqj2.hWb.d(aur2)) continue;
            return (clk)lqj2;
        }
        return null;
    }

    private void layout() {
        int n2 = this.getHeight() - hsr.boY.H * 2 - this.iyu.getHeight();
        this.oz.aJ(this.getWidth(), n2);
        int n3 = this.oz.akR().bPe().aHM().W;
        if (n3 < 450) {
            n3 = 450;
        }
        this.hJM.qF(n3);
    }

    private bcs Xm() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.Xm().cN();
    }

    private void j(lqj lqj2) {
        if (this.cM().bAJ.sD().getValue()) {
            hbe hbe2 = lqj2.aDl();
            float f2 = lqj2.mV();
            int n2 = 1;
            n2 = (int)this.bjP.lT().bpd();
            int n3 = lqj2.hWb.Type;
            int n4 = lft.Jm(n3) * n2;
            kep kep2 = new kep(f2 *= (float)n2);
            vv vv2 = new vv(n4);
            this.drn = this.cM().a(eab.eWS.a(vv2, hbe2, kep2).h(), null, new ljj[]{bbT, bbU}, eab.eRt.h(), !this.cM().bAJ.sD().getValue(), new idr(lqj2), bbT, bbU, this.drj);
        } else {
            this.i(lqj2);
        }
    }

    private void i(lqj lqj2) {
        int n2 = 1;
        n2 = (int)this.bjP.lT().bpd();
        this.cN().aHN.i(this.dri, lqj2.abu, n2);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void bwU() {
        clk clk2 = this.bwT();
        this.iyu.pv(clk2 == null || !this.n(clk2));
    }

    private void ZY() {
        assert (this.Initialized);
        assert (this.drn != null);
        this.fvt.v(this.drn);
        assert (this.drn == null);
    }

    private boolean n(clk clk2) {
        int n2;
        float f2 = clk2.mV();
        return f2 * (float)(n2 = (int)this.bjP.lT().bpd()) <= this.cN().aHN.kNU.cfE();
    }

    private void ZZ() {
        this.bbj.clear();
        int[] nArray = new int[]{lft.kZu, lft.kZj, lft.kZe, lft.kZh, lft.kZg, lft.kZi, lft.kZl, lft.kZs, lft.kZt, lft.kZf, lft.kZm, lft.kZk, lft.laa, lft.kZU, lft.lah, lft.laj, lft.law, lft.lcr, lft.laA, lft.lar, lft.leZ, lft.lav, lft.lav, lft.lcN, lft.leW, lft.kZx, lft.lfq, lft.lfa};
        dux dux2 = hsj.bvJ();
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            fcv fcv2 = dux2.pi(nArray[i2]);
            aur aur2 = aur.gb(fcv2.getType());
            n2 += this.a(this.bbj, dux2, aur2, null);
        }
        this.bbj.a((Object)null, aur.biK, true);
        this.hJM.gba.notifyChanged();
        aur aur3 = (aur)this.hJM.aJJ.S(null);
        if (aur3 != null && this.hJM.aJJ.R(aur3) && this.hJM.aJJ.S(aur3) != null) {
            this.hJM.a(aur3, true, false);
        }
    }

    private int a(ge ge2, dux dux2, aur aur2, aur aur3) {
        if (aur2.bHi() == null) {
            if (this.iyt.isEmpty()) {
                // empty if block
            }
            if (!this.iyt.contains(aur2)) {
                return 0;
            }
            ge2.a((Object)aur2, (Object)aur3, null);
            return 1;
        }
        ge2.a((Object)aur2, (Object)aur3, null);
        int n2 = 0;
        for (aur aur4 = (aur)aur2.bHi(); aur4 != null; aur4 = (aur)aur4.bHj()) {
            n2 += this.a(ge2, dux2, aur4, aur2);
        }
        if (n2 == 0) {
            ge2.e(aur2);
        }
        return n2;
    }

    private void d(boolean bl2) {
        this.cN().aHM.axh().aDr().a(bl2, this.iyw);
        this.hJM.aFQ().a(bl2, this.bpi);
        this.hJM.Ag().a(bl2, this.bpj);
        this.hJM.aJK.bXk().a(bl2, this.Wg);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
        this.cN().aHN.kNU.aDr().a(bl2, this.ox);
    }

    static /* synthetic */ void a(hsr hsr2) {
        hsr2.bwU();
    }

    static /* synthetic */ boolean b(hsr hsr2) {
        return hsr2.Initialized;
    }

    static /* synthetic */ clk c(hsr hsr2) {
        return hsr2.bwT();
    }

    static /* synthetic */ void a(hsr hsr2, lqj lqj2) {
        hsr2.j(lqj2);
    }

    static /* synthetic */ kca d(hsr hsr2) {
        return hsr2.drn;
    }

    static /* synthetic */ kca a(hsr hsr2, kca kca2) {
        hsr2.drn = kca2;
        return hsr2.drn;
    }

    static /* synthetic */ ljj bwV() {
        return bbT;
    }

    static /* synthetic */ void b(hsr hsr2, lqj lqj2) {
        hsr2.i(lqj2);
    }

    static /* synthetic */ ArrayList e(hsr hsr2) {
        return hsr2.iys;
    }

    static /* synthetic */ ArrayList f(hsr hsr2) {
        return hsr2.iyt;
    }

    static /* synthetic */ void g(hsr hsr2) {
        hsr2.layout();
    }

    static /* synthetic */ void h(hsr hsr2) {
        hsr2.ZZ();
    }

    static /* synthetic */ boolean a(hsr hsr2, clk clk2) {
        return hsr2.n(clk2);
    }
}

