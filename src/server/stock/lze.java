// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class lze {
    private float Duration = 1.0f;
    private boolean lCw = false;
    private boolean lCx = true;
    private boolean lCy = false;
    private boolean lCz = false;
    private boolean lCA = false;
    private boolean lCB = false;
    private boolean lCC = false;
    private boolean lCD = false;
    private float lCE = 0.0f;

    public float getDuration() {
        return this.Duration;
    }

    public void setDuration(float f2) {
        this.Duration = f2;
    }

    public boolean csm() {
        return this.lCw;
    }

    public void pz(boolean bl2) {
        this.lCw = bl2;
    }

    public boolean csn() {
        return this.lCx;
    }

    public void pA(boolean bl2) {
        this.lCx = bl2;
    }

    public boolean cso() {
        return this.lCy;
    }

    public void pB(boolean bl2) {
        this.lCy = bl2;
    }

    public boolean csp() {
        return this.lCz;
    }

    public void pC(boolean bl2) {
        this.lCz = bl2;
    }

    public boolean csq() {
        return this.lCA;
    }

    public void pD(boolean bl2) {
        this.lCA = bl2;
    }

    public boolean csr() {
        return this.lCB;
    }

    public void pE(boolean bl2) {
        this.lCB = bl2;
    }

    public boolean css() {
        return this.lCC;
    }

    public void pF(boolean bl2) {
        this.lCC = bl2;
    }

    public boolean cst() {
        return this.lCD;
    }

    public void pG(boolean bl2) {
        this.lCD = bl2;
    }

    public float csu() {
        return this.lCE;
    }

    public void km(float f2) {
        this.lCE = f2;
    }

    public final void doTick(SFGameTime sFGameTime) {
        this.doEffect();
    }

    private void doEffect() {
    }

    public abstract void Sx();

    public abstract lze Sy();

    public abstract int Sw();

    protected void a(lze lze2) {
        lze2.setDuration(this.Duration);
        lze2.pz(this.lCw);
        lze2.pA(this.lCx);
        lze2.pB(this.lCy);
        lze2.pC(this.lCz);
        lze2.pD(this.lCA);
        lze2.pE(this.lCB);
        lze2.pF(this.lCC);
        lze2.pG(this.lCD);
        lze2.km(this.lCE);
    }

    protected float csv() {
        return this.Duration / (float)(this.Sw() - 1);
    }

    protected final int kn(float f2) {
        assert (f2 >= 0.0f && f2 <= this.Duration);
        int n2 = this.Sw();
        return (int)Math.floor((float)(n2 - 1) * f2 / this.Duration);
    }

    protected final float A(int n2, float f2) {
        assert (n2 >= 0 && n2 < this.Sw());
        assert (f2 >= 0.0f && f2 <= this.Duration);
        float f3 = this.csv();
        float f4 = (float)n2 * f3;
        float f5 = (float)(n2 + 1) * f3;
        return (f2 - f4) / (f5 - f4);
    }

    protected final float a(int n2, float f2, float f3, float f4) {
        float f5 = this.A(n2, f4);
        return this.E(f5, f2, f3);
    }

    private float E(float f2, float f3, float f4) {
        float f5 = f3 + f4;
        if ((double)f5 == 0.0) {
            return f2;
        }
        if ((double)f5 > 1.0) {
            f3 /= f5;
            f4 /= f5;
        }
        float f6 = (float)(1.0 / (2.0 - (double)f3 - (double)f4));
        if (f2 < f3) {
            return f6 / f3 * f2 * f2;
        }
        if ((double)f2 > 1.0 - (double)f4) {
            return (float)((2.0 - (double)(f6 / f4 * f2)) * (double)f2);
        }
        return (float)((double)f6 * (2.0 * (double)f2 - (double)f3));
    }
}

