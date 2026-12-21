// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class izc {
    public static float min(float f2, float f3) {
        if (f2 < f3) {
            return f2;
        }
        return f3;
    }

    public static float max(float f2, float f3) {
        if (f2 > f3) {
            return f2;
        }
        return f3;
    }

    public static float ix(float f2) {
        if (f2 < 0.0f) {
            return -1.0f;
        }
        return 1.0f;
    }

    public static float abs(float f2) {
        if (f2 < 0.0f) {
            return -f2;
        }
        return f2;
    }

    public static float q(float f2, float f3, float f4) {
        assert (f3 < f4);
        float f5 = f4 - f3;
        float f6 = f2 - f3;
        f6 /= f5;
        f6 -= (float)Math.floor(f6);
        return f3 + f6 * f5;
    }

    public static float bLP() {
        return (float)((Math.random() - 0.5) * 2.0);
    }

    public static int w(int n2, int n3, int n4) {
        assert (n3 < n4);
        if (n2 < n3) {
            return n3;
        }
        if (n2 > n4) {
            return n4;
        }
        return n2;
    }

    public static float r(float f2, float f3, float f4) {
        assert (f3 < f4);
        if (f2 < f3) {
            return f3;
        }
        if (f2 > f4) {
            return f4;
        }
        return f2;
    }

    public static double d(double d2, double d3, double d4) {
        assert (d3 < d4);
        if (d2 < d3) {
            return d3;
        }
        if (d2 > d4) {
            return d4;
        }
        return d2;
    }

    public static float A(float f2, float f3) {
        if (f2 == f3) {
            return f2;
        }
        return f2 + (f3 - f2) * (float)Math.random();
    }

    public static int bJ(int n2, int n3) {
        if (n2 == n3) {
            return n2;
        }
        return (int)((float)(n2 + (n3 - n2)) * (float)Math.random());
    }

    public static boolean B(float f2, float f3) {
        return Math.abs(f2) <= f3;
    }

    public static boolean s(float f2, float f3, float f4) {
        return Math.abs(f2 - f3) <= f4;
    }

    public static float lerp(float f2, float f3, float f4) {
        return f2 + (f3 - f2) * f4;
    }

    public static double g(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    public static int e(int n2, int n3, float f2) {
        return (int)((float)n2 + (float)(n3 - n2) * f2);
    }

    public static float iy(float f2) {
        return f2 * ((float)Math.PI / 180);
    }

    public static float iz(float f2) {
        return f2 * 57.29578f;
    }

    public static float t(float f2, float f3, float f4) {
        if (f4 < f2) {
            return 0.0f;
        }
        if (f4 > f3) {
            return 1.0f;
        }
        f4 = (f4 - f2) / (f3 - f2);
        return f4 * f4 * (3.0f - 2.0f * f4);
    }

    public static double h(double d2, double d3, double d4) {
        if (d4 < d2) {
            return 0.0;
        }
        if (d4 > d3) {
            return 1.0;
        }
        d4 = (d4 - d2) / (d3 - d2);
        return d4 * d4 * (3.0 - 2.0 * d4);
    }

    public static float u(float f2, float f3, float f4) {
        if (f4 < f2) {
            return 0.0f;
        }
        if (f4 > f3) {
            return 1.0f;
        }
        f4 = (f4 - f2) / (f3 - f2);
        return (float)((1.0 - Math.cos((double)f4 * Math.PI)) / 2.0);
    }

    public static double i(double d2, double d3, double d4) {
        if (d4 < d2) {
            return 0.0;
        }
        if (d4 > d3) {
            return 1.0;
        }
        d4 = (d4 - d2) / (d3 - d2);
        return (1.0 - Math.cos(d4 * Math.PI)) / 2.0;
    }
}

