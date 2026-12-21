// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class sgu {
    private sgu() {
    }

    public static int aad(boolean[] blArray, int n) {
        if (n >= 0 && n < blArray.length && blArray[n]) {
            return n;
        }
        for (int i = 1; i <= blArray.length; ++i) {
            int n2 = Math.floorMod(n + i, blArray.length);
            if (!blArray[n2]) continue;
            return n2;
        }
        return 0;
    }

    public static int[] aad(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9 = n - n4 / 2;
        int n10 = n3 + n8;
        if (n10 + n5 > n7) {
            n10 = n2 - n8 - n5;
        }
        n9 = Math.max(0, Math.min(n9, n6 - n4));
        n10 = Math.max(0, Math.min(n10, n7 - n5));
        return new int[]{n9, n10};
    }
}

