// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rmv {
    public static final int cojn = 1;
    public static final int cojo = 1;

    private rmv() {
    }

    public static long aae(int[] nArray, int[] nArray2) {
        if (nArray == null || nArray2 == null || nArray2.length == 0) {
            return 0L;
        }
        long l = 0L;
        int n = Math.min(nArray.length - 1, 7);
        for (int i = 1; i <= n; ++i) {
            int n2 = Math.min(nArray[i], 5);
            int n3 = Math.min(n2 - 1, nArray2.length);
            for (int j = 1; j <= n3; ++j) {
                l += (long)Math.max(0, nArray2[j - 1]);
            }
        }
        return l;
    }

    public static long aaa(int[] nArray, int n, int[] nArray2) {
        if (nArray == null || nArray2 == null) {
            return 0L;
        }
        int n2 = qsz.elf(n) && n < nArray.length && nArray[n] > 0 ? n : 0;
        long l = 0L;
        int n3 = Math.min(Math.min(nArray.length, nArray2.length) - 1, 7);
        for (int i = 1; i <= n3; ++i) {
            if (i == n2 || nArray[i] <= 0) continue;
            l += (long)Math.max(0, nArray2[i]);
        }
        return l;
    }
}

