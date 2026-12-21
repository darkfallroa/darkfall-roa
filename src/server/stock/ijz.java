// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ijz
extends bjg {
    private static final SFSize boY = new SFSize(0, 4);
    private static final int boZ = 450;
    private static final ljj bbT = new ljj(eab.eRi);
    private static final ljj bbU = new ljj(eab.eRj, true);
    private final ArrayList iys = new ArrayList();
    private final SFGUID dri;
    private final ids on;
    private final gh iyu;
    private final att bpd;
    private final hcz drm = new bze(this);
    private final hcz bpj = new bzi(this);
    private final hcz drj = new bzj(this);
    private final hcz ox = new bzg(this);
    private final hcz Wg = new bzh(this);
    private final hcz bpk = new bzn(this);
    private final hcz bpi = new bzq(this);
    private boolean Initialized;
    private kca drn;
    private final cvv oz;
    private final elp iUn;
    private final ge dro = new ge();

    @Override
    protected boolean ar(int n2) {
        this.oz.rm(n2);
        return true;
    }

    public ijz(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(bcs2, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        assert (sFGUID != null);
        this.dri = sFGUID;
        this.a(SFDimension.HORIZONTAL, 0, 360);
        this.a(SFDimension.VERTICAL, 0, 300);
        this.a(SFDimension.VERTICAL, 1, bcs2.byg.kbl.ang.H);
        bcs2.byg.getClass();
        this.a(SFDimension.VERTICAL, 2, 40);
        int n2 = ijz.boY.W;
        int n3 = ijz.boY.H;
        atr atr2 = new atr(bcs2.kEN, 16, bcs2.kDk, bcs2.kDk, bcs2.kDe, bcs2.kDk, bcs2.kCZ.arS);
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), SFSize.llm, bcs2.Tq);
        n3 += this.oz.getHeight();
        n3 += ijz.boY.H;
        this.iUn = new elp(this.cM(), (String)null, SFPoint.ZERO, SFSize.llm, atr2, true, this.dro);
        this.oz.akR().bPe().a(this.iUn);
        this.b(0, 0, this.oz);
        this.i(this.oz);
        this.bpd = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.b(1, 0, this.bpd);
        this.on = new ids(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kEy);
        this.b(2, 0, this.on);
        this.iyu = new bua(bcs2, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eRR.h());
        this.iyu.eB().a(true, this.drm);
        this.iyu.pv(true);
        this.on.c(this.iyu);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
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
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        super.cL();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        super.cK();
    }

    private gft bFC() {
        bie bie2 = (bie)this.iUn.getSelectedItem();
        if (bie2 == null) {
            return null;
        }
        gft gft2 = this.d(bie2);
        if (gft2 == null) {
            return null;
        }
        return gft2;
    }

    private void layout() {
        int n2 = this.getHeight() - ijz.boY.H * 2 - this.iyu.getHeight();
        this.oz.aJ(this.getWidth(), n2);
        int n3 = this.oz.akR().bPe().aHM().W;
        if (n3 < 450) {
            n3 = 450;
        }
        this.iUn.qF(n3);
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
            kep kep2 = new kep(f2);
            this.drn = this.cM().a(eab.eWT.a(hbe2, kep2).h(), null, new ljj[]{bbT, bbU}, eab.eRt.h(), !this.cM().bAJ.sD().getValue(), new lbv(lqj2), bbT, bbU, this.drj);
        } else {
            this.i(lqj2);
        }
        this.ZZ();
    }

    private void i(lqj lqj2) {
        this.cN().aHN.i(this.dri, lqj2.abu, 1);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void bwU() {
        gft gft2 = this.bFC();
        this.iyu.pv(gft2 == null || !this.k(gft2));
    }

    private void ZY() {
        assert (this.Initialized);
        assert (this.drn != null);
        this.fvt.v(this.drn);
        assert (this.drn == null);
    }

    private boolean k(lqj lqj2) {
        float f2 = lqj2.mV();
        return f2 <= this.cN().aHN.kNU.cfE();
    }

    private void ZZ() {
        bie bie2;
        this.dro.clear();
        for (bie2 = bie.ctP.Nm(); bie2 != null; bie2 = bie2.Nn()) {
            this.a(null, bie2);
        }
        for (bie2 = bie.ctQ.Nm(); bie2 != null; bie2 = bie2.Nn()) {
            this.a(null, bie2);
        }
        this.dro.a((Object)null, bie.biK, true);
        this.iUn.aEl().notifyChanged();
        bie2 = (bie)this.iUn.aJJ.S(null);
        if (bie2 != null && this.iUn.aJJ.R(bie2)) {
            this.iUn.a(bie2, true, false);
        }
    }

    private int a(bie bie2, bie bie3) {
        this.dro.a((Object)bie3, (Object)bie2, null);
        int n2 = 0;
        if (bie3.bHi() != null) {
            bie bie4;
            for (bie4 = bie3.Nm(); bie4 != null; bie4 = bie4.Nn()) {
                n2 += this.a(bie3, bie4);
            }
            for (bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
                n2 += this.b(bie3, bie4);
            }
        } else {
            for (bie bie5 = (bie)bie3.bHi(); bie5 != null; bie5 = (bie)bie5.bHj()) {
                n2 += this.b(bie3, bie5);
            }
        }
        if (this.dro.getChildCount(bie3) == 0) {
            this.dro.e(bie3);
        }
        return n2;
    }

    private int b(bie bie2, bie bie3) {
        if (bie3.No()) {
            return 0;
        }
        if (!lji.cm(ltp.cqN().bQU(), bie3.Type)) {
            return 0;
        }
        int n2 = this.c(bie2, bie3);
        for (bie bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
            n2 += this.b(bie2, bie4);
        }
        return n2;
    }

    private int c(bie bie2, bie bie3) {
        if (bie3.Nl() && this.d(bie3) != null && this.cN().aHN.d(bie3) == null) {
            this.dro.a((Object)bie3, (Object)bie2, null);
            return 1;
        }
        return 0;
    }

    private final gft d(bie bie2) {
        Collection collection = this.cN().aHM.axh().arS();
        Collection collection2 = eoq.a(collection, gft.class);
        for (gft gft2 : collection2) {
            if (!gft2.hWb.d(bie2)) continue;
            return gft2;
        }
        return null;
    }

    private void d(boolean bl2) {
        this.cN().aHN.kNU.aDr().a(bl2, this.ox);
        this.iUn.aFQ().a(bl2, this.bpi);
        this.iUn.Ag().a(bl2, this.bpj);
        this.iUn.aJK.bXk().a(bl2, this.Wg);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
    }

    static /* synthetic */ boolean a(ijz ijz2) {
        return ijz2.Initialized;
    }

    static /* synthetic */ gft b(ijz ijz2) {
        return ijz2.bFC();
    }

    static /* synthetic */ void a(ijz ijz2, lqj lqj2) {
        ijz2.j(lqj2);
    }

    static /* synthetic */ boolean b(ijz ijz2, lqj lqj2) {
        return ijz2.k(lqj2);
    }

    static /* synthetic */ kca c(ijz ijz2) {
        return ijz2.drn;
    }

    static /* synthetic */ kca a(ijz ijz2, kca kca2) {
        ijz2.drn = kca2;
        return ijz2.drn;
    }

    static /* synthetic */ ljj bwV() {
        return bbT;
    }

    static /* synthetic */ void c(ijz ijz2, lqj lqj2) {
        ijz2.i(lqj2);
    }

    static /* synthetic */ void d(ijz ijz2) {
        ijz2.ZZ();
    }

    static /* synthetic */ void e(ijz ijz2) {
        ijz2.layout();
    }

    static /* synthetic */ void f(ijz ijz2) {
        ijz2.bwU();
    }
}

