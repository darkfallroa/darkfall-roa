// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ins
extends ggb
implements ajy,
lab {
    private final eys fwD = new eys();
    private final eys fwE = new eys();
    private final icf iZr;
    private final int fwG;
    private final afe iZs;
    private final att fwI;
    private final att iAI;
    private final dsj fwJ;
    private final ecv iZt;
    private boolean Initialized;
    private dbp iZu;
    private int fxn;
    private int fxo;
    private boolean fxp;
    private aet iZv;
    private att iZw;
    private boolean fxq;
    private String ffm = "";
    private final bcs aK;
    private eqi iZx = null;
    private int iZy = -1;
    private gwg iZz = null;
    private final hcz biI = new fb(this);
    private final kii fwM = new fa(this);
    private final kii fwN = new fe(this);
    private final kii fwO = new fd(this);
    private final kii fwP = new en(this);
    private final kii fwQ = new ep(this);
    private final kii fwR = new ek(this);
    private final kii fwS = new el(this);
    private final kii fwT = new ej(this);
    private final kii fwU = new jhi(this);
    private final kii fwV = new jhh(this);
    private final kii fwY = new jhg(this);
    private final kii fwZ = new jhf(this);
    private final kii fxg = new jgz(this);
    private final kii fxh = new jgw(this);
    private final kii bce = new jgu(this);
    private final kii fxi = new jgs(this);
    private final kii dQu = new jhb(this);
    private final kii dQv = new jha(this);
    private final kii dQw = new jhy(this);
    private final kii fxk = new jif(this);
    private final kii fxl = new jid(this);
    private final kii iZA = new jih(this);
    private final kii iZB = new jig(this);
    private final kii iZC = new jhq(this);
    private final kii iZD = new jhp(this);
    private final hcz iZE = new jhs(this);
    private final fvj dQt = new jhr(this);
    private final fbm fxt = new jhu(this);

    public ins(bcs bcs2, String string, SFPoint sFPoint, icf icf2, int n2) {
        super(bcs2, string, sFPoint, ins.a(bcs2, icf2, ""), icf2.Vh);
        this.aK = bcs2;
        this.iZr = icf2;
        this.fwG = n2;
        this.fwJ = new dsj(this.fvt.JP);
        this.iAI = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, icf2.cId);
        this.c(this.iAI);
        this.fwI = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, icf2.gjA);
        this.c(this.fwI);
        this.fwI.ht(true);
        this.iZt = new ecv(bcs2.bAB.aoQ, "", icf2.eqb.axJ, icf2.eqb.Color, true, 0L);
        this.iZs = new afe(bcs2, "Chat Entry", SFPoint.ZERO, SFSize.llm, this.iZt, false);
        this.c(this.iZs);
        this.aHf();
    }

    public final void a(dbp dbp2) {
        assert (dbp2 != null);
        assert (!this.Initialized);
        assert (this.iZu == null);
        this.iZu = dbp2;
    }

    public final fbm Uy() {
        return this.fxt;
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
        int n2 = this.iZt.s(this.aFW());
        this.fxt.t(n2, this.fvt.bsU());
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        this.aFV().rm(n2);
        return false;
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        if (this.fvt.btm()) {
            int n2 = this.iZt.s(this.aFW());
            this.fxt.t(n2, true);
        }
    }

    @Override
    protected int a(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        int n3;
        assert (this.Initialized);
        int n4 = 0;
        switch (sFDimension) {
            case HORIZONTAL: {
                n2 = this.iZt.s(new SFPoint(n2, 0));
                n4 = this.ffm.length();
                break;
            }
            case VERTICAL: {
                n3 = this.iZr.eqb.axJ.erb * 2;
                n2 /= n3;
                n4 = this.getLineCount();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFDirection1D) {
            case FORWARD: {
                if (++n2 <= n4) break;
                n2 = n4;
                break;
            }
            case BACKWARD: {
                if (--n2 >= 0) break;
                n2 = 0;
                break;
            }
            case NONE: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFDimension) {
            case HORIZONTAL: {
                n2 = this.iZt.pW((int)n2).X;
                break;
            }
            case VERTICAL: {
                if (n2 >= n4) {
                    n2 = n4 - 1;
                }
                n3 = this.iZr.eqb.axJ.erb * 2;
                n2 *= n3;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return n2;
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        boolean bl2 = this.isFocusOwner();
        this.fwI.ht(!bl2);
        this.fwJ.setStarted(bl2);
        this.fwJ.adX().a(bl2, this.biI);
        this.fvt.a(bl2, this.dQt);
    }

    protected String in(String string) {
        if (this.iZu != null) {
            string = this.iZu.go(string);
        }
        return string;
    }

    protected void aGY() {
        if (this.iZu != null) {
            this.iZu.anK();
        }
        this.fwE.aKM();
    }

    protected void aGZ() {
        this.aHd();
        this.bHw();
        this.fwD.aKM();
        if (this.iZu != null) {
            this.iZu.anL();
        }
    }

    protected void aHa() {
        if (!this.fxq) {
            if (this.iZv != null) {
                this.iZv.remove();
                this.iZv = null;
            }
        } else if (this.iZv == null) {
            this.iZv = new aet(this.fvt, null, SFPoint.ZERO, this.getSize());
            this.c(this.iZv);
            this.iZw = new att(this.fvt, (String)null, SFPoint.ZERO, this.getSize(), this.iZr.gjD);
            this.iZv.c(this.iZw);
            this.iZw.b(this.iZr.gjE);
        }
    }

    private void aHd() {
        SFRectangle sFRectangle = this.iZt.pW(this.fxn);
        sFRectangle = !this.fxp ? new SFRectangle(sFRectangle.X + this.iZr.gjC - 1, 0, this.iZr.gjB, this.getHeight()) : new SFRectangle(sFRectangle.X + this.iZr.gjC - 1, 0, sFRectangle.W < this.iZr.gjB ? this.iZr.gjB : sFRectangle.W, this.getHeight());
        this.fwI.j(sFRectangle);
        this.l(sFRectangle);
    }

    private void bHw() {
        int n2 = this.fxn;
        int n3 = this.fxo;
        if (n2 > n3) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        SFRectangle sFRectangle = this.iZt.pW(n2);
        SFRectangle sFRectangle2 = this.iZt.pW(n3);
        int n5 = sFRectangle2.X - sFRectangle.X;
        if (n5 < this.iZr.gjB) {
            n5 = this.iZr.gjB;
        }
        SFRectangle sFRectangle3 = new SFRectangle(sFRectangle.X, sFRectangle.Y, n5, this.getHeight());
        this.iAI.aI(sFRectangle3.X + this.iZr.gjC - 1, 0);
        this.iAI.aJ(sFRectangle3.W, this.getHeight());
    }

    private boolean io(String string) {
        if (this.ffm.equals(string)) {
            return false;
        }
        if ((string = this.in(string)).length() > this.fwG) {
            return false;
        }
        this.iZt.l(string, 100000, 1);
        this.ffm = string;
        this.aHf();
        this.aGY();
        return true;
    }

    private void aHf() {
        this.iZt.aC(100000, 99990);
        int n2 = this.iZt.aAI() + this.iZr.gjC * 2;
        if (n2 < this.getWidth()) {
            n2 = this.getWidth();
        }
        int n3 = this.iZt.aAJ() < this.getHeight() ? this.getHeight() : this.iZt.aAJ();
        SFSize sFSize = new SFSize(n2, n3);
        this.e(sFSize);
        this.iZs.aI(this.iZr.gjC, this.getHeight() - this.iZt.aAJ() - 1);
        this.iZs.aJ(sFSize.W, sFSize.H);
    }

    private static SFSize a(hnf hnf2, icf icf2, String string) {
        int n2 = hnf2.b((dhe)icf2.eqb.axJ, (String)string).W;
        int n3 = icf2.eqb.axJ.erb * 2;
        return new SFSize(n2 + icf2.gjC * 2, n3);
    }

    private boolean aK(int n2, int n3) {
        if (n2 == this.fxn && n3 == this.fxo) {
            return false;
        }
        this.fxn = n2;
        this.fxo = n3;
        this.aGZ();
        return true;
    }

    private boolean rp(int n2) {
        if (n2 >= this.ffm.length()) {
            return false;
        }
        char c2 = this.ffm.charAt(n2);
        return Character.isLetterOrDigit(c2);
    }

    private void c(char c2) {
        assert (this.Initialized);
        if (c2 < ' ' || c2 == '^') {
            return;
        }
        if (this.fxp && this.fxo == this.fxn && this.fxn + 1 <= this.ffm.length()) {
            this.b(SFDirection1D.FORWARD, false, true);
        }
        this.fxt.iK(new String(new char[]{c2}));
    }

    private int H(int n2, boolean bl2) {
        fzv fzv2 = this.iZt.pV(n2);
        if (fzv2 == null) {
            return n2;
        }
        if (fzv2.hby == SFChatEntryDisplayElementType.deText || fzv2.hby == SFChatEntryDisplayElementType.deTextLink) {
            return n2;
        }
        if (bl2) {
            if (n2 == fzv2.hbD) {
                return n2;
            }
            return fzv2.hbD + fzv2.aZP();
        }
        return fzv2.hbD;
    }

    /*
     * Unable to fully structure code
     */
    private void b(SFDirection1D var1_1, boolean var2_2, boolean var3_3) {
        block22: {
            block23: {
                if (!ins.s && var1_1 != SFDirection1D.BACKWARD && var1_1 != SFDirection1D.FORWARD) {
                    throw new AssertionError();
                }
                var4_4 = this.fxn;
                var5_5 = this.ffm.length();
                if (!var2_2) break block23;
                switch (jff.fCs[var1_1.ordinal()]) {
                    case 2: {
                        if (var4_4 > 0) {
                            var6_6 = this.H(var4_4 - 1, false);
                            if (var6_6 != var4_4 - 1) {
                                var4_4 = var6_6;
                            } else {
                                var7_9 = this.iZt.pV(var6_6);
                                if (var7_9 != null) {
                                    var4_4 = var6_6;
                                    while (!this.rp(var4_4) && var4_4 > 0) {
                                        var6_6 = this.H(var4_4 - 1, false);
                                        if (var6_6 != var4_4 - 1 || var6_6 < 0) {
                                            if (var6_6 < 0) break;
                                            var4_4 = var6_6;
                                            break;
                                        }
                                        var4_4 = var6_6;
                                    }
                                    while (this.rp(var6_6) && var6_6 >= 0 && (var6_6 = this.H((var4_4 = var6_6) - 1, false)) == var4_4 - 1 && var6_6 >= 0) {
                                    }
                                }
                            }
                        }
                        break block22;
                    }
                    case 1: {
                        if (var4_4 >= this.ffm.length()) break block22;
                        var6_7 = this.H(var4_4 + 1, false);
                        var7_10 = this.iZt.pV(var6_7);
                        if (var6_7 != var4_4) ** GOTO lbl-1000
                        var6_7 = var7_10.hbD + var7_10.aZP();
                        var7_10 = this.iZt.pV(var6_7);
                        if (this.rp(var6_7) || var7_10 == null) {
                            var4_4 = var6_7;
                        } else if (var7_10 != null) {
                            var4_4 = var6_7;
                            while (this.rp(var4_4) && var4_4 <= this.ffm.length() && (var6_7 = this.H(var4_4 + 1, false)) == var4_4 + 1 && var6_7 <= this.ffm.length()) {
                                var4_4 = var6_7;
                            }
                            while (!this.rp(var4_4) && var4_4 < this.ffm.length()) {
                                var6_7 = this.H(var4_4 + 1, false);
                                if (var6_7 != var4_4 + 1 || var6_7 > this.ffm.length()) {
                                    if (var6_7 <= this.ffm.length()) {
                                        var4_4 = var6_7;
                                    }
                                    break block22;
                                }
                                var4_4 = var6_7;
                            }
                        }
                        break block22;
                    }
                    default: {
                        if (!ins.s) {
                            throw new AssertionError((Object)var1_1);
                        }
                        break block22;
                    }
                }
            }
            var6_8 = this.iZt.pV(var4_4);
            if ((var4_4 += var1_1.SignValue) < 0) {
                var4_4 = 0;
            }
            if ((var4_4 = this.H(var4_4, var1_1.SignValue > 0)) > var5_5) {
                var4_4 = var5_5;
            }
        }
        this.fxt.t(var4_4, var3_3);
    }

    private void I(int n2, boolean bl2) {
        assert (n2 == -1 || n2 == 1);
        int n3 = n2 == -1 ? 0 : this.ffm.length();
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
            this.b(SFDirection1D.BACKWARD, false, true);
        }
        this.fxt.iK("");
    }

    private void aHi() {
        if (this.fxo == this.fxn && this.fxn < this.ffm.length()) {
            this.b(SFDirection1D.FORWARD, false, true);
        }
        this.fxt.iK("");
    }

    private int getLineCount() {
        return 1;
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
        this.a(bl2, this.fwU, 36, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fwU, 36, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwV, 36, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwV, 36, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fwY, 35, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fwY, 35, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.fwZ, 35, SFKeyModifier.SetOfShift);
        this.a(bl2, this.fwZ, 35, SFKeyModifier.SetOfShiftCtrl);
        this.a(bl2, this.fxg, 45, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxh, 8, SFKeyModifier.SetOfNone);
        this.a(bl2, this.bce, 46, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 34, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 33, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 38, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 40, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 9, SFKeyModifier.SetOfNone);
        this.a(bl2, this.fxi, 101, SFKeyModifier.SetOfNone);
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
        this.a(bl2, this.iZA, 73, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.iZB, 66, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.iZC, 82, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.iZD, 75, SFKeyModifier.SetOfCtrl);
    }

    @Override
    public boolean a(eqi eqi2) {
        return eqi2 instanceof fzj || eqi2 instanceof cew;
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
        if (this.iZx == null) {
            return;
        }
        fzv fzv2 = this.iZt.pV(this.iZy);
        if (fzv2 == null) {
            this.iZx.ht(false);
            this.iZy = -1;
            this.iZx = null;
            return;
        }
        this.aK(fzv2.hbD, fzv2.hbD + fzv2.aZP());
        this.fxt.iK("");
        this.iZx.ht(false);
        this.iZx = null;
        this.iZy = -1;
    }

    @Override
    public void a(clk clk2, int n2, int n3, SFPoint sFPoint) {
    }

    public final boolean a(cew cew2, boolean bl2) {
        Object object;
        SFPoint sFPoint = this.aFW();
        int n2 = this.iZt.s(sFPoint);
        if (bl2 && n2 == this.iZy) {
            return true;
        }
        gft gft2 = cew2.acT();
        if (gft2 == null || gft2.hWb == null) {
            return false;
        }
        if (this.iZx != null) {
            object = this.iZt.pV(this.iZy);
            if (object == null) {
                this.iZx.ht(false);
                this.iZy = -1;
                this.iZx = null;
                return false;
            }
            this.aK(((fzv)object).hbD, ((fzv)object).hbD + ((fzv)object).aZP());
            this.fxt.iK("");
            this.iZx = null;
            this.iZy = -1;
            n2 = this.iZt.s(sFPoint);
        } else {
            cew2.ht(true);
        }
        object = (bie)gft2.hWb;
        ArrayList arrayList = kvs.cgy();
        this.aK.a(gft2, (inm)object, (List)arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('^');
        stringBuilder.append('S');
        stringBuilder.append(((inm)object).bHf());
        for (Object object2 : arrayList) {
            stringBuilder.append('\u00a7');
            stringBuilder.append(((az)object2).a(this.aK));
        }
        stringBuilder.append('^');
        String string = stringBuilder.toString();
        this.aK(n2, n2);
        this.fxt.iK(string);
        if (!bl2) {
            for (Object object2 = this.aFV(); object2 != null; object2 = ((eqi)object2).aFV()) {
                if (!(object2 instanceof egc)) continue;
                ((egc)object2).aGt();
                break;
            }
            this.aGt();
        }
        if (bl2) {
            this.iZy = n2;
            this.iZx = cew2;
            return true;
        }
        cew2.ht(false);
        this.iZy = -1;
        this.iZx = null;
        return false;
    }

    public final boolean a(fzj fzj2, boolean bl2) {
        Object object;
        SFPoint sFPoint = this.aFW();
        int n2 = this.iZt.s(sFPoint);
        if (bl2 && n2 == this.iZy) {
            return true;
        }
        if (this.iZx != null) {
            object = this.iZt.pV(this.iZy);
            if (object == null) {
                this.iZx.ht(false);
                this.iZy = -1;
                this.iZx = null;
                return false;
            }
            this.aK(((fzv)object).hbD, ((fzv)object).hbD + ((fzv)object).aZP());
            this.fxt.iK("");
            this.iZx = null;
            this.iZy = -1;
            n2 = this.iZt.s(sFPoint);
        } else {
            fzj2.ht(true);
        }
        object = fzj2.aZr();
        aur aur2 = (aur)((clk)object).hWb;
        ArrayList arrayList = kvs.cgy();
        this.aK.a((lqj)object, aur2, (List)arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('^');
        stringBuilder.append('O');
        stringBuilder.append(aur2.bHf());
        for (az az2 : arrayList) {
            stringBuilder.append('\u00a7');
            stringBuilder.append(az2.a(this.aK));
        }
        stringBuilder.append('^');
        String string = stringBuilder.toString();
        this.aK(n2, n2);
        if (!this.fxt.iK(string)) {
            fzj2.ht(false);
            return false;
        }
        if (bl2) {
            this.iZy = n2;
            this.iZx = fzj2;
            return true;
        }
        fzj2.ht(false);
        this.iZy = -1;
        this.iZx = null;
        return false;
    }

    private void bHx() {
        if (this.fxn != this.fxo) {
            int n2 = this.fxn < this.fxo ? this.fxn : this.fxo;
            int n3 = this.fxn > this.fxo ? this.fxn : this.fxo;
            this.fxt.t(n3, false);
            this.fxt.iK("^I0^");
            this.fxt.t(n2, false);
            this.fxt.iK("^I1^");
            this.fxt.t(n2, false);
        } else {
            fzv fzv2 = this.iZt.pV(this.fxn);
            boolean bl2 = false;
            if (fzv2 == null && this.fxn > 0) {
                fzv2 = this.iZt.pV(this.fxn - 1);
            }
            if (fzv2 != null) {
                bl2 = fzv2.axJ.erd;
            }
            if (bl2) {
                this.fxt.iK("^I0^");
            } else {
                this.fxt.iK("^I1^");
            }
        }
    }

    private void bHy() {
        if (this.fxn != this.fxo) {
            int n2 = this.fxn < this.fxo ? this.fxn : this.fxo;
            int n3 = this.fxn > this.fxo ? this.fxn : this.fxo;
            this.fxt.t(n3, false);
            this.fxt.iK("^W" + this.iZt.ffk.erc + '^');
            this.fxt.t(n2, false);
            this.fxt.iK("^W1^");
            this.fxt.t(n2, false);
        } else {
            fzv fzv2 = this.iZt.pV(this.fxn);
            boolean bl2 = false;
            if (fzv2 == null && this.fxn > 0) {
                fzv2 = this.iZt.pV(this.fxn - 1);
            }
            if (fzv2 != null) {
                boolean bl3 = bl2 = fzv2.axJ.erc != this.iZt.ffk.erc;
            }
            if (bl2) {
                this.fxt.iK("^W" + this.iZt.ffk.erc + '^');
            } else {
                this.fxt.iK("^W1^");
            }
        }
    }

    private void bHz() {
        int n2 = this.fxn < this.fxo ? this.fxn : this.fxo;
        this.aK(n2, n2);
        this.fxt.iK("^N^");
    }

    private String U(SFColorRGBA sFColorRGBA) {
        String string = Integer.toHexString(sFColorRGBA.getColor().getRGB()).substring(2);
        while (string.length() < 6) {
            string = "0" + string;
        }
        return "^C" + string + '^';
    }

    private void bHA() {
        this.iZz.hLf.a(false, this.iZE);
        if (this.iZz.hLe == null) {
            return;
        }
        String string = this.U(this.iZz.hLe);
        fzv fzv2 = this.iZt.pV(this.fxn < this.fxo ? this.fxn : this.fxo);
        String string2 = fzv2 == null ? this.U(this.iZt.ffj) : this.U(fzv2.Color);
        if (this.fxn != this.fxo) {
            int n2 = this.fxn < this.fxo ? this.fxn : this.fxo;
            int n3 = this.fxn > this.fxo ? this.fxn : this.fxo;
            this.fxt.t(n3, false);
            this.fxt.iK(string2);
            this.fxt.t(n2, false);
            this.fxt.iK(string);
            this.fxt.t(n2, false);
        } else {
            this.fxt.iK(string);
        }
        this.aGt();
    }

    private void bHB() {
        this.aK.bzI.aGR();
        egc egc2 = this.aK.bzI.aGP();
        SFPoint sFPoint = this.w(this.iZt.pW(this.fxn).getLocation());
        sFPoint = new SFPoint(sFPoint.X, sFPoint.Y - egc2.getHeight());
        egc2.x(sFPoint);
        this.iZz = (gwg)egc2.bTL();
        this.iZz.hLf.a(true, this.iZE);
    }

    static /* synthetic */ dsj a(ins ins2) {
        return ins2.fwJ;
    }

    static /* synthetic */ att b(ins ins2) {
        return ins2.fwI;
    }

    static /* synthetic */ void a(ins ins2, SFDirection1D sFDirection1D, boolean bl2, boolean bl3) {
        ins2.b(sFDirection1D, bl2, bl3);
    }

    static /* synthetic */ void a(ins ins2, int n2, boolean bl2) {
        ins2.I(n2, bl2);
    }

    static /* synthetic */ boolean c(ins ins2) {
        return ins2.fxp;
    }

    static /* synthetic */ void a(ins ins2, boolean bl2) {
        ins2.hC(bl2);
    }

    static /* synthetic */ void d(ins ins2) {
        ins2.aHh();
    }

    static /* synthetic */ void e(ins ins2) {
        ins2.aHi();
    }

    static /* synthetic */ fbm f(ins ins2) {
        return ins2.fxt;
    }

    static /* synthetic */ void g(ins ins2) {
        ins2.bHx();
    }

    static /* synthetic */ void h(ins ins2) {
        ins2.bHy();
    }

    static /* synthetic */ void i(ins ins2) {
        ins2.bHz();
    }

    static /* synthetic */ void j(ins ins2) {
        ins2.bHB();
    }

    static /* synthetic */ void k(ins ins2) {
        ins2.bHA();
    }

    static /* synthetic */ void a(ins ins2, char c2) {
        ins2.c(c2);
    }

    static /* synthetic */ eys l(ins ins2) {
        return ins2.fwD;
    }

    static /* synthetic */ eys m(ins ins2) {
        return ins2.fwE;
    }

    static /* synthetic */ String n(ins ins2) {
        return ins2.ffm;
    }

    static /* synthetic */ boolean a(ins ins2, String string) {
        return ins2.io(string);
    }

    static /* synthetic */ boolean o(ins ins2) {
        return ins2.Initialized;
    }

    static /* synthetic */ int p(ins ins2) {
        return ins2.fxn;
    }

    static /* synthetic */ int q(ins ins2) {
        return ins2.fxo;
    }

    static /* synthetic */ boolean a(ins ins2, int n2, int n3) {
        return ins2.aK(n2, n3);
    }

    static /* synthetic */ int a(ins ins2, int n2) {
        ins2.fxn = n2;
        return ins2.fxn;
    }

    static /* synthetic */ boolean r(ins ins2) {
        return ins2.fxq;
    }

    static /* synthetic */ boolean b(ins ins2, boolean bl2) {
        ins2.fxq = bl2;
        return ins2.fxq;
    }
}

