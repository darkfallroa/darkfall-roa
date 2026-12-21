// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kun
extends kay {
    private final ndk bafy;
    private boolean Initialized;
    private int bafz;
    private double baga;
    private int bagb;
    private double axet;
    private double axeu;
    private double bagc;
    private double bagd;
    private final double bage;

    public kun(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, double d, double d2, double d3) {
        super(kbr2, string, sFPoint, sFSize);
        assert (d <= d3);
        assert (d3 <= d2);
        this.bafy = null;
        this.axet = d;
        this.axeu = d2;
        this.bagc = d3;
        this.bagd = this.ahp(this.bagc);
        this.bage = 1.0;
    }

    public final double pns() {
        return this.axet;
    }

    public final double pnt() {
        return this.axeu;
    }

    public final boolean abh(float f, float f2) {
        assert (f <= f2);
        if ((double)f == this.axet && (double)f2 == this.axeu) {
            return false;
        }
        this.axet = f;
        this.axeu = f2;
        this.bagd = this.ahp(this.bagc);
        if (this.Initialized) {
            this.pnz();
        }
        return true;
    }

    public final double pnu() {
        return this.bagc;
    }

    public final boolean ahn(double d) {
        this.bagc = d;
        if ((d = this.ahp(d)) == this.bagd) {
            return false;
        }
        this.bagd = d;
        if (this.Initialized) {
            this.mtz();
        }
        return true;
    }

    public final boolean aac(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        double d = this.bagc + this.bage * (double)sFDirection1D.SignValue;
        return this.ahn(d);
    }

    public final boolean pnv() {
        return this.bagc <= this.axet;
    }

    public final boolean pnw() {
        return this.bagc >= this.axeu;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.imx();
    }

    protected void pnx() {
        this.imx();
    }

    protected void pny() {
        this.poc();
        this.imx();
    }

    protected void mtz() {
        this.poc();
        if (this.bafy != null) {
            this.bafy.observeEvent();
        }
    }

    protected void pnz() {
        this.pob();
        this.mtz();
    }

    protected abstract void lzv();

    private void imx() {
        this.lzv();
    }

    protected final int poa() {
        return this.bafz;
    }

    protected final boolean dhg(int n) {
        assert (n >= 0);
        if (n == 0) {
            n = 1;
        }
        if (n == this.bafz) {
            return false;
        }
        this.bafz = n;
        this.pob();
        return true;
    }

    private void pob() {
        double d = this.axeu - this.axet;
        double d2 = (double)this.bafz / d;
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            d2 = 0.0;
        }
        assert (d2 >= 0.0);
        if (nfi.aak(d2, this.baga)) {
            return;
        }
        this.baga = d2;
        this.pny();
    }

    protected final double dhh(int n) {
        assert (n >= 0);
        assert (n < this.bafz);
        double d = (double)n / this.baga + this.axet;
        assert (d >= this.axet);
        assert (d <= this.axeu);
        return d;
    }

    protected final int aho(double d) {
        assert (d >= this.axet);
        assert (d <= this.axeu);
        int n = (int)Math.round((d - this.axet) * this.baga);
        assert (n >= 0);
        assert (n <= this.bafz);
        return n;
    }

    private void poc() {
        int n = this.aho(this.bagd);
        if (n == this.bagb) {
            return;
        }
        this.bagb = n;
        this.pnx();
    }

    protected final int pod() {
        return this.bagb;
    }

    private double ahp(double d) {
        d = Math.max(d, this.axet);
        d = Math.min(d, this.axeu);
        return d;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

