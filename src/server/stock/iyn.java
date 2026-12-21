// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iyn {
    private static final boolean Xi = false;
    private static final float jph = 0.5f;
    private static final float jpi = 5.0f;
    private static final float jpj = 500.0f;

    public float e(float f2, float f3, float f4, float f5) {
        float f6 = this.o(f2, f3, f4);
        if ((f6 *= f5) > 0.5f) {
            f6 = 0.5f;
        }
        return f6;
    }

    public float o(float f2, float f3, float f4) {
        float f5;
        float f6 = lbh.ckg().IL(1);
        float f7 = f6 * (f5 = this.iv(f4)) * f3 / this.iw(f2);
        if (f7 > 0.5f) {
            f7 = 0.5f;
        }
        return f7;
    }

    public float p(float f2, float f3, float f4) {
        float f5 = 0.5f;
        float f6 = this.iv(f4);
        float f7 = f5 * f6 * f3 / this.iw(f2);
        if (f7 > 0.5f) {
            f7 = 0.5f;
        }
        return f7;
    }

    private float iv(float f2) {
        if (f2 > 6000.0f) {
            return 0.2f;
        }
        if (f2 > 5000.0f) {
            return 0.5f;
        }
        if (f2 > 4000.0f) {
            return 0.6f;
        }
        if (f2 > 3000.0f) {
            return 0.7f;
        }
        if (f2 > 2000.0f) {
            return 0.8f;
        }
        if (f2 > 1000.0f) {
            return 0.9f;
        }
        return 1.0f;
    }

    private float iw(float f2) {
        return 0.0495f * f2 * f2 + 5.0f;
    }

    public float a(float f2, float f3, float f4, float f5, float f6) {
        float f7 = 0.0f;
        float f8 = f5;
        float f9 = f5;
        float f10 = 0.0f;
        while (f9 < f6) {
            f10 = f2 * f3 * f4 / this.iw(f8);
            if ((double)f10 > 0.5) {
                f10 = 0.5f;
            }
            f8 = f9 = f8 + f10;
            f7 += 1.0f;
        }
        return f7;
    }
}

