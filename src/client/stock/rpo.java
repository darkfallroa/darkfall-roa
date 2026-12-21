// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpo {
    public static final int cpmu = 3;
    public static final int cpmv = 16;
    private static final int cpmw = 3;
    private static final int cpmx = 2;
    private static final int cpmy = 3;

    private rpo() {
    }

    public static byte aaa(byte by, int n) {
        int n2 = n < 0 ? 0 : Math.min(n, 3);
        return (byte)(by & 3 | n2 << 2);
    }

    public static byte aac(byte by) {
        return (byte)(by & 3);
    }

    public static int aad(byte by) {
        return by >> 2 & 3;
    }

    public static byte aaa(byte by, boolean bl) {
        return (byte)(bl ? by | 0x10 : by & 0xFFFFFFEF);
    }

    public static boolean aae(byte by) {
        return (by & 0x10) != 0;
    }

    public static byte[] aad(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        byte[] byArray2 = new byte[byArray.length];
        for (int i = 0; i < byArray.length; ++i) {
            byArray2[i] = rpo.aac(byArray[i]);
        }
        return byArray2;
    }
}

