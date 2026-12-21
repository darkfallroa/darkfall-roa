// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ryh {
    static final int ctes = 0;
    static final int ctet = 1;
    static final int cteu = 2;
    static final int ctev = 3;
    static final int ctew = 4;
    static final int ctex = 5;
    static final int ctey = 6;
    final int[] ctez = new int[6];
    final int[] ctfa = new int[6];

    ryh(int n, float f, int n2, double d, double d2, double d3, int n3) {
        double d4 = Math.floor((double)n / 2.0 - d) + d;
        double[] dArray = new double[]{d, d2, d3, d + (double)n3, d2 - (double)n3, d3 + (double)n3};
        for (int i = 0; i < 6; ++i) {
            int[] nArray = ryh.aaa(d4, dArray[i], f, i == 0 ? 0.5 : -1.7976931348623157E308);
            this.ctez[i] = nArray[0] - n2;
            this.ctfa[i] = nArray[1] - n2;
        }
    }

    private static int[] aaa(double d, double d2, float f, double d3) {
        for (int i = 0; i <= 8; ++i) {
            double d4 = d2 + (double)((i & 1) == 1 ? (i + 1) / 2 : -(i / 2));
            if (d4 < d3) continue;
            int n = ryh.acd((int)Math.round(d - d4), f);
            int n2 = ryh.acd((int)Math.round(d + d4), f);
            if (n == Integer.MIN_VALUE || n2 == Integer.MIN_VALUE) continue;
            return new int[]{n, n2};
        }
        return new int[]{(int)Math.round((d - d2) / (double)f), (int)Math.round((d + d2) / (double)f)};
    }

    private static int acd(int n, float f) {
        int n2 = Math.round((float)n / f);
        for (int i = n2 - 1; i <= n2 + 1; ++i) {
            if ((int)Math.floor((float)i * f + 0.5f) != n) continue;
            return i;
        }
        return Integer.MIN_VALUE;
    }
}

