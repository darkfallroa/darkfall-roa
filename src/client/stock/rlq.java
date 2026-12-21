// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rlq {
    public static final int cnuh = 0;
    public static final int cnui = 1;
    public static final int cnuj = 2;
    public static final int cnuk = 3;
    private static final float cnul = 0.3f;
    private boolean cnum = false;
    private float cnun;
    private float cnuo;
    private float Speed = 0.0f;
    private boolean rlz = false;
    private boolean cdfi = false;
    private float cnup = 0.0f;
    private float cnuq = -1.0f;
    private boolean cdfe = false;
    private float cdfj = 0.0f;
    private int jej = 1;
    private boolean cnur = false;
    private float cnus;
    private float cnut;
    private float cnuu;
    private float cnuv;

    public void aaa(float f, float f2, double d, float f3, float f4) {
        float f5;
        float f6;
        if (this.cnum && d > 0.0) {
            f6 = f - this.cnun;
            f5 = f2 - this.cnuo;
            float f7 = (float)Math.sqrt(f6 * f6 + f5 * f5);
            float f8 = (float)((double)f7 / d);
            if (f7 > 5.0f && f8 > 30.0f) {
                this.Speed = 0.0f;
                this.rlz = false;
                this.cnur = false;
                this.cdfi = false;
                this.cnun = f;
                this.cnuo = f2;
                this.acp(f, f2);
                return;
            }
            this.Speed += (f8 - this.Speed) * 0.3f;
            if (this.rlz) {
                if (this.Speed < 0.15f) {
                    this.rlz = false;
                }
            } else if (this.Speed > 0.4f) {
                this.rlz = true;
            }
            if (f8 > 0.05f && f7 > 0.0f) {
                float f9 = f6 / f7;
                float f10 = f5 / f7;
                if (!this.cdfi) {
                    this.cnup = f9;
                    this.cnuq = f10;
                    this.cdfi = true;
                } else {
                    this.cnup += (f9 - this.cnup) * 0.15f;
                    this.cnuq += (f10 - this.cnuq) * 0.15f;
                    float f11 = (float)Math.sqrt(this.cnup * this.cnup + this.cnuq * this.cnuq);
                    if (f11 > 1.0E-4f) {
                        this.cnup /= f11;
                        this.cnuq /= f11;
                    }
                }
            }
        }
        this.cnun = f;
        this.cnuo = f2;
        this.cnum = true;
        if (!this.cdfe) {
            f6 = f3 - f;
            f5 = f4 - f2;
            this.cdfj = f6 * f6 + f5 * f5 > 1.0E-4f ? (float)Math.atan2(f6, f5) - 1.2f : 0.0f;
            this.cdfe = true;
        } else if (this.rlz && this.cdfi && d > 0.0) {
            double d2;
            double d3;
            f6 = (float)Math.atan2(-this.cnup, -this.cnuq);
            if (!this.cnur) {
                double d4 = this.cdfj + (float)this.jej * 1.2f;
                this.jej = rlq.amg(d4 - (double)f6) >= 0.0 ? 1 : -1;
                this.cdfj = (float)rlq.amg(d4 - (double)((float)this.jej * 1.2f));
            }
            if ((d3 = rlq.amg(f6 - this.cdfj)) > (d2 = 1.5707963267948966 * d)) {
                d3 = d2;
            }
            if (d3 < -d2) {
                d3 = -d2;
            }
            this.cdfj = (float)rlq.amg((double)this.cdfj + d3);
        }
        this.cnur = this.rlz;
        this.acp(f, f2);
    }

    private void acp(float f, float f2) {
        double d = this.cdfj + (float)this.jej * 1.2f;
        this.cnus = f + (float)Math.sin(d) * 2.0f;
        this.cnut = f2 + (float)Math.cos(d) * 2.0f;
        this.cnuu = this.cnus + this.cnup * 1.5f;
        this.cnuv = this.cnut + this.cnuq * 1.5f;
    }

    public int acq(float f, float f2) {
        float f3 = this.cnus - f;
        float f4 = this.cnut - f2;
        float f5 = (float)Math.sqrt(f3 * f3 + f4 * f4);
        if (!this.rlz) {
            if (f5 <= 0.8f) {
                return 0;
            }
            return f5 > 3.0f ? 2 : 1;
        }
        float f6 = -f3 * this.cnup + -f4 * this.cnuq;
        if (f6 > 1.5f) {
            return 0;
        }
        if (f5 > 7.0f) {
            return 3;
        }
        if (f5 > 3.0f || this.Speed > 3.5f) {
            return 2;
        }
        return 1;
    }

    public boolean wyx() {
        return this.rlz;
    }

    public float wyy() {
        return this.Speed;
    }

    public float wyz() {
        return this.cnus;
    }

    public float wza() {
        return this.cnut;
    }

    public float wzb() {
        return this.rlz ? this.cnuu : this.cnus;
    }

    public float wzc() {
        return this.rlz ? this.cnuv : this.cnut;
    }

    private static double amg(double d) {
        while (d > Math.PI) {
            d -= Math.PI * 2;
        }
        while (d < -Math.PI) {
            d += Math.PI * 2;
        }
        return d;
    }
}

