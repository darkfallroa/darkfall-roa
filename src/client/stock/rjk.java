// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rjk {
    public static final int cndt = 0;
    public static final int cndu = 1;
    public static final int cndv = 2;
    public static final int cndw = 3;
    public static final int cndx = 4;
    public static final int cndy = 5;
    public static final int cndz = 6;
    public static final int cnea = 0;
    public static final int cneb = 1;
    public static final int cnec = 2;
    public static final int cned = 3;

    private rjk() {
    }

    public static int and(int n, int n2) {
        return Math.max(1, Math.min(Math.max(1, n2), n));
    }

    public static int aaa(boolean bl, int n, boolean bl2, int n2, boolean bl3) {
        if (bl) {
            return 1;
        }
        if (n < 1 || n != n2) {
            return 2;
        }
        if (!bl2) {
            return 3;
        }
        if (!bl3) {
            return 4;
        }
        return 0;
    }

    public static int ane(int n, int n2) {
        return n < n2 ? 5 : 6;
    }

    public static int anf(int n, int n2) {
        if (n < 0 || n2 < 0) {
            return 0;
        }
        return Math.max(0, n2 - n);
    }

    public static int aaa(int n, int n2, int n3, Boolean bl) {
        if (n < 0 || n2 < 0 || n2 < n) {
            return 3;
        }
        int n4 = n2 - n;
        if (n4 >= n3) {
            return 0;
        }
        if (n4 > 0) {
            return 1;
        }
        return Boolean.TRUE.equals(bl) ? 3 : 2;
    }

    public static long aaf(long l, int n) {
        return l * 1000L + (long)(Math.abs(n) % 1000);
    }

    public static long ang(int n, int n2) {
        return (long)n * (long)n2;
    }
}

