// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kvy
extends egc
implements djv {
    private final aet kMu;
    private final att kMv;
    private final gh kMw;
    private final gh kMx;
    private final jat kMy;
    private final jat kMz;
    private final alc hc;
    private final hlw kMA;
    private final bk kMB;
    private final lxc kMC;
    public final eox kMD = new eox(SFWindowHotbar$StateEnum.class);
    private final gwu kME = this.kMD.aFu();
    private final gwu kMF = this.kMD.aFu();
    private final hcz kMG = new eno(this);
    private final hcz kMH = new enw(this);
    private final hcz kMI = new eny(this);
    private final hcz kMJ = new enz(this);
    private final hcz kMK = new eoa(this);
    private final hcz kML = new enr(this);
    private final fak kMM = new ens(this);
    private boolean Initialized;
    private cr kMN;

    public kvy(bcs bcs2, String string, SFPoint sFPoint, hcz hcz2) {
        this(bcs2, string, sFPoint, bcs2.byR, hcz2);
    }

    private kvy(bcs bcs2, String string, SFPoint sFPoint, fkr fkr2, hcz hcz2) {
        super(bcs2, string, sFPoint, kvy.a(false, fkr2), fkr2, new coz(hcz2), new pi(true), new ahq(true), new kwl(true));
        assert (bcs2.byg.kby.ang.H == bcs2.byg.kbz.ang.H);
        this.kMB = bcs2.cN().aHP.lAA;
        this.kMF.a(SFWindowHotbar$StateEnum.ExpandedRight);
        this.kME.a(SFWindowHotbar$StateEnum.Collapsed);
        this.kMy = new jat(bcs2, null, new SFPoint(0, 17), null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kbA);
        this.c(this.kMy);
        this.kMz = new jat(bcs2, null, new SFPoint(39, 17), null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kbB);
        this.c(this.kMz);
        this.hc = new alc(bcs2, null, SFPoint.ZERO, SFSize.llm);
        this.y(this.hc);
        this.kMA = new hlw(bcs2, null, SFPoint.ZERO);
        this.hc.c(this.kMA);
        this.kMu = new aet(this.fvt, null, new SFPoint(7, this.bWD().Tl.bIv() + hlw.ioS.H), bcs2.byg.kbG.ang);
        this.c(this.kMu);
        this.kMv = new att(this.fvt, (String)null, SFPoint.ZERO, null, bcs2.byg.kbG);
        this.kMu.c(this.kMv);
        this.kMw = new jat(this.fvt, null, new SFPoint(0, 17), null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kby);
        this.c(this.kMw);
        this.kMx = new jat(this.fvt, null, new SFPoint(27, 17), null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kbz);
        this.c(this.kMx);
        this.kMC = new lxc(bcs2, null, SFPoint.ZERO);
        this.c(this.kMC);
    }

    private static final SFSize a(boolean bl2, fkr fkr2) {
        int n2 = bl2 ? lxf.lAu.W : 1;
        iri iri2 = fkr2.ggb.iWk.Tl;
        return new SFSize(iri2.bIu() + hlw.ioT.W * n2 + iri2.bIw(), iri2.bIv() + hlw.ioS.H + hlw.ioT.H * lxf.lAu.H + iri2.bIx());
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl2 = false;
        boolean bl3 = sFPersistence.persist("State", this.kME);
        bl2 |= bl3;
        if (bl2 |= sFPersistence.persist("PreviousState", this.kMF)) {
            this.refresh();
        }
        return bl2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
        this.refresh();
        this.kMu.aGf();
        this.kMw.aGf();
        this.kMx.aGf();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        SFPoint sFPoint = this.aFW();
        eqi eqi2 = this.a(sFPoint, eqi.class);
        if (eqi2 != null) {
            if (this.m(eqi2)) {
                return eqi2.aGj();
            }
            if (eqi2 == this.kMw) {
                return eqi2.aGj();
            }
            if (eqi2 == this.kMx) {
                return eqi2.aGj();
            }
            if (eqi2 == this.kMy) {
                return eqi2.aGj();
            }
            if (eqi2 == this.kMz) {
                return eqi2.aGj();
            }
            int n2 = this.kMw.g(SFDimension.VERTICAL);
            int n3 = n2 + this.kMw.getHeight();
            if (sFPoint.Y >= n2 && sFPoint.Y < n3) {
                return this.fvt.iqD;
            }
            if (eqi2 == this.hc) {
                return eqi2.aGj();
            }
            return this.fvt.iqD;
        }
        return super.eF();
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        SFRectangle sFRectangle = new SFRectangle();
        sFRectangle.X = this.kMw.g(SFDimension.HORIZONTAL) + this.kMw.getWidth();
        sFRectangle.Y = this.kMw.g(SFDimension.VERTICAL);
        sFRectangle.W = this.kMx.g(SFDimension.HORIZONTAL) - sFRectangle.X;
        sFRectangle.H = this.kMw.getHeight();
        if (sFRectangle.contains(this.aFW())) {
            this.aBZ();
            return;
        }
        super.G();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        SFPoint sFPoint = this.aFW();
        if (this.a((eqi)this.kMw, sFPoint)) {
            hbe hbe2;
            hbe hbe3;
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().dED, eab.eVd.h()));
            bet bet2 = fti.gSq;
            lmh lmh2 = this.cM().bAv.e(bet2);
            if (lmh2 != null) {
                hbe3 = lmh2.KQ();
                hbe2 = eab.eXp.a(hbe3);
                linkedList.add(new az(this.cM().dED, hbe2.h()));
            }
            if ((lmh2 = this.cM().bAv.e(bet2 = fti.gSo)) != null) {
                hbe3 = lmh2.KQ();
                hbe2 = eab.eXq.a(hbe3);
                linkedList.add(new az(this.cM().dED, hbe2.h()));
            }
            this.fvt.a(null, linkedList);
            return;
        }
        if (this.a((eqi)this.kMx, sFPoint)) {
            hbe hbe4;
            hbe hbe5;
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().dED, eab.eVe.h()));
            bet bet3 = fti.gSr;
            lmh lmh3 = this.cM().bAv.e(bet3);
            if (lmh3 != null) {
                hbe5 = lmh3.KQ();
                hbe4 = eab.eXp.a(hbe5);
                linkedList.add(new az(this.cM().dED, hbe4.h()));
            }
            if ((lmh3 = this.cM().bAv.e(bet3 = fti.gSo)) != null) {
                hbe5 = lmh3.KQ();
                hbe4 = eab.eXq.a(hbe5);
                linkedList.add(new az(this.cM().dED, hbe4.h()));
            }
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }

    @Override
    protected void ve() {
        super.ve();
        this.cha();
    }

    @Override
    protected void aGw() {
        super.aGw();
        this.aFV().a((eqi)this, (float)this.fvt.bta());
        this.kMN = null;
        this.refresh();
    }

    @Override
    protected void cL() {
        super.cL();
        this.refresh();
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (!super.e(n2, n3)) {
            return false;
        }
        SFRectangle sFRectangle = this.getClientRect();
        if (n3 < sFRectangle.X + sFRectangle.H + 2) {
            return true;
        }
        n2 = this.kMC.a((eqi)this, SFDimension.HORIZONTAL, n2);
        n3 = this.kMC.a((eqi)this, SFDimension.VERTICAL, n3);
        return this.kMC.contains(n2, n3);
    }

    private void refresh() {
        boolean bl2 = this.chb() != SFWindowHotbar$StateEnum.Collapsed;
        this.kMy.a(bl2 ? this.cM().byg.kbC : this.cM().byg.kbA);
        this.kMz.a(bl2 ? this.cM().byg.kbD : this.cM().byg.kbB);
        int n2 = this.kMA.d(SFDimension.HORIZONTAL, this.kMB.getValue());
        int n3 = this.kMA.getWidth() - this.bWC().W;
        n2 = Math.min(n2, n3);
        this.kMA.a(new SFPoint(-n2, 0), bl2 ? 0.0f : (float)this.cM().bta());
        this.kMz.aI(this.getWidth() - this.kMz.getWidth(), this.kMz.aFX().Y);
        this.kMx.aI(this.getWidth() - this.kMx.getWidth(), this.kMx.aFX().Y);
        this.cha();
    }

    private void a(SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum, boolean bl2) {
        if (sFWindowHotbar$StateEnum == this.kME.gL()) {
            return;
        }
        this.kMF.a(this.kME);
        boolean bl3 = this.kME.a(sFWindowHotbar$StateEnum);
        assert (bl3);
        this.oj(bl2);
    }

    private void oj(boolean bl2) {
        float f2 = bl2 ? (float)this.fvt.bta() : 0.0f;
        SFSize sFSize = kvy.a(this.kME.gL() != SFWindowHotbar$StateEnum.Collapsed, this.fjj);
        if (this.kMF.gL() == SFWindowHotbar$StateEnum.Collapsed && this.kME.gL() == SFWindowHotbar$StateEnum.ExpandedLeft || this.kMF.gL() == SFWindowHotbar$StateEnum.ExpandedLeft && this.kME.gL() == SFWindowHotbar$StateEnum.Collapsed) {
            SFPoint sFPoint = this.aFX();
            this.d(sFPoint.X + (this.getWidth() - sFSize.W), sFPoint.Y, f2);
        }
        if (this.kMN == null) {
            this.kMN = new cr(this.fvt.JP, this);
        }
        this.kMN.a(sFSize, f2);
        this.refresh();
    }

    protected bcs cM() {
        return (bcs)this.fvt;
    }

    protected amh cN() {
        return this.cM().cN();
    }

    private void Ip(int n2) {
        assert (n2 == 1 || n2 == -1);
        int n3 = this.kMB.getValue();
        if ((n3 += n2) < 0) {
            n3 = lxf.lAu.W - 1;
        } else if (n3 >= lxf.lAu.W) {
            n3 = 0;
        }
        this.kMB.l(n3);
    }

    private void cha() {
        int n2;
        switch (this.chb()) {
            case Collapsed: {
                n2 = 0;
                break;
            }
            case ExpandedRight: {
                n2 = 0;
                break;
            }
            case ExpandedLeft: {
                n2 = this.getWidth() - this.kMC.getWidth();
                break;
            }
            default: {
                assert (false);
                n2 = 0;
            }
        }
        int n3 = this.getHeight() - this.fjj.ggb.iWk.Tl.bIx();
        this.kMC.aI(n2, n3);
    }

    private SFWindowHotbar$StateEnum chb() {
        if (this.kMN != null && this.kMF.gL() != SFWindowHotbar$StateEnum.Collapsed) {
            return (SFWindowHotbar$StateEnum)this.kMF.gL();
        }
        return (SFWindowHotbar$StateEnum)this.kME.gL();
    }

    private void chc() {
        if (!this.cM().IY() && this.cM().bAJ.sO().getValue()) {
            this.a(SFWindowHotbar$StateEnum.Collapsed, true);
        }
    }

    private void chd() {
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum = this.kME.gL() == SFWindowHotbar$StateEnum.Collapsed ? (SFWindowHotbar$StateEnum)this.kMF.gL() : SFWindowHotbar$StateEnum.Collapsed;
        this.a(sFWindowHotbar$StateEnum, true);
    }

    private void k(boolean bl2) {
        this.kMB.gO().a(bl2, this.kMK);
        this.kMy.eB().a(bl2, this.kMG);
        this.kMz.eB().a(bl2, this.kMH);
        this.kMw.eB().a(bl2, this.kMI);
        this.kMx.eB().a(bl2, this.kMJ);
        this.cM().IW().a(bl2, this.kML);
        this.cN().gN.a(bl2, fti.gST, this.kMM);
    }

    static /* synthetic */ boolean a(kvy kvy2) {
        return kvy2.Initialized;
    }

    static /* synthetic */ gwu b(kvy kvy2) {
        return kvy2.kME;
    }

    static /* synthetic */ void a(kvy kvy2, SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum, boolean bl2) {
        kvy2.a(sFWindowHotbar$StateEnum, bl2);
    }

    static /* synthetic */ void a(kvy kvy2, int n2) {
        kvy2.Ip(n2);
    }

    static /* synthetic */ void c(kvy kvy2) {
        kvy2.refresh();
    }

    static /* synthetic */ void d(kvy kvy2) {
        kvy2.chc();
    }

    static /* synthetic */ void e(kvy kvy2) {
        kvy2.chd();
    }
}

