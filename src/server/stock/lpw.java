// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class lpw {
    public static final blh lqS = new blh();
    private float lqT = lqS.RP();
    private double cCV = Double.MAX_VALUE;
    private double cCW = Double.MAX_VALUE;
    private boolean lqU = true;

    public float cpe() {
        return this.lqT;
    }

    public boolean a(SFGameTime sFGameTime, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (!lqS.RN()) {
            if (this.lqT != lqS.RP()) {
                this.lqT = lqS.RP();
                return true;
            }
            return false;
        }
        double d2 = sFGameTime.TotalTime;
        if (this.cCV == Double.MAX_VALUE) {
            this.cCV = d2;
            this.cCW = d2;
            return false;
        }
        float f2 = lqS.RT();
        float f3 = lqS.RU();
        float f4 = lqS.RQ();
        float f5 = lqS.RR();
        float f6 = lqS.RD();
        float f7 = lqS.RS();
        float f8 = lqS.RO();
        float f9 = lqS.RP();
        if (this.lqT > f9 || this.lqT > f8 && (float)n2 > f6 + f7) {
            float f10;
            if (this.lqU) {
                this.cCW = d2;
                f10 = (float)(d2 - this.cCV);
            } else {
                f10 = (float)(d2 - this.cCW);
            }
            this.lqU = false;
            this.cCV = d2;
            assert (f10 > 0.0f);
            float f11 = Math.min(f3, f10 * f4 / 60.0f);
            if (f11 < f2) {
                return false;
            }
            this.lqT = izc.r(this.lqT - f11, f8, f9);
            this.cCV = d2;
            this.cCW = d2;
            return true;
        }
        if (this.lqT < f8 || this.lqT < f9 && (float)n2 < f6 - f7) {
            float f12;
            if (this.lqU) {
                f12 = (float)(d2 - this.cCW);
            } else {
                this.cCW = d2;
                f12 = (float)(d2 - this.cCV);
            }
            this.lqU = true;
            this.cCV = d2;
            assert (f12 >= 0.0f);
            if (this.lqT >= f9) {
                return false;
            }
            float f13 = Math.min(f3, f12 * f5 / 60.0f);
            if (f13 < f2) {
                return false;
            }
            this.lqT = izc.r(this.lqT + f13, f8, f9);
            this.cCV = d2;
            this.cCW = d2;
            return true;
        }
        this.cCW = d2;
        this.cCV = d2;
        return false;
    }
}

