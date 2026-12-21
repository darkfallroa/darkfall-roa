// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhr {
    private static final boolean wyp = true;
    private static final float wyq = 0.5f;
    static final float wyr = 5.0f;
    static final float wys = 500.0f;
    private static final float wyt = 5.0f;
    private static final float wyu = 1.0f;
    public static final float wyv = 1.0f;

    public float aaa(float f, float f2, float f3, boolean bl) {
        float f4 = f3 * 0.5f * f2 / this.alf(f);
        return f4;
    }

    public float aaa(float f, float f2, float f3, float f4, boolean bl, boolean bl2, boolean bl3) {
        float f5 = this.aaa(f, f2, f3, bl, bl2, bl3);
        if ((f5 *= f4) > 0.5f) {
            f5 = 0.5f;
        }
        return f5;
    }

    public float aaa(float f, float f2, float f3, boolean bl, boolean bl2, boolean bl3) {
        float f4 = f2 / this.alf(f);
        if (bl2) {
            f4 = f2 / this.alg(f);
            if (f4 > 0.5f) {
                f4 = 0.5f;
            }
        } else if (bl && (f4 = f2 / this.alh(f)) > 0.5f) {
            f4 = 0.5f;
        }
        if (!bl) {
            f4 *= niu.six().siy();
            if ((f4 *= this.bfx(f3)) > 0.5f) {
                f4 = 0.5f;
            }
        }
        return f4;
    }

    private float bfx(float f) {
        if (f > 6000.0f) {
            return 0.2f;
        }
        if (f > 5000.0f) {
            return 0.5f;
        }
        if (f > 4000.0f) {
            return 0.6f;
        }
        if (f > 3000.0f) {
            return 0.7f;
        }
        if (f > 2000.0f) {
            return 0.8f;
        }
        if (f > 1000.0f) {
            return 0.9f;
        }
        return 1.0f;
    }

    public float aac(float f, float f2, boolean bl) {
        float f3 = f2 / this.alh(f);
        if (f3 > 0.5f) {
            f3 = 0.5f;
        }
        return f3;
    }

    public float aab(float f, float f2, float f3, boolean bl, boolean bl2, boolean bl3) {
        float f4 = f2 / this.alf(f);
        if (bl && (f4 = f2 / this.alg(f)) > 0.5f) {
            f4 = 0.5f;
        }
        if (!bl2) {
            f4 *= 0.5f;
        }
        return f4;
    }

    private float alf(float f) {
        return 0.0495f * f * f + 5.0f;
    }

    private float alg(float f) {
        return 0.0495f * f * f + 5.0f;
    }

    private float alh(float f) {
        return 0.0495f * f * f + 5.0f;
    }

    public float aaa(float f, float f2, float f3, float f4, float f5, boolean bl) {
        float f6 = 0.0f;
        float f7 = f4;
        float f8 = f4;
        float f9 = 0.0f;
        while (f8 < f5) {
            f9 = f3 / this.alf(f7);
            if ((double)f9 > 0.5) {
                f9 = 0.5f;
            }
            if (f7 + (f9 *= f) <= f7) break;
            f7 = f8 = f7 + f9;
            f6 += 1.0f;
        }
        return f6;
    }

    public float aay(float f, float f2) {
        float f3 = f - f2;
        float f4 = (1.0f - f3 / 100.0f) * 0.75f;
        if ((f4 *= f3 > 25.0f ? 25.0f / f3 : 1.0f) < 0.01f) {
            f4 = 0.01f;
        }
        return f4;
    }
}

