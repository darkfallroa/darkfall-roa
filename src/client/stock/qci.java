// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qci {
    public static final int cdps = 32;
    public static final int cdpt = 32;
    public static final int cdpu = 1024;
    public static final byte cdpv = 0;
    public static final byte cdpw = 1;
    public static final byte cdpx = 2;
    public static final int cdpy = -1;
    public static final int cdpz = 24;
    public static final int cdqa = 24;
    public String[] cdqb = new String[1024];
    public int[] cdqc = new int[1024];
    public int[] cdlf = new int[1024];
    public byte[] cdqd = new byte[1024];

    public qci() {
        for (int i = 0; i < 1024; ++i) {
            this.cdqb[i] = "";
            this.cdqc[i] = -1;
        }
    }

    public static int akr(int n, int n2) {
        if (n < 0 || n >= 32) {
            return -1;
        }
        if (n2 < 0 || n2 >= 32) {
            return -1;
        }
        return n2 * 32 + n;
    }

    public static int cbf(String string) {
        if (string == null || string.length() == 0) {
            return -1;
        }
        return Math.abs(string.hashCode() % 24);
    }

    public static int egs(int n) {
        if (n <= 0) {
            return -1;
        }
        return 24 + n;
    }
}

