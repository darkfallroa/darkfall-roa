// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpj {
    private static volatile int[] cpkw = new int[8];

    private rpj() {
    }

    public static void aaa(rbz rbz2) {
        int[] nArray = new int[8];
        if (rbz2 != null && rbz2.clea != null) {
            System.arraycopy(rbz2.clea, 0, nArray, 0, Math.min(nArray.length, rbz2.clea.length));
        }
        cpkw = nArray;
    }

    public static int fhv(int n) {
        int[] nArray = cpkw;
        return n < 0 || n >= nArray.length ? 0 : nArray[n];
    }
}

