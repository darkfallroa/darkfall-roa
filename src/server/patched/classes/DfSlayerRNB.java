// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class DfSlayerRNB {
    static final double comh = 1.0E-6;
    private double comi = 0.0;

    public int ams(double d) {
        if (!(d > 0.0)) {
            return 0;
        }
        double d2 = d + this.comi;
        if (d2 >= 2.147483647E9) {
            this.comi = 0.0;
            return Integer.MAX_VALUE;
        }
        int n = (int)Math.floor(d2 + 1.0E-6);
        this.comi = Math.max(0.0, d2 - (double)n);
        return n;
    }

    public void xfa() {
        this.comi = 0.0;
    }

    public double xfb() {
        return this.comi;
    }

    public static float aaa(int n, long l, long l2, long l3) {
        if (l3 <= l2 || l <= l2) {
            return n;
        }
        long l4 = (l - l2) * 10L / (l3 - l2);
        if (l4 > 9L) {
            l4 = 9L;
        }
        return (float)n + (float)l4 / 10.0f;
    }

    public static int bfr(float f) {
        if (!(f > 1.0f)) {
            return 0;
        }
        return Math.round((f - 1.0f) * 100.0f);
    }
}

