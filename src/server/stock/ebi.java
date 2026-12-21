// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ebi {
    private SFVector3 fdm;
    private float wB;
    private float Duration;
    private float fdn;
    private float fdo;
    private SFVector3 fdp;
    private SFVector3 fdq = new SFVector3();
    private boolean aAG = false;

    public void fs(float f2) {
        this.aAG = true;
        this.fdn = f2 + this.Duration;
        this.fdo = f2 + 1.0f / this.wB;
    }

    public void a(float f2, SFVector3 sFVector3, float f3, float f4) {
        assert (f3 > 0.0f);
        assert (f4 > 0.0f);
        this.fdm = sFVector3;
        this.wB = f3;
        this.Duration = f4;
        this.fdn = f2 + f4;
        this.fdp = sFVector3;
        this.fdo = f2 + 0.1f;
        this.fdq.nullify();
    }

    public SFVector3 m(float f2, float f3) {
        assert (this.wB > 0.0f);
        assert (this.Duration > 0.0f);
        if (this.wB <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f3 <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f2 <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f2 > this.fdo) {
            this.fdo = f2 + 1.0f / this.wB;
            if (Float.isInfinite(this.fdo) || Float.isNaN(this.fdo)) {
                this.fdo = Float.MAX_VALUE;
            }
            this.fdq = ejk.aDK();
            this.fdq.x *= this.fdp.x;
            this.fdq.y *= this.fdp.y;
            this.fdq.z *= this.fdp.z;
        }
        if (f2 <= 0.0f) {
            return new SFVector3(0.0f, 0.0f, 0.0f);
        }
        float f4 = (this.fdn - f2) / this.Duration;
        if (f4 <= 1.0E-5f) {
            return new SFVector3(0.0f, 0.0f, 0.0f);
        }
        float f5 = this.wB / f4;
        f4 *= f4;
        float f6 = f2 * f5;
        if (Float.isInfinite(f4) || Float.isInfinite(f6) || Float.isNaN(f4) || Float.isNaN(f6)) {
            return new SFVector3();
        }
        f4 *= (float)Math.sin(f6);
        float f7 = this.Duration * this.wB;
        if (!(izc.s(f7, 0.0f, 1.0E-4f) || Float.isInfinite(f7) || Float.isNaN(f7))) {
            SFVector3 sFVector3 = new SFVector3(this.fdp);
            sFVector3.multiply(f3 / f7);
            this.fdp.subtract(sFVector3);
        }
        this.fdq.multiply(f4);
        return this.fdq;
    }

    public SFVector3 azK() {
        return this.fdm;
    }

    public void aC(SFVector3 sFVector3) {
        this.fdm = sFVector3;
        this.aD(new SFVector3(this.fdm));
    }

    public SFVector3 azL() {
        return this.fdp;
    }

    public void aD(SFVector3 sFVector3) {
        this.fdp = sFVector3;
    }

    public float getDuration() {
        return this.Duration;
    }

    public void setDuration(float f2) {
        assert (f2 > 0.0f);
        this.Duration = f2;
    }

    public float azM() {
        return this.wB;
    }

    public void ft(float f2) {
        assert (f2 > 0.0f);
        this.wB = f2;
    }

    public SFVector3 azN() {
        return this.fdq;
    }

    public void aE(SFVector3 sFVector3) {
        this.fdq = sFVector3;
    }

    public float azO() {
        return this.fdo;
    }

    public void fu(float f2) {
        this.fdo = f2;
    }

    public float azP() {
        return this.fdn;
    }

    public void fv(float f2) {
        this.fdn = f2;
    }

    public boolean isStarted() {
        return this.aAG;
    }

    public void setStarted(boolean bl2) {
        this.aAG = bl2;
    }
}

