// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rne {
    public static final int comt = 8;
    public static final int comu = 3;
    public static final int comv = 4;
    public static final int comw = 8;
    public static final int comx = 16;
    public static final int comy = 5;

    private rne() {
    }

    public static int aaa(int n, int n2, int[] nArray) {
        if (n < 0 || n >= 256) {
            return -1;
        }
        if (n2 < 0 || n2 >= 8) {
            return -1;
        }
        int n3 = n2;
        if (nArray != null) {
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] == 0) continue;
                if (i >= 5 || nArray[i] < 0 || nArray[i] >= 16) {
                    return -1;
                }
                n3 |= nArray[i] << 3 + i * 4;
            }
        }
        return n3 << 8 | n;
    }

    public static int aol(int n, int n2) {
        return n2 << 8 | n & 0xFF;
    }

    public static int fda(int n) {
        return n & 0xFF;
    }

    public static int fdb(int n) {
        return n >>> 8;
    }

    public static int fdc(int n) {
        return n & 7;
    }

    public static int aom(int n, int n2) {
        if (n2 < 0 || n2 >= 5) {
            return 0;
        }
        return n >>> 3 + n2 * 4 & 0xF;
    }
}

