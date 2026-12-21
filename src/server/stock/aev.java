// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aev {
    public static final int anF = 1;
    public static final long anG = 21L;
    public static final long anH = 21L;
    public static final long anI = 21L;
    public static final long anJ = 1L;
    public static final long anK = 0x1FFFFFL;
    public static final long anL = 0x1FFFFFL;
    public static final long anM = 0x1FFFFFL;
    public static final long anN = 1L;
    public static final long anO = 0L;
    public static final long anP = 21L;
    public static final long anQ = 42L;
    public static final long anR = 63L;

    public static final boolean a(long l2, int n2) {
        return (aev.dA(n2) & l2) != 0L;
    }

    public static final boolean a(long l2) {
        return (l2 >> 42 & 0x1FFFFFL) != 0L;
    }

    public static final int[] b(long l2) {
        long l3;
        int n2 = 0;
        for (l3 = l2 >> 0 & 0x1FFFFFL; l3 != 0L; l3 >>= 1) {
            if ((l3 & 1L) == 0L) continue;
            ++n2;
        }
        if (n2 == 0) {
            return null;
        }
        int[] nArray = new int[n2];
        int n3 = 0;
        int n4 = 0;
        for (l3 = l2 >> 0 & 0x1FFFFFL; l3 != 0L; l3 >>= 1) {
            if ((l3 & 1L) != 0L) {
                nArray[n3] = n4;
                ++n3;
            }
            ++n4;
        }
        return nArray;
    }

    public static final int[] c(long l2) {
        long l3;
        int n2 = 0;
        for (l3 = l2 >> 21 & 0x1FFFFFL; l3 != 0L; l3 >>= 1) {
            if ((l3 & 1L) == 0L) continue;
            ++n2;
        }
        if (n2 == 0) {
            return null;
        }
        int[] nArray = new int[n2];
        int n3 = 0;
        int n4 = 0;
        for (l3 = l2 >> 21 & 0x1FFFFFL; l3 != 0L; l3 >>= 1) {
            if ((l3 & 1L) != 0L) {
                nArray[n3] = n4;
                ++n3;
            }
            ++n4;
        }
        return nArray;
    }

    public static final boolean d(long l2) {
        long l3 = l2 >> 63 & 1L;
        return l3 != 0L;
    }

    public static final long a(int[] nArray, int[] nArray2, boolean bl2, int[] nArray3) {
        int n2;
        long l2 = aev.aN(bl2);
        if (nArray != null) {
            for (n2 = 0; n2 < nArray.length; ++n2) {
                l2 |= aev.dy(nArray[n2]);
            }
        }
        if (nArray2 != null) {
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                l2 |= aev.dz(nArray2[n2]);
            }
        }
        if (nArray3 != null) {
            for (n2 = 0; n2 < nArray3.length; ++n2) {
                l2 |= aev.dA(nArray3[n2]);
            }
        }
        return l2;
    }

    public static final long dy(int n2) {
        if ((long)n2 < 21L) {
            long l2 = 1L << n2;
            return l2 <<= 0;
        }
        assert (false);
        return 0L;
    }

    public static final long dz(int n2) {
        if ((long)n2 < 21L) {
            long l2 = 1L << n2;
            return l2 <<= 21;
        }
        assert (false);
        return 0L;
    }

    public static final long dA(int n2) {
        if ((long)n2 < 21L) {
            long l2 = 1L << n2;
            return l2 <<= 42;
        }
        assert (false);
        return 0L;
    }

    public static final long aN(boolean bl2) {
        return bl2 ? Long.MIN_VALUE : 0L;
    }
}

