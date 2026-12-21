// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jmm {
    private float jKE;
    private float jKF;
    private float jKG;

    public jmm(float f2, float f3) {
        this.jKE = f2;
        this.jKF = f3;
        this.jKG = f3;
    }

    public void iK(float f2) {
        this.jKF = f2;
    }

    public float bFD() {
        return this.jKG;
    }

    public float iL(float f2) {
        float f3 = this.jKF - this.jKG;
        float f4 = izc.r(f3, -f2 * this.jKE, f2 * this.jKE);
        this.jKG += f4;
        return this.jKG;
    }
}

