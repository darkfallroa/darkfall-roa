// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nhd {
    public static float abt(float f, float f2) {
        if (f < f2) {
            return f;
        }
        return f2;
    }

    public static float abu(float f, float f2) {
        if (f > f2) {
            return f;
        }
        return f2;
    }

    public static float axx(float f) {
        if (f < 0.0f) {
            return -1.0f;
        }
        return 1.0f;
    }

    public static float axy(float f) {
        if (f < 0.0f) {
            return -f;
        }
        return f;
    }

    public static float aaw(float f, float f2, float f3) {
        assert (f2 < f3);
        float f4 = f3 - f2;
        float f5 = f - f2;
        f5 /= f4;
        f5 -= (float)Math.floor(f5);
        return f2 + f5 * f4;
    }

    public static float sgo() {
        return (float)((Math.random() - 0.5) * 2.0);
    }

    public static int aad(int n, int n2, int n3) {
        assert (n2 < n3);
        if (n < n2) {
            return n2;
        }
        if (n > n3) {
            return n3;
        }
        return n;
    }

    public static float aax(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public static double aae(double d, double d2, double d3) {
        assert (d2 < d3);
        if (d < d2) {
            return d2;
        }
        if (d > d3) {
            return d3;
        }
        return d;
    }

    public static float abv(float f, float f2) {
        if (f == f2) {
            return f;
        }
        return f + (f2 - f) * (float)Math.random();
    }

    public static int ajw(int n, int n2) {
        if (n == n2) {
            return n;
        }
        return (int)((float)(n + (n2 - n)) * (float)Math.random());
    }

    public static boolean abw(float f, float f2) {
        return Math.abs(f) <= f2;
    }

    public static boolean aay(float f, float f2, float f3) {
        return Math.abs(f - f2) <= f3;
    }

    public static float lerp(float f, float f2, float f3) {
        return f + (f2 - f) * f3;
    }

    public static double aah(double d, double d2, double d3) {
        return d + (d2 - d) * d3;
    }

    public static int aad(int n, int n2, float f) {
        return (int)((float)n + (float)(n2 - n) * f);
    }

    public static float axz(float f) {
        return f * ((float)Math.PI / 180);
    }

    public static float aya(float f) {
        return f * 57.29578f;
    }

    public static float aaz(float f, float f2, float f3) {
        if (f3 < f) {
            return 0.0f;
        }
        if (f3 > f2) {
            return 1.0f;
        }
        f3 = (f3 - f) / (f2 - f);
        return f3 * f3 * (3.0f - 2.0f * f3);
    }

    public static double aai(double d, double d2, double d3) {
        if (d3 < d) {
            return 0.0;
        }
        if (d3 > d2) {
            return 1.0;
        }
        d3 = (d3 - d) / (d2 - d);
        return d3 * d3 * (3.0 - 2.0 * d3);
    }

    public static float aba(float f, float f2, float f3) {
        if (f3 < f) {
            return 0.0f;
        }
        if (f3 > f2) {
            return 1.0f;
        }
        f3 = (f3 - f) / (f2 - f);
        return (float)((1.0 - Math.cos((double)f3 * Math.PI)) / 2.0);
    }

    public static double aaj(double d, double d2, double d3) {
        if (d3 < d) {
            return 0.0;
        }
        if (d3 > d2) {
            return 1.0;
        }
        d3 = (d3 - d) / (d2 - d);
        return (1.0 - Math.cos(d3 * Math.PI)) / 2.0;
    }
}

