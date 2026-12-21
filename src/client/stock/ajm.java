// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ajm {
    public static final int eec = 1;
    public static final long eed = 21L;
    public static final long eee = 21L;
    public static final long eef = 21L;
    public static final long eeg = 1L;
    public static final long eeh = 0x1FFFFFL;
    public static final long eei = 0x1FFFFFL;
    public static final long eej = 0x1FFFFFL;
    public static final long eek = 1L;
    public static final long eel = 0L;
    public static final long eem = 21L;
    public static final long een = 42L;
    public static final long eeo = 63L;

    public static final boolean aaa(long l, int n) {
        return (ajm.ahk(n) & l) != 0L;
    }

    public static final boolean aaj(long l) {
        return (l >> 42 & 0x1FFFFFL) != 0L;
    }

    public static final int[] aak(long l) {
        long l2;
        int n = 0;
        for (l2 = l >> 0 & 0x1FFFFFL; l2 != 0L; l2 >>= 1) {
            if ((l2 & 1L) == 0L) continue;
            ++n;
        }
        if (n == 0) {
            return null;
        }
        int[] nArray = new int[n];
        int n2 = 0;
        int n3 = 0;
        for (l2 = l >> 0 & 0x1FFFFFL; l2 != 0L; l2 >>= 1) {
            if ((l2 & 1L) != 0L) {
                nArray[n2] = n3;
                ++n2;
            }
            ++n3;
        }
        return nArray;
    }

    public static final int[] aal(long l) {
        long l2;
        int n = 0;
        for (l2 = l >> 21 & 0x1FFFFFL; l2 != 0L; l2 >>= 1) {
            if ((l2 & 1L) == 0L) continue;
            ++n;
        }
        if (n == 0) {
            return null;
        }
        int[] nArray = new int[n];
        int n2 = 0;
        int n3 = 0;
        for (l2 = l >> 21 & 0x1FFFFFL; l2 != 0L; l2 >>= 1) {
            if ((l2 & 1L) != 0L) {
                nArray[n2] = n3;
                ++n2;
            }
            ++n3;
        }
        return nArray;
    }

    public static final boolean aam(long l) {
        long l2 = l >> 63 & 1L;
        return l2 != 0L;
    }

    public static final long aaa(int[] nArray, int[] nArray2, boolean bl, int[] nArray3) {
        int n;
        long l = ajm.adp(bl);
        if (nArray != null) {
            for (n = 0; n < nArray.length; ++n) {
                l |= ajm.ahi(nArray[n]);
            }
        }
        if (nArray2 != null) {
            for (n = 0; n < nArray2.length; ++n) {
                l |= ajm.ahj(nArray2[n]);
            }
        }
        if (nArray3 != null) {
            for (n = 0; n < nArray3.length; ++n) {
                l |= ajm.ahk(nArray3[n]);
            }
        }
        return l;
    }

    public static final long ahi(int n) {
        if ((long)n < 21L) {
            long l = 1L << n;
            return l <<= 0;
        }
        assert (false);
        return 0L;
    }

    public static final long ahj(int n) {
        if ((long)n < 21L) {
            long l = 1L << n;
            return l <<= 21;
        }
        assert (false);
        return 0L;
    }

    public static final long ahk(int n) {
        if ((long)n < 21L) {
            long l = 1L << n;
            return l <<= 42;
        }
        assert (false);
        return 0L;
    }

    public static final long adp(boolean bl) {
        return bl ? Long.MIN_VALUE : 0L;
    }
}

