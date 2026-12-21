// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hka
extends lvr {
    private final hcz dzX;
    public final SFDimension ajN;
    private final iiv bd = new iiv(null);
    private final bjg imW;
    private final att imX;
    private final att imY;
    private final att imZ;
    protected final jix ina;
    private final gyk inb;
    private final double dzY;
    private final double dzZ;
    private final double KW;
    private final hcz inc = new cnf(this);
    private final kii ind = new cnc(this);
    private final kii ine = new cnj(this);
    private final kii inf = new cni(this);
    private final kii ing = new cnh(this);
    private boolean Initialized;
    private int Tw;
    private double inh;
    private int ini;
    private double dAd;
    private boolean kM;

    public hka(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gyk gyk2, double d2, double d3, boolean bl2, double d4, double d5, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize, gyk2.cvK);
        int n2;
        int n3;
        int n4;
        SFPoint sFPoint2;
        SFPoint sFPoint3;
        SFSize sFSize2;
        SFSize sFSize3;
        SFPoint sFPoint4;
        assert (d2 <= d4);
        assert (d4 <= d3);
        this.inb = gyk2;
        this.dzX = hcz2;
        this.ajN = gyk2.ajN;
        if (bl2) {
            double d6 = d2;
            d2 = d3;
            d3 = d6;
        }
        this.dzY = d2;
        this.dzZ = d3;
        this.KW = d5;
        this.dAd = d4;
        bjl bjl2 = new bjl(gyk2.cvK, gyk2.cvK.aq, lex.kWs, lex.kWs, lex.kWs, lex.kWs);
        eig eig2 = new eig(this.inb.hNF);
        SFPoint sFPoint5 = new SFPoint(0, 0);
        switch (this.inb.ajN) {
            case HORIZONTAL: {
                sFPoint4 = new SFPoint(0, (this.getHeight() - this.inb.hND.ang.H) / 2);
                sFSize3 = new SFSize(this.getWidth(), this.inb.hND.ang.H);
                sFSize2 = new SFSize(3, 1);
                sFPoint3 = new SFPoint(1, 0);
                sFPoint2 = new SFPoint(2, 0);
                n4 = this.inb.hNC.ang.W;
                n3 = this.getWidth() - (this.inb.hNC.ang.W + this.inb.hNE.ang.W);
                n2 = this.inb.hNE.ang.W;
                break;
            }
            case VERTICAL: {
                sFPoint4 = new SFPoint((this.getWidth() - this.inb.hND.ang.W) / 2, 0);
                sFSize3 = new SFSize(this.inb.hND.ang.W, this.getHeight());
                sFSize2 = new SFSize(1, 3);
                sFPoint3 = new SFPoint(0, 1);
                sFPoint2 = new SFPoint(0, 2);
                n4 = this.inb.hNC.ang.H;
                n3 = this.getHeight() - (this.inb.hNC.ang.H + this.inb.hNE.ang.H);
                n2 = this.inb.hNE.ang.H;
                break;
            }
            default: {
                assert (false);
                sFPoint4 = SFPoint.ZERO;
                sFSize3 = SFSize.llm;
                sFSize2 = SFSize.llm;
                sFPoint3 = SFPoint.ZERO;
                sFPoint2 = SFPoint.ZERO;
                n4 = 0;
                n3 = 0;
                n2 = 0;
            }
        }
        this.imW = new bjg(hnf2, null, sFPoint4, sFSize3, sFSize2, sFPoint3);
        this.imW.a(this.inb.ajN, 0, n4);
        this.imW.a(this.inb.ajN, 1, n3);
        this.imW.a(this.inb.ajN, 2, n2);
        this.imW.a(this.inb.ajN.other(), 0, this.getExtent(this.inb.ajN.other()));
        this.c(this.imW);
        this.imX = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.inb.hNC);
        this.imX.b(this.inb.ane);
        this.imW.b(sFPoint5.Y, sFPoint5.X, this.imX);
        this.imY = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.inb.hND);
        this.imY.b(this.inb.ane);
        this.imW.b(sFPoint3.Y, sFPoint3.X, this.imY);
        this.imZ = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.inb.hNE);
        this.imZ.b(this.inb.ane);
        this.imW.b(sFPoint2.Y, sFPoint2.X, this.imZ);
        this.ina = new jix(hnf2, (String)null, SFPoint.ZERO, bjl2, eig2, this);
        this.c(this.ina);
    }

    public final double bpe() {
        return this.dzY;
    }

    public final double bpf() {
        return this.dzZ;
    }

    public final double aci() {
        return this.dAd;
    }

    public final boolean aP(double d2) {
        if (hkv.d(d2 = hka.d(this.dzY, d2, this.dzZ), this.dAd)) {
            return false;
        }
        this.dAd = d2;
        if (this.Initialized) {
            this.lW();
        }
        return true;
    }

    public final boolean d(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        double d2 = this.dAd + this.KW * (double)sFDirection1D.SignValue;
        return this.aP(d2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.brC();
        this.brB();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        if (!this.ina.aGp()) {
            int n2 = this.brF();
            this.zD(n2);
        }
    }

    @Override
    protected void lU() {
        assert (this.Initialized);
        super.lU();
        this.ina.pv(this.crl());
    }

    @Override
    protected void eI() {
        super.eI();
        this.brz();
        this.brA();
    }

    @Override
    protected void eH() {
        super.eH();
        this.brz();
    }

    @Override
    protected void brv() {
        this.fvt.a(this.inb.cvK.anx);
    }

    protected void eJ() {
    }

    protected void brw() {
        this.brE();
    }

    protected void lW() {
        this.brE();
        if (this.dzX != null) {
            this.dzX.w();
        }
    }

    protected void brx() {
        this.brD();
        this.lW();
    }

    protected void bry() {
        this.brB();
    }

    private void brz() {
        boolean bl2;
        assert (this.Initialized);
        boolean bl3 = bl2 = this.crn() && this.crm() || this.fvt.bth() == this.ina;
        if (bl2 == this.kM) {
            return;
        }
        this.kM = bl2;
        this.eJ();
    }

    private void brA() {
        SFColorRGBA sFColorRGBA = this.crl() ? this.inb.cvK.anw : (this.crm() || this.kM ? this.inb.cvK.aq : SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bd.T(sFColorRGBA);
    }

    private void brB() {
        int n2;
        int n3;
        int n4 = this.ini;
        switch (this.inb.ajN) {
            case HORIZONTAL: {
                n3 = this.imX.getWidth() + n4 - this.ina.getWidth() / 2;
                n2 = (this.getHeight() - this.ina.getHeight()) / 2;
                break;
            }
            case VERTICAL: {
                n3 = (this.getWidth() - this.ina.getWidth()) / 2;
                n2 = this.imX.getHeight() + n4 - this.ina.getHeight() / 2;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        this.ina.aI(n3, n2);
    }

    private void brC() {
        int n2 = this.imY.getExtent(this.inb.ajN);
        this.zE(n2);
    }

    private void zD(int n2) {
        n2 = Math.max(n2, 0);
        n2 = Math.min(n2, this.imY.getExtent(this.ajN) - 1);
        double d2 = this.zF(n2);
        this.aP(d2);
    }

    protected final boolean zE(int n2) {
        assert (n2 >= 0);
        if (n2 == 0) {
            n2 = 1;
        }
        if (n2 == this.Tw) {
            return false;
        }
        this.Tw = n2;
        this.brD();
        return true;
    }

    private void brD() {
        double d2 = this.dzZ - this.dzY;
        double d3 = (double)(this.Tw - 1) / d2;
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            d3 = 0.0;
        }
        if (hkv.d(d3, this.inh)) {
            return;
        }
        this.inh = d3;
        this.brw();
    }

    protected final double zF(int n2) {
        assert (n2 >= 0);
        assert (n2 < this.Tw);
        double d2 = this.dzY + (double)n2 / this.inh;
        d2 = hka.d(this.dzY, d2, this.dzZ);
        return d2;
    }

    protected final int aQ(double d2) {
        assert (hka.c(this.dzY, d2, this.dzZ));
        int n2 = (int)((d2 - this.dzY) * this.inh);
        assert (n2 >= 0);
        assert (n2 < this.Tw);
        return n2;
    }

    private void brE() {
        double d2 = this.aci();
        int n2 = this.aQ(d2);
        this.zG(n2);
    }

    protected int brF() {
        int n2 = this.aFW().getCoordinate(this.ajN);
        return n2 -= this.imX.getExtent(this.ajN) - 1;
    }

    private void zG(int n2) {
        if (n2 == this.ini) {
            return;
        }
        this.ini = n2;
        this.bry();
    }

    private static boolean c(double d2, double d3, double d4) {
        if (d2 > d4) {
            double d5 = d2;
            d2 = d4;
            d4 = d5;
        }
        return d2 <= d3 && d3 <= d4;
    }

    private static double d(double d2, double d3, double d4) {
        if (d2 > d4) {
            double d5 = d2;
            d2 = d4;
            d4 = d5;
        }
        if (d3 < d2) {
            d3 = d2;
        }
        if (d3 > d4) {
            d3 = d4;
        }
        return d3;
    }

    private void d(boolean bl2) {
        this.bd.a(bl2, this.imX);
        this.bd.a(bl2, this.imY);
        this.bd.a(bl2, this.imZ);
        this.imY.aFQ().a(bl2, this.inc);
        switch (this.ajN) {
            case HORIZONTAL: {
                this.a(bl2, this.inf, 37, SFKeyModifier.SetOfNone);
                this.a(bl2, this.ing, 39, SFKeyModifier.SetOfNone);
                break;
            }
            case VERTICAL: {
                this.a(bl2, this.ind, 38, SFKeyModifier.SetOfNone);
                this.a(bl2, this.ine, 40, SFKeyModifier.SetOfNone);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    static /* synthetic */ void a(hka hka2, int n2) {
        hka2.zD(n2);
    }

    static /* synthetic */ gyk a(hka hka2) {
        return hka2.inb;
    }

    static /* synthetic */ void b(hka hka2) {
        hka2.brC();
    }

    static /* synthetic */ boolean c(hka hka2) {
        return hka2.Initialized;
    }
}

