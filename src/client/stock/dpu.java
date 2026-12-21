// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dpu {
    private SFVector3 yph;
    private float nkt;
    private float Duration;
    private float ypi;
    private float ypj;
    private SFVector3 ypk;
    private SFVector3 ypl = new SFVector3();
    private boolean ypm = false;

    public void aoa(float f) {
        this.ypm = true;
        this.ypi = f + this.Duration;
        this.ypj = f + 1.0f / this.nkt;
    }

    public void aaa(float f, SFVector3 sFVector3, float f2, float f3) {
        assert (f2 > 0.0f);
        assert (f3 > 0.0f);
        this.yph = sFVector3;
        this.nkt = f2;
        this.Duration = f3;
        this.ypi = f + f3;
        this.ypk = sFVector3;
        this.ypj = f + 0.1f;
        this.ypl.nullify();
    }

    public SFVector3 abc(float f, float f2) {
        assert (this.nkt > 0.0f);
        assert (this.Duration > 0.0f);
        if (this.nkt <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f2 <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f <= 1.0E-6f) {
            return new SFVector3();
        }
        if (f > this.ypj) {
            this.ypj = f + 1.0f / this.nkt;
            if (Float.isInfinite(this.ypj) || Float.isNaN(this.ypj)) {
                this.ypj = Float.MAX_VALUE;
            }
            this.ypl = nsm.sve();
            this.ypl.x *= this.ypk.x;
            this.ypl.y *= this.ypk.y;
            this.ypl.z *= this.ypk.z;
        }
        if (f <= 0.0f) {
            return new SFVector3(0.0f, 0.0f, 0.0f);
        }
        float f3 = (this.ypi - f) / this.Duration;
        if (f3 <= 1.0E-5f) {
            return new SFVector3(0.0f, 0.0f, 0.0f);
        }
        float f4 = this.nkt / f3;
        f3 *= f3;
        float f5 = f * f4;
        if (Float.isInfinite(f3) || Float.isInfinite(f5) || Float.isNaN(f3) || Float.isNaN(f5)) {
            return new SFVector3();
        }
        f3 *= (float)Math.sin(f5);
        float f6 = this.Duration * this.nkt;
        if (!(nhd.aay(f6, 0.0f, 1.0E-4f) || Float.isInfinite(f6) || Float.isNaN(f6))) {
            SFVector3 sFVector3 = new SFVector3(this.ypk);
            sFVector3.multiply(f2 / f6);
            this.ypk.subtract(sFVector3);
        }
        this.ypl.multiply(f3);
        return this.ypl;
    }

    public SFVector3 jgy() {
        return this.yph;
    }

    public void afp(SFVector3 sFVector3) {
        this.yph = sFVector3;
        this.afq(new SFVector3(this.yph));
    }

    public SFVector3 jgz() {
        return this.ypk;
    }

    public void afq(SFVector3 sFVector3) {
        this.ypk = sFVector3;
    }

    public float getDuration() {
        return this.Duration;
    }

    public void setDuration(float f) {
        assert (f > 0.0f);
        this.Duration = f;
    }

    public float jha() {
        return this.nkt;
    }

    public void ajr(float f) {
        assert (f > 0.0f);
        this.nkt = f;
    }

    public SFVector3 jhb() {
        return this.ypl;
    }

    public void afr(SFVector3 sFVector3) {
        this.ypl = sFVector3;
    }

    public float jhc() {
        return this.ypj;
    }

    public void aob(float f) {
        this.ypj = f;
    }

    public float jhd() {
        return this.ypi;
    }

    public void aoc(float f) {
        this.ypi = f;
    }

    public boolean jhe() {
        return this.ypm;
    }

    public void asj(boolean bl) {
        this.ypm = bl;
    }
}

