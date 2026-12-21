// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpc {
    public static final int cpjc = 0;
    public static final int cpjd = 1;
    public static final int cpje = 2;
    public static final int cpjf = 3;
    public static final int cpjg = 4;
    public static final int cpjh = 5;
    public static final int cpji = 6;
    private static final int cpjj = 2047;
    private static final int cpjk = 1023;

    private rpc() {
    }

    public static int aam(int n, double d) {
        if (n == 2) {
            return 6;
        }
        if (n == 1) {
            return 5;
        }
        if (d >= 0.9) {
            return 4;
        }
        if (d >= 0.75) {
            return 3;
        }
        if (d >= 0.5) {
            return 2;
        }
        if (d >= 0.25) {
            return 1;
        }
        return 0;
    }

    public static int ane(double d) {
        if (!(d > 0.0)) {
            return 0;
        }
        if (d >= 1.0) {
            return 100;
        }
        return Math.min(99, (int)Math.floor(d * 100.0));
    }

    public static int acd(int n, int n2, int n3) {
        return rpc.abf(n, n2, n3, 0);
    }

    public static int abf(int n, int n2, int n3, int n4) {
        int n5 = Math.max(0, Math.min(6, n));
        int n6 = Math.max(0, Math.min(2047, n2));
        int n7 = Math.max(0, Math.min(100, n3));
        int n8 = Math.max(0, Math.min(1023, n4));
        return n5 | n6 << 3 | n7 << 14 | n8 << 21;
    }

    public static int fhk(int n) {
        return n >>> 21 & 0x3FF;
    }

    public static int fhl(int n) {
        int n2 = rpc.fhm(n);
        if (n2 == 6) {
            return 0;
        }
        if (n2 == 5) {
            return rpc.fhn(n);
        }
        int n3 = rpc.fhk(n);
        return n3 > 0 ? n3 * 60 : -1;
    }

    public static int fhm(int n) {
        return n & 7;
    }

    public static int fhn(int n) {
        return n >>> 3 & 0x7FF;
    }

    public static int fho(int n) {
        return n >>> 14 & 0x7F;
    }

    public static boolean fhp(int n) {
        return rpc.fhm(n) == 6;
    }

    public static int aaa(roy roy2, long l) {
        return rpc.aaa(roy2, l, true);
    }

    public static int aaa(roy roy2, long l, boolean bl) {
        long l2 = roy2.afm(l);
        int n = (int)Math.min(2047L, (l2 + 999L) / 1000L);
        int n2 = 0;
        if (bl && roy2.ele() == 0) {
            n2 = (int)Math.min(1023L, (roy2.afn(l) + 59L) / 60L);
        }
        return rpc.abf(rpc.aam(roy2.ele(), roy2.xjs()), n, rpc.ane(roy2.xjs()), n2);
    }

    public static boolean abk(boolean bl, boolean bl2) {
        return bl && !bl2;
    }
}

