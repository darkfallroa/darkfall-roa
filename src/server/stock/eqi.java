// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class eqi {
    public static final xr bK = xr.Xf;
    public final hnf fvt;
    private final eys fvu = new eys();
    private final eys fvv = new eys();
    private final eys fvw = new eys();
    private final eys fvx = new eys();
    private final eys fvy = new eys();
    private final eys fvz = new eys();
    private final eys fvA = new eys();
    private final SFRectangle anb = new SFRectangle();
    private final hcz fvB = new dxx(this);
    public String bup;
    private boolean Initialized;
    private alc fvC;
    private SFComponent$ClipToParentEnum fvD = SFComponent$ClipToParentEnum.INHERIT;
    private boolean fvE;
    private kzd fvF;
    private boolean fvG;
    private SFPoint fvH;
    private SFSize ang;
    private kbt fvI;
    private boolean fvJ;
    private boolean fvK;
    private boolean fvL;
    private boolean fvM;
    private boolean fvN = true;

    public eqi(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        assert (hnf2 != null);
        assert (sFPoint != null);
        assert (sFSize != null);
        this.fvt = hnf2;
        this.bup = string;
        this.fvH = sFPoint;
        this.ang = sFSize;
    }

    public final void remove() {
        alc alc2;
        assert (this.Initialized);
        if (this.isInitialized()) {
            this.cleanup();
        }
        if ((alc2 = this.aFV()) != null) {
            alc2.a(this, true);
        }
    }

    public final void a(SFComponent$ClipToParentEnum sFComponent$ClipToParentEnum) {
        if (sFComponent$ClipToParentEnum == this.fvD) {
            return;
        }
        this.fvD = sFComponent$ClipToParentEnum;
        this.hv(false);
    }

    public final SFComponent$ClipToParentEnum aFN() {
        return this.fvD;
    }

    public final void W(List list) {
        this.C(list);
    }

    public final boolean isInitialized() {
        return this.Initialized;
    }

    protected final void a(alc alc2) {
        assert (alc2 != this);
        assert (alc2 == null || !alc2.isInitialized() || !alc2.h(this));
        if (alc2 == this.fvC) {
            return;
        }
        this.fvC = alc2;
        if (this.Initialized) {
            this.aGv();
        }
    }

    protected final void initialize() {
        assert (!this.Initialized);
        assert (!this.fvK) : this.getClass().getName();
        this.A();
        assert (this.fvK) : this.getClass().getName();
        this.fvK = false;
        if (!this.fvG && this.aGh()) {
            this.aGG();
        }
    }

    protected final void cleanup() {
        assert (this.Initialized);
        if (this.fvF != null) {
            assert (this.fvF.isStarted());
            this.fvF.bp();
            assert (this.fvF == null);
        }
        if (this.fvG) {
            this.aGH();
        }
        assert (!this.fvL) : this.getClass().getName();
        this.B();
        assert (this.fvL) : this.getClass().getName();
        this.fvL = false;
        if (this.fvI != null) {
            this.fvI.cleanup();
        }
        assert (this.fvu.isEmpty());
        assert (this.fvv.isEmpty());
        assert (this.fvw.isEmpty());
        assert (this.fvx.isEmpty());
        assert (this.fvy.isEmpty());
        assert (this.fvz.isEmpty());
    }

    public final gve aFO() {
        return this.fvu;
    }

    public final gve aFP() {
        return this.fvv;
    }

    public final gve aFQ() {
        return this.fvw;
    }

    public final gve aFR() {
        return this.fvx;
    }

    public final gve aFS() {
        return this.fvA;
    }

    public final gve aFT() {
        return this.fvy;
    }

    public final gve aFU() {
        return this.fvz;
    }

    public final boolean abG() {
        assert (this.Initialized);
        return this.fvF != null;
    }

    public final void bp() {
        assert (this.Initialized);
        assert (this.fvF != null);
        this.fvF.bp();
    }

    public final int e(SFDimension sFDimension, int n2) {
        if (this.fvC != null) {
            n2 = this.fvC.e(sFDimension, n2);
        }
        return n2 -= this.fvH.getCoordinate(sFDimension);
    }

    public final SFPoint v(SFPoint sFPoint) {
        return new SFPoint(this.e(SFDimension.HORIZONTAL, sFPoint.X), this.e(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final SFRectangle h(SFRectangle sFRectangle) {
        return new SFRectangle(this.e(SFDimension.HORIZONTAL, sFRectangle.X), this.e(SFDimension.VERTICAL, sFRectangle.Y), sFRectangle.W, sFRectangle.H);
    }

    public final int f(SFDimension sFDimension, int n2) {
        n2 += this.fvH.getCoordinate(sFDimension);
        if (this.fvC != null) {
            n2 = this.fvC.f(sFDimension, n2);
        }
        return n2;
    }

    public final SFPoint w(SFPoint sFPoint) {
        return new SFPoint(this.f(SFDimension.HORIZONTAL, sFPoint.X), this.f(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final SFRectangle i(SFRectangle sFRectangle) {
        return new SFRectangle(this.f(SFDimension.HORIZONTAL, sFRectangle.X), this.f(SFDimension.VERTICAL, sFRectangle.Y), sFRectangle.W, sFRectangle.H);
    }

    public final alc aFV() {
        return this.fvC;
    }

    public final SFPoint aFW() {
        SFPoint sFPoint = this.fvt.aFW();
        sFPoint = this.v(sFPoint);
        return sFPoint;
    }

    public final SFSize getSize() {
        return this.ang;
    }

    public final SFPoint aFX() {
        return this.fvH;
    }

    public final int aFY() {
        return this.fvH.X;
    }

    public final int aFZ() {
        return this.fvH.Y;
    }

    public final int g(SFDimension sFDimension) {
        return this.fvH.getCoordinate(sFDimension);
    }

    public final boolean x(SFPoint sFPoint) {
        return this.aI(sFPoint.X, sFPoint.Y);
    }

    public final boolean aI(int n2, int n3) {
        return this.f(n2, n3, this.ang.W, this.ang.H);
    }

    public final boolean rh(int n2) {
        return this.f(n2, this.fvH.Y, this.ang.W, this.ang.H);
    }

    public final boolean ri(int n2) {
        return this.f(this.fvH.X, n2, this.ang.W, this.ang.H);
    }

    public final boolean e(SFSize sFSize) {
        return this.aJ(sFSize.W, sFSize.H);
    }

    public final boolean aJ(int n2, int n3) {
        return this.f(this.fvH.X, this.fvH.Y, n2, n3);
    }

    public final boolean rj(int n2) {
        return this.f(this.fvH.X, this.fvH.Y, n2, this.ang.H);
    }

    public final boolean rk(int n2) {
        return this.f(this.fvH.X, this.fvH.Y, this.ang.W, n2);
    }

    public final void aGa() {
        this.ve();
    }

    public final boolean f(int n2, int n3, int n4, int n5) {
        if (n4 < 0 || n5 < 0) {
            dkh.c(5, "SFComponent", "setRectangleInParent: W: " + n4 + " H: " + n5);
            n4 = Math.max(n4, 0);
            n5 = Math.max(n5, 0);
        }
        boolean bl2 = false;
        boolean bl3 = false;
        if (n2 != this.fvH.X || n3 != this.fvH.Y) {
            this.fvH = new SFPoint(n2, n3);
            bl2 = true;
        }
        if (n4 != this.ang.W || n5 != this.ang.H) {
            SFSize sFSize = new SFSize(n4, n5);
            if (this.Initialized) {
                sFSize = this.b(sFSize);
            }
            if (!sFSize.j(this.ang)) {
                this.ang = sFSize;
                bl3 = true;
            }
        }
        boolean bl4 = false;
        if (bl2 || bl3) {
            bl4 = this.aGD();
        }
        if (this.Initialized) {
            if (bl4) {
                this.yo();
            }
            if (bl2) {
                this.ve();
            }
            if (bl3) {
                this.cL();
            }
        }
        return bl2 || bl3;
    }

    public final boolean j(SFRectangle sFRectangle) {
        return this.f(sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    public final void d(int n2, int n3, float f2) {
        this.a(new SFPoint(n2, n3), f2);
    }

    public final void a(SFDimension sFDimension, int n2, float f2) {
        int n3 = this.aGb().getCoordinate(sFDimension.other());
        SFPoint sFPoint = new SFPoint(sFDimension, n2, n3);
        this.a(sFPoint, f2);
    }

    public final boolean a(SFPoint sFPoint, float f2) {
        assert (this.Initialized);
        assert (sFPoint != null);
        if (koz.E(f2, 0.0f)) {
            this.x(sFPoint);
        } else if (this.fvF == null) {
            if (sFPoint.equals(this.fvH)) {
                return false;
            }
            this.fvF = new kzd(this.fvt.JP, this);
            this.fvF.b(sFPoint, f2);
        } else {
            assert (this.fvF.isStarted());
            if (sFPoint.equals(this.fvH)) {
                this.fvF.stop();
                return false;
            }
            if (sFPoint.equals(this.fvF.adZ())) {
                return false;
            }
            this.fvF.b(sFPoint, f2);
        }
        return true;
    }

    public final SFPoint aGb() {
        if (this.fvF == null) {
            return this.aFX();
        }
        return this.fvF.adZ();
    }

    public final boolean b(SFSize sFSize, float f2) {
        assert (this.Initialized);
        SFPoint sFPoint = new SFPoint(this.fvH.X + sFSize.W, this.fvH.Y + sFSize.H);
        return this.a(sFPoint, f2);
    }

    public final boolean aGc() {
        assert (this.Initialized);
        return this.fvE;
    }

    public final boolean ht(boolean bl2) {
        if (bl2 == this.fvE) {
            return false;
        }
        this.fvE = bl2;
        if (this.Initialized) {
            this.aGC();
        }
        return true;
    }

    public final boolean aGd() {
        return this.fvN;
    }

    public final int getWidth() {
        return this.ang.W;
    }

    public final int getHeight() {
        return this.ang.H;
    }

    public final SFRectangle aGe() {
        return new SFRectangle(this.fvH, this.ang);
    }

    public final SFRectangle Se() {
        return new SFRectangle(0, 0, this.ang.W, this.ang.H);
    }

    public final int getExtent(SFDimension sFDimension) {
        return this.ang.getExtent(sFDimension);
    }

    public final void aGf() {
        assert (this.fvC != null);
        this.fvC.d(this);
    }

    public final void aGg() {
        assert (this.fvC != null);
        this.fvC.e(this);
    }

    public final boolean contains(SFPoint sFPoint) {
        return this.contains(sFPoint.X, sFPoint.Y);
    }

    public final boolean contains(int n2, int n3) {
        assert (this.Initialized);
        if (!this.fvN) {
            return false;
        }
        return this.e(n2, n3);
    }

    public final boolean aGh() {
        return this.contains(this.aFW());
    }

    public final boolean b(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        return this.a(n2, bl2, set);
    }

    public final boolean rl(int n2) {
        assert (this.Initialized);
        return this.bL(n2);
    }

    public final void aGi() {
        assert (this.Initialized);
        if (!this.fvG && this.aGh()) {
            this.aGG();
        }
        this.cI();
    }

    public final gdn aGj() {
        assert (this.Initialized);
        return this.eF();
    }

    public final void aGk() {
        assert (this.Initialized);
        this.G();
    }

    public final void aGl() {
        assert (this.Initialized);
        this.cJ();
    }

    public final boolean rm(int n2) {
        assert (this.Initialized);
        return this.ar(n2);
    }

    public final void aGm() {
        assert (this.Initialized);
        this.cK();
    }

    public final void aGn() {
        assert (this.Initialized);
        this.eG();
    }

    public final void b(alc alc2) {
        assert (this.Initialized);
        assert (alc2 != this);
        assert (alc2 != null);
        assert (this.fvC != null);
        if (alc2 == this.fvC) {
            return;
        }
        SFPoint sFPoint = this.fvC.w(this.fvH);
        this.fvC.a(this, true);
        this.fvC = alc2;
        this.fvC.k(this);
        sFPoint = this.fvC.v(sFPoint);
        this.x(sFPoint);
        this.aGv();
    }

    public final void a(boolean bl2, kii kii2, int n2, Set set) {
        if (this.fvI == null) {
            assert (bl2);
            this.fvI = new kbt();
        }
        this.fvI.a(bl2, kii2, n2, set);
    }

    public final SFSize aGo() {
        assert (this.Initialized);
        return this.aGu();
    }

    protected boolean akT() {
        return this.aGp() || this.aGA() || this.isFocusOwner();
    }

    public final boolean aGp() {
        assert (this.Initialized);
        return this.fvG;
    }

    public final boolean n(eqi eqi2) {
        assert (kax.bz(eqi2));
        assert (this.Initialized);
        return this.j(eqi2);
    }

    public final boolean aGq() {
        assert (this.Initialized);
        return this.fvC == null || this.fvC.ym() == this;
    }

    public final boolean isFocusOwner() {
        assert (this.Initialized);
        return this.fvJ;
    }

    public final void aGr() {
        assert (this.Initialized);
        boolean bl2 = this.fvC == null || this.fvC.isFocusOwner() && this.fvC.ym() == this;
        this.hu(bl2);
    }

    public final hoh aGs() {
        assert (this.Initialized);
        eqi eqi2 = this;
        while (!(eqi2 instanceof hoh)) {
            eqi2 = eqi2.aFV();
        }
        return (hoh)eqi2;
    }

    public final SFRectangle aoS() {
        return new SFRectangle(this.anb);
    }

    public final int a(eqi eqi2, SFDimension sFDimension, int n2) {
        n2 = eqi2.f(sFDimension, n2);
        n2 = this.e(sFDimension, n2);
        return n2;
    }

    public final SFPoint b(eqi eqi2, SFPoint sFPoint) {
        sFPoint = eqi2.w(sFPoint);
        sFPoint = this.v(sFPoint);
        return sFPoint;
    }

    public final SFRectangle a(eqi eqi2, SFRectangle sFRectangle) {
        sFRectangle = eqi2.i(sFRectangle);
        sFRectangle = this.h(sFRectangle);
        return sFRectangle;
    }

    public final void aGt() {
        alc alc2;
        eqi eqi2 = this;
        while ((alc2 = eqi2.aFV()) != null) {
            alc2.i(eqi2);
            eqi2 = alc2;
        }
    }

    public final void b(boolean bl2, iiv iiv2) {
        this.a(bl2, iiv2);
    }

    protected void A() {
        assert (!this.Initialized);
        assert (!this.fvK);
        this.fvK = true;
        this.Initialized = true;
        this.hw(true);
        this.aGB();
        this.aGD();
    }

    protected void B() {
        assert (this.Initialized);
        assert (!this.fvL);
        if (this.fvJ) {
            this.hu(false);
        }
        if (this.aGA()) {
            this.aGz();
        }
        this.hw(false);
        if (this.fvG) {
            this.fvt.bsT().a(false, this.fvB);
        }
        this.Initialized = false;
        this.fvu.aKM();
        this.fvL = true;
    }

    protected boolean e(int n2, int n3) {
        return this.anb.contains(n2, n3);
    }

    protected boolean j(eqi eqi2) {
        assert (kax.bz(eqi2));
        assert (this.Initialized);
        return false;
    }

    protected void yn() {
        assert (this.Initialized);
        assert (!this.fvM);
        this.fvM = true;
    }

    protected void yo() {
        assert (this.Initialized);
        this.aGJ();
    }

    protected void ve() {
        this.fvv.aKM();
    }

    protected SFSize b(SFSize sFSize) {
        return sFSize;
    }

    protected void cL() {
        this.fvw.aKM();
    }

    protected void di() {
        assert (this.Initialized);
    }

    protected void dj() {
        assert (this.Initialized);
        this.fvA.aKM();
    }

    protected void cI() {
        assert (this.Initialized);
        this.fvy.aKM();
    }

    protected void G() {
        assert (this.Initialized);
        this.fvx.aKM();
    }

    protected void cJ() {
        assert (this.Initialized);
        this.fvx.aKM();
    }

    protected boolean ar(int n2) {
        assert (this.Initialized);
        assert (kax.Gm(n2));
        return false;
    }

    protected void cK() {
        assert (this.Initialized);
    }

    protected void eG() {
        assert (this.Initialized);
        if (this.fvG) {
            this.aGJ();
        }
    }

    protected gdn eF() {
        assert (this.Initialized);
        assert (this.fvt.bth() != this);
        return this.fvt.iqq;
    }

    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        assert (kax.nt(bl2));
        return this.fvI != null && this.fvI.a(n2, set);
    }

    protected boolean bL(int n2) {
        assert (this.Initialized);
        assert (kax.Gm(n2));
        return false;
    }

    protected SFSize aGu() {
        return new SFSize(this.ang);
    }

    protected void C(List list) {
    }

    protected void H() {
        assert (this.Initialized);
        this.fvz.aKM();
    }

    protected void aGv() {
        assert (this.Initialized);
    }

    protected abstract void a(boolean var1, iiv var2);

    protected void yp() {
        assert (this.Initialized);
    }

    protected void aGw() {
    }

    public String toString() {
        return super.toString();
    }

    protected final void aGx() {
        this.yp();
    }

    private void hu(boolean bl2) {
        if (bl2 == this.fvJ) {
            return;
        }
        this.fvJ = bl2;
        this.H();
    }

    protected final void aGy() {
        assert (this.Initialized);
        this.fvt.u(this);
    }

    protected final void aGz() {
        assert (this.Initialized);
        this.fvt.t(this);
    }

    protected final boolean aGA() {
        assert (this.Initialized);
        return this.fvt.bth() == this;
    }

    private boolean aGB() {
        boolean bl2;
        boolean bl3 = bl2 = !this.fvE;
        if (bl2 && this.fvC != null) {
            bl2 &= this.fvC.aGd();
        }
        if (bl2 == this.fvN) {
            return false;
        }
        this.fvN = bl2;
        return true;
    }

    protected final void aGC() {
        assert (this.Initialized);
        if (this.aGB()) {
            assert (!this.fvM);
            this.yn();
            assert (this.fvM) : this.getClass().getName();
            this.fvM = false;
        }
    }

    private boolean aGD() {
        SFRectangle sFRectangle = this.Se();
        if (this.fvC != null && this.aGI()) {
            SFRectangle sFRectangle2 = this.fvC.aoS();
            sFRectangle2 = this.a(this.fvC, sFRectangle2);
            sFRectangle = sFRectangle.newIntersection(sFRectangle2);
        }
        if (this.anb.equals(sFRectangle)) {
            return false;
        }
        this.anb.set(sFRectangle);
        return true;
    }

    protected final void hv(boolean bl2) {
        boolean bl3 = this.aGD();
        if (this.Initialized && (bl3 || bl2)) {
            this.yo();
        }
    }

    protected final void aGE() {
        assert (!this.fvF.isStarted());
        this.fvF = null;
    }

    protected final void aGF() {
        this.aGw();
    }

    private void aGG() {
        assert (this.Initialized);
        assert (!this.fvG);
        this.fvG = true;
        this.fvt.bsT().a(true, this.fvB);
        this.di();
    }

    private void aGH() {
        assert (this.Initialized);
        assert (this.fvG);
        this.fvG = false;
        this.fvt.bsT().a(false, this.fvB);
        this.dj();
    }

    protected final boolean aGI() {
        if (this.fvD == SFComponent$ClipToParentEnum.INHERIT) {
            if (this.fvC == null) {
                return true;
            }
            return this.fvC.aGI();
        }
        return this.fvD == SFComponent$ClipToParentEnum.ON;
    }

    private void aGJ() {
        boolean bl2 = this.aGh();
        if (bl2 != this.fvG) {
            if (bl2) {
                this.aGG();
            } else {
                this.aGH();
            }
        }
    }

    private void hw(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean o(eqi eqi2) {
        return eqi2.Initialized;
    }

    static /* synthetic */ void p(eqi eqi2) {
        eqi2.aGJ();
    }
}

