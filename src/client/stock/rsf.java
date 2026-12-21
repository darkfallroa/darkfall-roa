// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public final class rsf {
    private rsf() {
    }

    public static int aaa(long l, long l2, int n) {
        if (n <= 0) {
            return -1;
        }
        if (n == 1) {
            return 0;
        }
        if (n == 2) {
            return (int)Math.floorMod(l2 + (rsf.afy(l) & 1L), 2L);
        }
        long l3 = Math.floorDiv(l2, (long)n);
        int n2 = (int)Math.floorMod(l2, (long)n);
        int[] nArray = rsf.aab(l, l3, n);
        if (n2 <= 1 && nArray[0] == rsf.aab(l, l3 - 1L, n)[n - 1]) {
            int n3 = nArray[0];
            nArray[0] = nArray[1];
            nArray[1] = n3;
        }
        return nArray[n2];
    }

    private static int[] aab(long l, long l2, int n) {
        int[] nArray = new int[n];
        for (int i = 0; i < n; ++i) {
            nArray[i] = i;
        }
        Random random = new Random(rsf.afy(l ^ rsf.afy(l2 * -7046029254386353131L)));
        for (int i = n - 1; i > 0; --i) {
            int n2 = random.nextInt(i + 1);
            int n3 = nArray[i];
            nArray[i] = nArray[n2];
            nArray[n2] = n3;
        }
        return nArray;
    }

    private static long afy(long l) {
        long l2 = l;
        l2 = (l2 ^ l2 >>> 30) * -4658895280553007687L;
        l2 = (l2 ^ l2 >>> 27) * -7723592293110705685L;
        return l2 ^ l2 >>> 31;
    }
}

