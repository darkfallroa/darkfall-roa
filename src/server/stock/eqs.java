// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class eqs
extends ggb {
    private final eys fwD = new eys();
    private final eys fwE = new eys();
    private final fnr fwF;
    private final int fwG;
    private final dck fwH;
    private final att fwI;
    private final dsj fwJ;
    private final auz fwK;
    private final ArrayList fwL = new ArrayList();
    private final hcz biI = new blx(this);
    private final kii fwM = new bmd(this);
    private final kii fwN = new bme(this);
    private final kii fwO = new bma(this);
    private final kii fwP = new bmc(this);
    private final kii fwQ = new blu(this);
    private final kii fwR = new blt(this);
    private final kii fwS = new bls(this);
    private final kii fwT = new blr(this);
    private final kii fwU = new lkr(this);
    private final kii fwV = new lks(this);
    private final kii fwW = new lkt(this);
    private final kii fwX = new lku(this);
    private final kii fwY = new lkv(this);
    private final kii fwZ = new lkw(this);
    private final kii fxa = new lky(this);
    private final kii fxb = new lkz(this);
    private final kii fxc = new llb(this);
    private final kii fxd = new llc(this);
    private final kii fxe = new llu(this);
    private final kii fxf = new llw(this);
    private final kii fxg = new lls(this);
    private final kii fxh = new llt(this);
    private final kii bce = new lma(this);
    private final kii fxi = new lmb(this);
    private final kii fxj = new llx(this);
    private final kii dQu = new lly(this);
    private final kii dQv = new lmf(this);
    private final kii dQw = new lmg(this);
    private final kii fxk = new ljg(this);
    private final kii fxl = new liy(this);
    private final fvj dQt = new liz(this);
    private boolean Initialized;
    private fem fxm;
    private int fxn;
    private int fxo;
    private boolean fxp;
    private boolean fxq;
    private boolean fxr;
    private boolean fxs;
    public final fbm fxt = new ljb(this);
    private final hcz fxu = new lje(this);

    public eqs(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fnr fnr2, int n2) {
        super(hnf2, string, sFPoint, sFSize, fnr2.Vh);
        this.fwF = fnr2;
        this.fwG = n2;
        this.fwJ = new dsj(this.fvt.JP);
        this.fwH = new dck(this.fvt, null, SFPoint.ZERO, SFSize.llm, fnr2.eqb, "", false);
        this.c(this.fwH);
        this.fwI = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, fnr2.gjA);
        this.c(this.fwI);
        this.fwI.ht(true);
        this.fwK = new auz(this.fvt, null, SFPoint.ZERO, SFSize.llm, this.fwF.gjD);
        this.c(this.fwK);
        this.fwK.aEX.b(this.fwF.gjE);
        this.aHf();
    }

    public final void a(fem fem2) {
        assert (fem2 != null);
        assert (!this.Initialized);
        assert (this.fxm == null);
        this.fxm = fem2;
    }

    public final void hB(boolean bl2) {
        assert (this.Initialized);
        if (bl2 == this.fxr) {
            return;
        }
        this.fxr = bl2;
        this.aHj();
    }

    public final boolean aot() {
        return this.fwF.eqb instanceof hbq;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.aHd();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.fxr) {
            this.fxr = false;
            this.aHj();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqE;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        this.aGt();
        int n2 = this.o(this.aFW());
        this.fxt.t(n2, this.fvt.bsU());
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        if (this.fvt.btm()) {
            int n2 = this.o(this.aFW());
            this.fxt.t(n2, true);
        }
    }

    @Override
    protected int a(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        if (sFDimension == SFDimension.HORIZONTAL) {
            return n2;
        }
        int n3 = this.fwH.aov();
        n2 /= n3;
        int n4 = this.fwH.getLineCount();
        n2 += sFDirection1D.SignValue;
        n2 = Math.max(n2, 0);
        if ((n2 = Math.min(n2, n4)) >= n4) {
            n2 = n4 - 1;
        }
        n3 = this.fwH.aov();
        return n2 *= n3;
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        this.aHj();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
    }

    protected String in(String string) {
        if (this.fxm != null) {
            string = this.fxm.go(string);
        }
        return string;
    }

    protected void aGY() {
        if (this.fxm != null) {
            this.fxm.anK();
        }
        this.fwE.aKM();
    }

    protected void aGZ() {
        this.aHd();
        this.l(this.fwI.aGe());
        this.aHe();
        this.fwD.aKM();
        if (this.fxm != null) {
            this.fxm.anL();
        }
    }

    protected void aHa() {
        SFSize sFSize = this.fxq ? this.getSize() : SFSize.llm;
        this.fwK.e(sFSize);
        this.fwK.aEX.e(sFSize);
    }

    protected void aHb() {
        if (this.fxs) {
            this.fxt.selectAll();
        }
        this.fwI.ht(!this.fxs);
        for (int i2 = 0; i2 < this.fwL.size(); ++i2) {
            ((att)this.fwL.get(i2)).ht(!this.fxs);
        }
        this.fwJ.setStarted(this.fxs);
        this.fwJ.adX().a(this.fxs, this.biI);
        if (this.fxs) {
            this.fvt.JP.a(this.fxu);
        } else {
            this.aHc();
        }
    }

    private void aHc() {
        if (this.fxs == this.fvt.a(this.dQt)) {
            return;
        }
        this.fvt.a(this.fxs, this.dQt);
    }

    private void aHd() {
        int n2;
        SFPoint sFPoint = this.ny(this.fxn);
        int n3 = sFPoint.X;
        if (this.fxp) {
            String string = this.fxn < this.fwH.getText().length() ? this.fwH.getText().substring(this.fxn, this.fxn + 1) : "0";
            SFSize sFSize = this.fvt.b(this.fwH.aou().axJ, string);
            n2 = sFSize.W;
        } else {
            int n4 = this.fwF.gjB;
            n3 -= n4 / 2;
            n2 = n4;
        }
        SFRectangle sFRectangle = new SFRectangle(n3, sFPoint.Y, n2, this.fwH.aov());
        this.fwI.j(sFRectangle);
    }

    private void aHe() {
        int n2 = this.fxn;
        int n3 = this.fxo;
        if (n2 > n3) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        SFPoint sFPoint = this.fwH.nx(n2);
        SFPoint sFPoint2 = this.fwH.m(sFPoint);
        SFPoint sFPoint3 = this.fwH.nx(n3);
        SFPoint sFPoint4 = this.fwH.m(sFPoint3);
        assert (this.fwL.size() == this.fwH.getLineCount());
        for (int i2 = 0; i2 < this.fwL.size(); ++i2) {
            att att2 = (att)this.fwL.get(i2);
            if (i2 < sFPoint.Y || i2 > sFPoint3.Y) {
                att2.rh(this.fwF.gjC);
                att2.rj(0);
                continue;
            }
            SFPoint sFPoint5 = new SFPoint(0, i2);
            SFPoint sFPoint6 = new SFPoint(this.fwH.nw(i2), i2);
            int n5 = this.fwH.m((SFPoint)sFPoint5).X;
            int n6 = this.fwH.m((SFPoint)sFPoint6).X;
            if (i2 == sFPoint.Y) {
                n5 = sFPoint2.X;
            }
            if (i2 == sFPoint3.Y) {
                n6 = sFPoint4.X;
            }
            att2.rh(this.fwF.gjC + n5);
            att2.rj(Math.max(0, n6 - n5));
        }
    }

    private SFPoint ny(int n2) {
        SFPoint sFPoint = this.fwH.ny(n2);
        sFPoint = this.b(this.fwH, sFPoint);
        return sFPoint;
    }

    private int o(SFPoint sFPoint) {
        sFPoint = this.fwH.b(this, sFPoint);
        return this.fwH.o(sFPoint);
    }

    private boolean io(String string) {
        if (this.fwH.getText().equals(string)) {
            return false;
        }
        if ((string = this.in(string)).length() > this.fwG) {
            return false;
        }
        this.fwH.D(string);
        this.aHf();
        this.aGY();
        return true;
    }

    private void aHf() {
        int n2;
        int n3;
        if (this.aot()) {
            n3 = this.getWidth() - this.fwF.gjC * 2;
            n2 = this.fvt.c(this.fwF.eqb.axJ, this.fwH.getText(), true, n3, false);
            if (n2 == 0) {
                n2 = this.fvt.c(this.fwF.eqb.axJ, "w", true, n3, false);
            }
        } else {
            n3 = this.fvt.b((dhe)this.fwF.eqb.axJ, (String)this.fwH.getText()).W;
            n2 = this.fwF.eqb.axJ.erb * 2;
        }
        this.aJ(n3 + this.fwF.gjC * 2, n2);
        if (this.fxq) {
            this.fwK.e(this.getSize());
            this.fwK.aEX.e(this.getSize());
        }
        this.fwH.aI(this.fwF.gjC, 0);
        this.fwH.aJ(Math.max(0, n3), Math.max(0, n2));
        this.aHg();
    }

    protected void aHg() {
        int n2;
        int n3 = this.fwH.getLineCount();
        for (n2 = this.fwL.size() - 1; n2 >= n3; --n2) {
            att att2 = (att)this.fwL.remove(n2);
            att2.remove();
        }
        n2 = this.f(this.fwH);
        int n4 = this.fwH.aov();
        for (int i2 = this.fwL.size(); i2 < n3; ++i2) {
            att att3 = new att(this.fvt, (String)null, new SFPoint(0, i2 * n4), new SFSize(0, n4), this.fwF.cId);
            this.c(att3);
            this.fwL.add(att3);
            this.a((eqi)att3, n2);
        }
    }

    private boolean aK(int n2, int n3) {
        this.fxn = n2;
        this.fxo = n3;
        if (this.Initialized) {
            this.aGZ();
        }
        return true;
    }

    private boolean rp(int n2) {
        String string = this.fwH.getText();
        if (n2 >= string.length()) {
            return false;
        }
        char c2 = string.charAt(n2);
        return Character.isLetterOrDigit(c2);
    }

    private void c(char c2) {
        int n2;
        assert (this.Initialized);
        if (c2 < ' ') {
            return;
        }
        if (this.fxp && this.fxo == this.fxn && (n2 = this.fxn + 1) <= this.fwH.getText().length()) {
            this.fxt.t(n2, true);
        }
        this.fxt.iK(new String(new char[]{c2}));
    }

    private void a(SFDirection1D sFDirection1D, boolean bl2, boolean bl3) {
        int n2;
        block13: {
            int n3;
            block12: {
                assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
                n2 = this.fxn;
                n3 = this.fwH.getText().length();
                if (!bl3) break block12;
                switch (sFDirection1D) {
                    case BACKWARD: {
                        if (n2 > 0) {
                            boolean bl4 = this.rp(n2 - 1);
                            --n2;
                            while (n2 > 0 && bl4 == this.rp(n2 - 1)) {
                                --n2;
                            }
                        }
                        break block13;
                    }
                    case FORWARD: {
                        if (n2 < n3) {
                            boolean bl5 = this.rp(n2);
                            ++n2;
                            while (n2 < n3 && bl5 == this.rp(n2)) {
                                ++n2;
                            }
                        }
                        break block13;
                    }
                    default: {
                        assert (false) : sFDirection1D;
                        break block13;
                    }
                }
            }
            if ((n2 += sFDirection1D.SignValue) < 0) {
                n2 = 0;
            }
            if (n2 > n3) {
                n2 = n3;
            }
        }
        this.fxt.t(n2, bl2);
    }

    private void a(SFDirection1D sFDirection1D, boolean bl2) {
        SFPoint sFPoint = this.fwH.nx(this.fxn);
        int n2 = sFPoint.Y;
        switch (sFDirection1D) {
            case BACKWARD: {
                if (n2 <= 0) {
                    return;
                }
                --n2;
                break;
            }
            case FORWARD: {
                if (n2 >= this.fwH.getLineCount() - 1) {
                    return;
                }
                ++n2;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        int n3 = this.fwH.m((SFPoint)sFPoint).X;
        SFPoint sFPoint2 = new SFPoint(n3, n2 * this.fwH.aov());
        int n4 = this.fwH.o(sFPoint2);
        if (n4 > this.fwH.getText().length()) {
            n4 = this.fwH.getText().length();
        }
        this.fxt.t(n4, bl2);
    }

    private void r(int n2, boolean bl2) {
        assert (n2 == -1 || n2 == 1);
        SFPoint sFPoint = this.fwH.nx(this.fxn);
        int n3 = 0;
        switch (n2) {
            case -1: {
                n3 = 0;
                break;
            }
            case 1: {
                n3 = this.fwH.nw(sFPoint.Y);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        int n4 = this.fwH.l(new SFPoint(n3, sFPoint.Y));
        this.fxt.t(n4, bl2);
    }

    private void s(int n2, boolean bl2) {
        assert (n2 == -1 || n2 == 1);
        int n3 = n2 == -1 ? 0 : this.fwH.getText().length();
        this.fxt.t(n3, bl2);
    }

    private void hC(boolean bl2) {
        if (bl2 == this.fxp) {
            return;
        }
        this.fxp = bl2;
        if (this.Initialized) {
            this.aGZ();
        }
    }

    private void aHh() {
        if (this.fxo == this.fxn && this.fxn > 0) {
            this.fxt.t(this.fxn - 1, true);
        }
        this.fxt.iK("");
    }

    private void aHi() {
        if (this.fxo == this.fxn && this.fxn < this.fwH.getText().length()) {
            this.fxt.t(this.fxn + 1, true);
        }
        this.fxt.iK("");
    }

    private void aHj() {
        boolean bl2;
        boolean bl3 = bl2 = this.isFocusOwner() || this.fxr;
        if (bl2 == this.fxs) {
            return;
        }
        this.fxs = bl2;
        this.aHb();
    }

    private void d(boolean bl2) {
        this.a(bl2, this.fwM, 37, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fwN, 37, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwO, 37, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwP, 37, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fwQ, 39, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fwR, 39, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwS, 39, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwT, 39, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fxc, 38, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxd, 38, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fxe, 40, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxf, 40, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwU, 36, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fwW, 36, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwV, 36, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwX, 36, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fwY, 35, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxa, 35, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwZ, 35, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fxb, 35, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fxg, 45, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxh, 8, SFKeyModifier.SetOfNone);
        this.a(bl2, this.bce, 46, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 34, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 33, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 38, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 40, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 9, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 101, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxj, 65, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.dQu, 88, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.dQv, 67, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.dQw, 86, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fxl, 88, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fxk, 67, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.dQw, 86, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.dQu, 46, SFKeyModifier.SetOfShift);
        this.a(bl2, this.dQv, 45, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.dQw, 45, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fxl, 46, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fxk, 45, SFKeyModifier.SetOfShiftCtrl);
    }

    static /* synthetic */ boolean a(eqs eqs2) {
        return eqs2.Initialized;
    }

    static /* synthetic */ dsj b(eqs eqs2) {
        return eqs2.fwJ;
    }

    static /* synthetic */ att c(eqs eqs2) {
        return eqs2.fwI;
    }

    static /* synthetic */ void a(eqs eqs2, SFDirection1D sFDirection1D, boolean bl2, boolean bl3) {
        eqs2.a(sFDirection1D, bl2, bl3);
    }

    static /* synthetic */ void a(eqs eqs2, int n2, boolean bl2) {
        eqs2.r(n2, bl2);
    }

    static /* synthetic */ void b(eqs eqs2, int n2, boolean bl2) {
        eqs2.s(n2, bl2);
    }

    static /* synthetic */ void a(eqs eqs2, SFDirection1D sFDirection1D, boolean bl2) {
        eqs2.a(sFDirection1D, bl2);
    }

    static /* synthetic */ boolean d(eqs eqs2) {
        return eqs2.fxp;
    }

    static /* synthetic */ void a(eqs eqs2, boolean bl2) {
        eqs2.hC(bl2);
    }

    static /* synthetic */ void e(eqs eqs2) {
        eqs2.aHh();
    }

    static /* synthetic */ void f(eqs eqs2) {
        eqs2.aHi();
    }

    static /* synthetic */ void a(eqs eqs2, char c2) {
        eqs2.c(c2);
    }

    static /* synthetic */ eys g(eqs eqs2) {
        return eqs2.fwD;
    }

    static /* synthetic */ eys h(eqs eqs2) {
        return eqs2.fwE;
    }

    static /* synthetic */ dck i(eqs eqs2) {
        return eqs2.fwH;
    }

    static /* synthetic */ boolean a(eqs eqs2, String string) {
        return eqs2.io(string);
    }

    static /* synthetic */ int j(eqs eqs2) {
        return eqs2.fxn;
    }

    static /* synthetic */ int k(eqs eqs2) {
        return eqs2.fxo;
    }

    static /* synthetic */ boolean a(eqs eqs2, int n2, int n3) {
        return eqs2.aK(n2, n3);
    }

    static /* synthetic */ boolean l(eqs eqs2) {
        return eqs2.fxq;
    }

    static /* synthetic */ boolean b(eqs eqs2, boolean bl2) {
        eqs2.fxq = bl2;
        return eqs2.fxq;
    }

    static /* synthetic */ void m(eqs eqs2) {
        eqs2.aHc();
    }
}

