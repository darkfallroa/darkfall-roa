// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class fzj
extends hgi
implements ajy,
lab {
    private final fow haI;
    private final hcz haJ = new iuy(this);
    private final hcz haK = new iuz(this);
    private final hcz haL = new iuw(this);
    private final hcz haM = new iux(this);
    private boolean Initialized;
    private int jW;
    private kca haN;
    private asr haO;

    public fzj(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, clk clk2, aur aur2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        super(bcs2, string, sFPoint, sFSize, clk2, aur2, bl2, bl3, bl4);
        assert (clk2 == null || clk2.hWb == aur2);
        this.haI = this.jP(bl5);
    }

    public final aur agc() {
        return (aur)this.hWb;
    }

    public final clk aZr() {
        return (clk)this.fgo;
    }

    public final boolean a(fzj fzj2, boolean bl2) {
        alc alc2 = this.aFV();
        if (!(alc2 instanceof eio)) {
            return false;
        }
        if (this.hWb.d(fzj2.hWb) && this.agc().zu()) {
            if (!bl2) {
                if (this.aZB()) {
                    this.cN().b(fzj2.aZr(), this.aZr());
                } else {
                    this.cN().a(fzj2.aZr(), (eio)this.aFV(), this.aFW(), -1);
                }
                eio eio2 = (eio)this.aFV();
                fzj2.b(eio2);
            }
            return true;
        }
        return false;
    }

    public final SFRectangle aZs() {
        SFRectangle sFRectangle = this.aGe();
        SFRectangle sFRectangle2 = this.hWb.kV();
        sFRectangle.X -= sFRectangle2.X;
        sFRectangle.Y -= sFRectangle2.Y;
        sFRectangle2 = this.hWb.kW();
        sFRectangle.X += sFRectangle2.X;
        sFRectangle.Y += sFRectangle2.Y;
        sFRectangle.W = sFRectangle2.W;
        sFRectangle.H = sFRectangle2.H;
        return sFRectangle;
    }

    public void aZt() {
        clk clk2 = this.aZr();
        if (clk2 == null) {
            return;
        }
        if (!clk2.agc().zv()) {
            return;
        }
        SFRectangle sFRectangle = this.do();
        sFRectangle = this.fvt.btg().a((eqi)this, sFRectangle);
        this.haO = new asr(this.cM(), null, sFRectangle.getLocation(), sFRectangle.getSize(), clk2.agg(), this.haL);
        this.fvt.a("label edit modality", (eqi)this.haO);
        this.haO.aGt();
        this.jO(true);
    }

    @Override
    public final void a(clk clk2, int n2, int n3, SFPoint sFPoint) {
        assert (kax.bz(sFPoint));
        this.cN().a(clk2, n2, this.aZr(), n3);
    }

    @Override
    public boolean a(eqi eqi2) {
        if (!(eqi2 instanceof fzj)) {
            return false;
        }
        fzj fzj2 = (fzj)eqi2;
        return this.agc().d(fzj2.agc()) && fzj2.agc().zu();
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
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
        if (this.haN != null) {
            this.aZv();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void dk() {
        super.dk();
    }

    @Override
    protected boolean b(alc alc2, boolean bl2) {
        boolean bl3;
        if (!super.b(alc2, bl2)) {
            return false;
        }
        alc alc3 = this.cM().bAE.acA();
        boolean bl4 = bl3 = this.c(alc2) && this.agc().zu() && this.aZr().eo() > 1;
        if (alc2 instanceof fzj) {
            Object object;
            if (alc3 instanceof eio && alc2.aFV() instanceof eio) {
                object = ((eio)this.cM().bAE.acA()).fhC;
                eis eis2 = ((eio)alc2.aFV()).fhC;
                if (!this.aZr().agc().a((eis)object, eis2, bl3)) {
                    return false;
                }
            }
            if (bl3 && !bl2) {
                this.a(alc2, this.cM().aFW(), eab.eOK, true);
                return false;
            }
            object = (fzj)alc2;
            return ((fzj)object).a(this, bl2);
        }
        if (alc2 instanceof eio) {
            Object object;
            if (alc3 instanceof eio && (alc3 != alc2 || bl3)) {
                object = ((eio)alc3).fhC;
                eis eis3 = ((eio)alc2).fhC;
                if (!this.aZr().agc().a((eis)object, eis3, bl3)) {
                    return false;
                }
            }
            object = (eio)alc2;
            return ((eio)object).a(this, bl2, bl3);
        }
        if (alc2 instanceof aks) {
            if (bl3 && !bl2) {
                this.a(alc2, this.cM().aFW(), eab.eOM, true);
                return false;
            }
            return ((aks)alc2).a(this, bl2);
        }
        if (alc2 instanceof ins) {
            ins ins2 = (ins)alc2;
            return ins2.a(this, bl2);
        }
        if (alc2 instanceof hlw) {
            hlw hlw2 = (hlw)alc2;
            return hlw2.a(this, bl2);
        }
        if (alc2 instanceof gmj) {
            gmj gmj2 = (gmj)alc2;
            return gmj2.a(this, bl2);
        }
        if (alc2 instanceof brs) {
            brs brs2 = (brs)alc2;
            return brs2.a(this, bl2);
        }
        assert (false);
        return false;
    }

    @Override
    protected void acU() {
        super.acU();
        this.refresh();
    }

    @Override
    protected boolean dm() {
        return this.fgo != null && this.fgo.isConstructed() && this.fgo.isEnabled();
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqs;
    }

    @Override
    protected hbe dn() {
        if (this.fgo == null || !this.fgo.isConstructed()) {
            return null;
        }
        return this.fgo.agg();
    }

    @Override
    protected void di() {
        assert (this.Initialized);
        super.di();
        if (this.aZr() != null) {
            this.cM().b(this.aZr());
        }
    }

    protected void aZu() {
        if (this.haI == null) {
            return;
        }
        String string = Integer.toString(this.jW);
        this.haI.D(string);
        SFSize sFSize = this.fvt.b(this.haI.aSj().axJ, string);
        this.haI.e(sFSize);
        SFPoint sFPoint = this.haI.aFX();
        int n2 = Math.max(this.getWidth(), sFPoint.X + sFSize.W);
        int n3 = Math.max(this.getHeight(), sFPoint.Y + sFSize.H);
        SFSize sFSize2 = new SFSize(n2, n3);
        this.e(sFSize2);
    }

    protected final void a(alc alc2, SFPoint sFPoint, hbe hbe2, boolean bl2) {
        assert (this.haN == null);
        assert (alc2 instanceof lab);
        pv pv2 = new pv(this.aZr(), alc2, this.cM().bAE.acC());
        esd esd2 = new esd(this.cM(), null, SFPoint.ZERO, eab.eVV.h(), this.aZr().eo(), pv2, this.haJ, bl2);
        fkr fkr2 = this.cM().byE;
        SFSize sFSize = esd2.getSize().h(fkr2.ggb.iWk.Tl.bIy());
        this.haN = new egc(this.cM(), (String)null, new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2), sFSize, fkr2, new kfn(hbe2), new coz(this.haJ));
        this.haN.y(esd2);
        this.fvt.a("Split Prompt", (eqi)this.haN);
        this.haN.aGt();
        this.haN.aFV().a((eqi)this.haN, (float)this.fvt.bta());
        this.jN(true);
    }

    private void jN(boolean bl2) {
        this.haN.aFO().a(bl2, this.haK);
    }

    private boolean c(alc alc2) {
        return this.fvt.bsU() && alc2 instanceof lab;
    }

    private void refresh() {
        int n2;
        if (this.agc().zu() && this.aZr() != null && (n2 = this.aZr().eo()) != this.jW) {
            this.jW = n2;
            this.aZu();
        }
    }

    private void aZv() {
        assert (this.haN != null);
        this.fvt.v(this.haN);
        assert (this.haN == null);
    }

    private void aZw() {
        esd esd2 = (esd)this.haN.bTL();
        pv pv2 = (pv)esd2.aHR();
        int n2 = esd2.eo();
        int n3 = pv2.KN.eo();
        this.aZv();
        if (n2 != 0) {
            n3 -= n2;
            eqi eqi2 = pv2.KO;
            assert (eqi2 instanceof lab);
            ((lab)((Object)eqi2)).a(pv2.KN, n3, n2, pv2.KP);
        }
    }

    private void aZx() {
        assert (this.haO != null);
        this.aZA();
        this.aZz();
    }

    private void aZy() {
        assert (this.haO != null);
        this.aZA();
        this.jO(false);
        this.haO = null;
    }

    private void aZz() {
        assert (this.haO != null);
        this.fvt.v(this.haO);
        assert (this.haO == null);
    }

    private void jO(boolean bl2) {
        this.haO.aFO().a(bl2, this.haM);
        this.hP.ht(bl2);
    }

    private void aZA() {
        String string = this.haO.Dq();
        if (!string.equals(this.fgo.agg()) && this.aFV() != null) {
            ((eio)this.aFV()).fhC.a(this.aZr(), string);
        }
    }

    private fow jP(boolean bl2) {
        if (!this.agc().zu() || this.aZr() == null || bl2) {
            return null;
        }
        SFPoint sFPoint = new SFPoint(this.getWidth() * 2 / 3, this.getHeight() * 2 / 3);
        fow fow2 = new fow(this.fvt, null, sFPoint, new SFSize(16, 16), this.cM().kDu, "");
        this.c((eqi)fow2);
        return fow2;
    }

    private boolean aZB() {
        eis eis2 = ((eio)this.aFV()).fhC;
        return eis2.fnV;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ kca b(fzj fzj2) {
        return fzj2.haN;
    }

    static /* synthetic */ void c(fzj fzj2) {
        fzj2.aZw();
    }

    static /* synthetic */ void b(fzj fzj2, boolean bl2) {
        fzj2.jN(bl2);
    }

    static /* synthetic */ kca a(fzj fzj2, kca kca2) {
        fzj2.haN = kca2;
        return fzj2.haN;
    }

    static /* synthetic */ void d(fzj fzj2) {
        fzj2.aZx();
    }

    static /* synthetic */ void e(fzj fzj2) {
        fzj2.aZy();
    }
}

