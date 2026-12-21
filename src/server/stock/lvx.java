// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class lvx
extends alc {
    private final hcz lzw;
    private boolean Initialized;
    private int Tw;
    private double inh;
    private int lzx;
    private double dzY;
    private double dzZ;
    private double lzy;
    private double lzz;
    private final double KW;

    public lvx(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, double d2, double d3, double d4) {
        super(hnf2, string, sFPoint, sFSize);
        assert (d2 <= d4);
        assert (d4 <= d3);
        this.lzw = null;
        this.dzY = d2;
        this.dzZ = d3;
        this.lzy = d4;
        this.lzz = this.ck(this.lzy);
        this.KW = 1.0;
    }

    public final double bpe() {
        return this.dzY;
    }

    public final double bpf() {
        return this.dzZ;
    }

    public final boolean K(float f2, float f3) {
        assert (f2 <= f3);
        if ((double)f2 == this.dzY && (double)f3 == this.dzZ) {
            return false;
        }
        this.dzY = f2;
        this.dzZ = f3;
        this.lzz = this.ck(this.lzy);
        if (this.Initialized) {
            this.brx();
        }
        return true;
    }

    public final double aci() {
        return this.lzy;
    }

    public final boolean aP(double d2) {
        this.lzy = d2;
        if ((d2 = this.ck(d2)) == this.lzz) {
            return false;
        }
        this.lzz = d2;
        if (this.Initialized) {
            this.lW();
        }
        return true;
    }

    public final boolean d(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        double d2 = this.lzy + this.KW * (double)sFDirection1D.SignValue;
        return this.aP(d2);
    }

    public final boolean cru() {
        return this.lzy <= this.dzY;
    }

    public final boolean crv() {
        return this.lzy >= this.dzZ;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        super.cL();
        this.refresh();
    }

    protected void crw() {
        this.refresh();
    }

    protected void brw() {
        this.crz();
        this.refresh();
    }

    protected void lW() {
        this.crz();
        if (this.lzw != null) {
            this.lzw.w();
        }
    }

    protected void brx() {
        this.cry();
        this.lW();
    }

    protected abstract void nh();

    private void refresh() {
        this.nh();
    }

    protected final int crx() {
        return this.Tw;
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
        this.cry();
        return true;
    }

    private void cry() {
        double d2 = this.dzZ - this.dzY;
        double d3 = (double)this.Tw / d2;
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            d3 = 0.0;
        }
        assert (d3 >= 0.0);
        if (hkv.d(d3, this.inh)) {
            return;
        }
        this.inh = d3;
        this.brw();
    }

    protected final double LU(int n2) {
        assert (n2 >= 0);
        assert (n2 < this.Tw);
        double d2 = (double)n2 / this.inh + this.dzY;
        assert (d2 >= this.dzY);
        assert (d2 <= this.dzZ);
        return d2;
    }

    protected final int cj(double d2) {
        assert (d2 >= this.dzY);
        assert (d2 <= this.dzZ);
        int n2 = (int)Math.round((d2 - this.dzY) * this.inh);
        assert (n2 >= 0);
        assert (n2 <= this.Tw);
        return n2;
    }

    private void crz() {
        int n2 = this.cj(this.lzz);
        if (n2 == this.lzx) {
            return;
        }
        this.lzx = n2;
        this.crw();
    }

    protected final int crA() {
        return this.lzx;
    }

    private double ck(double d2) {
        d2 = Math.max(d2, this.dzY);
        d2 = Math.min(d2, this.dzZ);
        return d2;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

