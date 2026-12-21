// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rmy {
    private rmy() {
    }

    public static double aal(float f, float f2, float f3, float f4) {
        if (!(f > 0.0f) || !(f2 > 0.0f)) {
            return 0.0;
        }
        double d = f3 > 0.0f ? (double)f3 : 1.0;
        double d2 = (double)f2 * Math.pow(f, d);
        return Math.max((double)Math.max(0.0f, f4), d2);
    }

    public static double aaa(float f, float f2, float f3, float f4, float f5, int n, boolean bl, float f6) {
        double d = rmy.aal(f, f2, f3, f4);
        if (!(d > 0.0)) {
            return 0.0;
        }
        d *= 1.0 + (double)Math.max(0.0f, f5) / 100.0;
        if (n > 1) {
            d *= (double)rmw.fcx(n);
        } else if (bl) {
            d *= (double)Math.max(0.0f, Math.min(1.0f, f6));
        }
        return d;
    }

    public static int aaa(double d, float f) {
        if (!(d > 0.0)) {
            return 0;
        }
        if (d >= 2.147483647E9) {
            return Integer.MAX_VALUE;
        }
        int n = (int)Math.floor(d);
        if ((double)f < d - (double)n) {
            ++n;
        }
        return n;
    }

    public static int aac(int n, int[] nArray, int n2) {
        int n3;
        if (nArray != null) {
            for (n3 = 0; n3 < nArray.length && n >= nArray[n3]; ++n3) {
            }
        }
        return Math.max(0, Math.min(n3, n2 - 1));
    }

    public static int[] ady(int[] nArray) {
        if (nArray == null || nArray.length == 0 || nArray[0] <= 0) {
            return null;
        }
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = nArray[i] > 0 ? nArray[i] : nArray[0];
        }
        return nArray2;
    }

    public static int acb(int n, int n2, int n3) {
        if (n <= 0 || n3 <= 0) {
            return 0;
        }
        long l = (long)n3 - (long)Math.max(0, n2);
        if (l <= 0L) {
            return 0;
        }
        return (int)Math.min((long)n, l);
    }
}

