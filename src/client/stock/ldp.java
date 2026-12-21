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

public class ldp
extends koc {
    private final ndk bbnp;
    public final SFDimension bbnq;
    private final kau bbnr = new kau(null);
    private final kub bbns;
    private final kvo bbnt;
    private final kvo bbnu;
    private final kvo bbnv;
    protected final ldw bbnw;
    final ldx bbnx;
    private final double bbny;
    private final double bbnz;
    private final double bboa;
    private final ndk bbob = new ldq(this);
    private final ndn bboc = new ldr(this);
    private final ndn bbod = new lds(this);
    private final ndn bboe = new ldt(this);
    private final ndn bbof = new ldu(this);
    boolean Initialized;
    private int bafz;
    private double baga;
    private int bbog;
    private double axes;
    private boolean bbiz;

    public ldp(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldx ldx2, double d, double d2, boolean bl, double d3, double d4, ndk ndk2) {
        super(kbr2, string, sFPoint, sFSize, ldx2.bbov);
        int n;
        int n2;
        SFPoint sFPoint2;
        SFPoint sFPoint3;
        SFSize sFSize2;
        SFSize sFSize3;
        SFPoint sFPoint4;
        assert (d <= d3);
        assert (d3 <= d2);
        this.bbnx = ldx2;
        this.bbnp = ndk2;
        this.bbnq = ldx2.bbow;
        if (bl) {
            double d5 = d;
            d = d2;
            d2 = d5;
        }
        this.bbny = d;
        this.bbnz = d2;
        this.bboa = d4;
        this.axes = d3;
        lcp lcp2 = new lcp(ldx2.bbov, ldx2.bbov.azjp, njs.btwu, njs.btwu, njs.btwu, njs.btwu);
        nki nki2 = new nki(this.bbnx.bbpb);
        SFPoint sFPoint5 = new SFPoint(0, 0);
        int n3 = switch (this.bbnx.bbow) {
            case SFDimension.HORIZONTAL -> {
                sFPoint4 = new SFPoint(0, (this.ovu() - this.bbnx.bboy.btxx.H) / 2);
                sFSize3 = new SFSize(this.ovt(), this.bbnx.bboy.btxx.H);
                sFSize2 = new SFSize(3, 1);
                sFPoint3 = new SFPoint(1, 0);
                sFPoint2 = new SFPoint(2, 0);
                n2 = this.bbnx.bbox.btxx.W;
                n = this.ovt() - (this.bbnx.bbox.btxx.W + this.bbnx.bboz.btxx.W);
                yield this.bbnx.bboz.btxx.W;
            }
            case SFDimension.VERTICAL -> {
                sFPoint4 = new SFPoint((this.ovt() - this.bbnx.bboy.btxx.W) / 2, 0);
                sFSize3 = new SFSize(this.bbnx.bboy.btxx.W, this.ovu());
                sFSize2 = new SFSize(1, 3);
                sFPoint3 = new SFPoint(0, 1);
                sFPoint2 = new SFPoint(0, 2);
                n2 = this.bbnx.bbox.btxx.H;
                n = this.ovu() - (this.bbnx.bbox.btxx.H + this.bbnx.bboz.btxx.H);
                yield this.bbnx.bboz.btxx.H;
            }
            default -> {
                if (!bboh) {
                    throw new AssertionError();
                }
                sFPoint4 = SFPoint.ZERO;
                sFSize3 = SFSize.btwg;
                sFSize2 = SFSize.btwg;
                sFPoint3 = SFPoint.ZERO;
                sFPoint2 = SFPoint.ZERO;
                n2 = 0;
                n = 0;
                yield 0;
            }
        };
        this.bbns = new kub(kbr2, null, sFPoint4, sFSize3, sFSize2, sFPoint3);
        this.bbns.aac(this.bbnx.bbow, 0, n2);
        this.bbns.aac(this.bbnx.bbow, 1, n);
        this.bbns.aac(this.bbnx.bbow, 2, n3);
        this.bbns.aac(this.bbnx.bbow.other(), 0, this.aaf(this.bbnx.bbow.other()));
        this.aal(this.bbns);
        this.bbnt = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bbnx.bbox);
        this.bbnt.abw(this.bbnx.bbpa);
        this.bbns.aac(sFPoint5.Y, sFPoint5.X, this.bbnt);
        this.bbnu = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bbnx.bboy);
        this.bbnu.abw(this.bbnx.bbpa);
        this.bbns.aac(sFPoint3.Y, sFPoint3.X, this.bbnu);
        this.bbnv = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bbnx.bboz);
        this.bbnv.abw(this.bbnx.bbpa);
        this.bbns.aac(sFPoint2.Y, sFPoint2.X, this.bbnv);
        this.bbnw = new ldw(kbr2, null, SFPoint.ZERO, lcp2, nki2, this);
        this.aal(this.bbnw);
    }

    public final double put() {
        return this.bbny;
    }

    public final double puu() {
        return this.bbnz;
    }

    public final double puv() {
        return this.axes;
    }

    public final boolean aht(double d) {
        if (nfi.aak(d = ldp.aae(this.bbny, d, this.bbnz), this.axes)) {
            return false;
        }
        this.axes = d;
        if (this.Initialized) {
            this.mtz();
        }
        return true;
    }

    public final boolean aae(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        double d = this.axes + this.bboa * (double)sFDirection1D.SignValue;
        return this.aht(d);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.pva();
        this.puz();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (!this.bbnw.own()) {
            int n = this.pvd();
            this.dil(n);
        }
    }

    @Override
    protected void pju() {
        assert (this.Initialized);
        super.pju();
        this.bbnw.bga(this.pjr());
    }

    @Override
    protected void pjy() {
        super.pjy();
        this.pux();
        this.puy();
    }

    @Override
    protected void pjw() {
        super.pjw();
        this.pux();
    }

    @Override
    protected void pjz() {
        this.axfv.aaa(this.bbnx.bbov.azjq);
    }

    protected void ptm() {
    }

    protected void pny() {
        this.pvc();
    }

    protected void mtz() {
        this.pvc();
        if (this.bbnp != null) {
            this.bbnp.observeEvent();
        }
    }

    protected void pnz() {
        this.pvb();
        this.mtz();
    }

    protected void puw() {
        this.puz();
    }

    private void pux() {
        boolean bl;
        assert (this.Initialized);
        boolean bl2 = bl = this.pjt() && this.pjs() || this.axfv.ozq() == this.bbnw;
        if (bl == this.bbiz) {
            return;
        }
        this.bbiz = bl;
        this.ptm();
    }

    private void puy() {
        SFColorRGBA sFColorRGBA = this.pjr() ? this.bbnx.bbov.azjo : (this.pjs() || this.bbiz ? this.bbnx.bbov.azjp : SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bbnr.abn(sFColorRGBA);
    }

    private void puz() {
        int n;
        int n2;
        int n3 = this.bbog;
        switch (this.bbnx.bbow) {
            case HORIZONTAL: {
                n2 = this.bbnt.ovt() + n3 - this.bbnw.ovt() / 2;
                n = (this.ovu() - this.bbnw.ovu()) / 2;
                break;
            }
            case VERTICAL: {
                n2 = (this.ovt() - this.bbnw.ovt()) / 2;
                n = this.bbnt.ovu() + n3 - this.bbnw.ovu() / 2;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        this.bbnw.ahl(n2, n);
    }

    void pva() {
        int n = this.bbnu.aaf(this.bbnx.bbow);
        this.dim(n);
    }

    void dil(int n) {
        n = Math.max(n, 0);
        n = Math.min(n, this.bbnu.aaf(this.bbnq) - 1);
        double d = this.din(n);
        this.aht(d);
    }

    protected final boolean dim(int n) {
        assert (n >= 0);
        if (n == 0) {
            n = 1;
        }
        if (n == this.bafz) {
            return false;
        }
        this.bafz = n;
        this.pvb();
        return true;
    }

    private void pvb() {
        double d = this.bbnz - this.bbny;
        double d2 = (double)(this.bafz - 1) / d;
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            d2 = 0.0;
        }
        if (nfi.aak(d2, this.baga)) {
            return;
        }
        this.baga = d2;
        this.pny();
    }

    protected final double din(int n) {
        assert (n >= 0);
        assert (n < this.bafz);
        double d = this.bbny + (double)n / this.baga;
        d = ldp.aae(this.bbny, d, this.bbnz);
        return d;
    }

    protected final int ahu(double d) {
        assert (ldp.aad(this.bbny, d, this.bbnz));
        int n = (int)((d - this.bbny) * this.baga);
        assert (n >= 0);
        assert (n < this.bafz);
        return n;
    }

    private void pvc() {
        double d = this.puv();
        int n = this.ahu(d);
        this.dio(n);
    }

    protected int pvd() {
        int n = this.ovk().getCoordinate(this.bbnq);
        return n -= this.bbnt.aaf(this.bbnq) - 1;
    }

    private void dio(int n) {
        if (n == this.bbog) {
            return;
        }
        this.bbog = n;
        this.puw();
    }

    private static boolean aad(double d, double d2, double d3) {
        if (d > d3) {
            double d4 = d;
            d = d3;
            d3 = d4;
        }
        return d <= d2 && d2 <= d3;
    }

    private static double aae(double d, double d2, double d3) {
        if (d > d3) {
            double d4 = d;
            d = d3;
            d3 = d4;
        }
        if (d2 < d) {
            d2 = d;
        }
        if (d2 > d3) {
            d2 = d3;
        }
        return d2;
    }

    private void bal(boolean bl) {
        this.bbnr.aaa(bl, this.bbnt);
        this.bbnr.aaa(bl, this.bbnu);
        this.bbnr.aaa(bl, this.bbnv);
        this.bbnu.ouz().aaa(bl, this.bbob);
        switch (this.bbnq) {
            case HORIZONTAL: {
                this.aaa(bl, this.bboe, 37, SFKeyModifier.SetOfNone);
                this.aaa(bl, this.bbof, 39, SFKeyModifier.SetOfNone);
                break;
            }
            case VERTICAL: {
                this.aaa(bl, this.bboc, 38, SFKeyModifier.SetOfNone);
                this.aaa(bl, this.bbod, 40, SFKeyModifier.SetOfNone);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }
}

