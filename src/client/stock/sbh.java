// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class sbh {
    private sbh() {
    }

    static boolean aab(int n, int n2, int n3, int n4, boolean bl) {
        if (!bl || n3 < 0) {
            return false;
        }
        int n5 = qsz.abu(n, n2, n4);
        return n5 != -1 && n3 <= n5;
    }

    static boolean aab(int n, int n2, int n3, boolean bl) {
        return bl && qsz.abu(n, n2, n3) != -1;
    }

    static int ard(int n, int n2) {
        return n == n2 ? -1 : n;
    }

    static int aaa(int n, int[] nArray, int n2, int[] nArray2, int n3, int n4) {
        if (n3 == 5) {
            return qsz.aab(n, nArray, n4);
        }
        if (n3 == 4) {
            return qsz.aab(n2, nArray2, n4);
        }
        return -1;
    }
}

