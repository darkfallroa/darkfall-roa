// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpf {
    private static final int cpkd = 65535;
    private static final int cpke = 16;

    private rpf() {
    }

    public static int apc(int n, int n2) {
        return rpf.eqj(n2) << 16 | rpf.eqj(n);
    }

    public static int fhq(int n) {
        return n & 0xFFFF;
    }

    public static int fhr(int n) {
        int n2 = n >>> 16 & 0xFFFF;
        int n3 = rpf.fhq(n);
        return n2 == 0 && n3 > 0 ? n3 : n2;
    }

    private static int eqj(int n) {
        if (n < 0) {
            return 0;
        }
        return n > 65535 ? 65535 : n;
    }
}

