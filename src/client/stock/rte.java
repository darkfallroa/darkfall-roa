// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Locale;

public final class rte {
    public static final int crar = 0;
    public static final int cras = 1;
    public static final int crat = 2;
    public static final int crau = 0;
    public static final int crav = 1;
    public static final int craw = 2;
    public static final int crax = 3;
    public static final int cray = 4;
    public static final int craz = 5;
    public static final int crba = 6;
    private static final int[][] crbb = new int[][]{{250, 50, 50}, {50, 250, 50}, {250, 250, 50}, {50, 50, 250}, {50, 250, 250}};
    public static final int crbc = 0;
    public static final int crbd = 40;
    public static final int crbe = 1;
    public static final int crbf = 10;
    public static final int crbg = -10;
    public static final int crbh = 30;
    public static final int crbi = 1;
    public static final int crbj = 3;
    public int crbk = 0;
    public int Size = 6;
    public int chah = 2;
    public int crbl = 3;
    public boolean crbm = false;
    public boolean crbn = false;
    public boolean crbo = true;
    public int crbp = 1;
    public int crbq = 1;
    public int crbr = 50;
    public int crbs = 250;
    public int crbt = 50;
    public int crbu = 200;
    public boolean crbv = true;
    public static final String crbw = "DFX";
    private static final int crbx = 2;
    private static final int crby = 13;
    private static final int crbz = 15;
    private static final int crca = 24;
    private static final int crcb = 8;
    private static final String crcc = "0123456789ABCDEFGHJKMNPQRSTVWXYZ";

    public rte() {
    }

    public rte(rte rte2) {
        this.aaa(rte2);
    }

    public void aaa(rte rte2) {
        this.crbk = rte2.crbk;
        this.Size = rte2.Size;
        this.chah = rte2.chah;
        this.crbl = rte2.crbl;
        this.crbm = rte2.crbm;
        this.crbn = rte2.crbn;
        this.crbo = rte2.crbo;
        this.crbp = rte2.crbp;
        this.crbq = rte2.crbq;
        this.crbr = rte2.crbr;
        this.crbs = rte2.crbs;
        this.crbt = rte2.crbt;
        this.crbu = rte2.crbu;
        this.crbv = rte2.crbv;
    }

    public void xrx() {
        this.crbk = rte.aad(this.crbk, 0, 1);
        this.Size = rte.aad(this.Size, 0, 40);
        this.chah = rte.aad(this.chah, 1, 10);
        this.crbl = rte.aad(this.crbl, -10, 30);
        this.crbp = rte.aad(this.crbp, 1, 3);
        this.crbq = rte.aad(this.crbq, 0, 5);
        this.crbr = rte.aad(this.crbr, 0, 255);
        this.crbs = rte.aad(this.crbs, 0, 255);
        this.crbt = rte.aad(this.crbt, 0, 255);
        this.crbu = rte.aad(this.crbu, 0, 255);
    }

    public boolean xry() {
        return this.crbk == 0;
    }

    public int[] xrz() {
        if (this.crbq >= 0 && this.crbq < crbb.length) {
            return (int[])crbb[this.crbq].clone();
        }
        return new int[]{this.crbr, this.crbs, this.crbt};
    }

    public float bih() {
        return this.crbv ? (float)this.crbu / 255.0f : 1.0f;
    }

    public boolean equals(Object object) {
        if (!(object instanceof rte)) {
            return false;
        }
        return Arrays.equals(this.xsb(), ((rte)object).xsb());
    }

    public int hashCode() {
        return Arrays.hashCode(this.xsb());
    }

    public String xsa() {
        byte[] byArray = this.xsb();
        byte[] byArray2 = new byte[15];
        System.arraycopy(byArray, 0, byArray2, 0, 13);
        int n = rte.aac(byArray, 13);
        byArray2[13] = (byte)(n >>> 8);
        byArray2[14] = (byte)n;
        StringBuilder stringBuilder = new StringBuilder(crbw);
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (byte by : byArray2) {
            n2 = n2 << 8 | by & 0xFF;
            n3 += 8;
            while (n3 >= 5) {
                n3 -= 5;
                if (n4 % 8 == 0) {
                    stringBuilder.append('-');
                }
                stringBuilder.append(crcc.charAt(n2 >>> n3 & 0x1F));
                ++n4;
            }
        }
        return stringBuilder.toString();
    }

    public static rte cob(String string) {
        int n;
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toUpperCase(Locale.ROOT);
        if (!string2.startsWith(crbw)) {
            return null;
        }
        string2 = string2.substring(crbw.length());
        byte[] byArray = new byte[15];
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (n = 0; n < string2.length(); ++n) {
            int n6;
            int n7 = string2.charAt(n);
            if (n7 == 45 || n7 == 32 || n7 == 9) continue;
            if (n7 == 79) {
                n7 = 48;
            }
            if (n7 == 73 || n7 == 76) {
                n7 = 49;
            }
            if ((n6 = crcc.indexOf(n7)) < 0) {
                return null;
            }
            ++n5;
            n2 = n2 << 5 | n6;
            if ((n3 += 5) < 8) continue;
            n3 -= 8;
            if (n4 >= 15) {
                return null;
            }
            byArray[n4++] = (byte)(n2 >>> n3);
        }
        if (n5 != 24 || n4 != 15) {
            return null;
        }
        n = (byArray[13] & 0xFF) << 8 | byArray[14] & 0xFF;
        if (n != rte.aac(byArray, 13)) {
            return null;
        }
        if ((byArray[0] & 0xFF) != 2) {
            return null;
        }
        rte rte2 = new rte();
        rte2.aae(byArray);
        return rte2;
    }

    private byte[] xsb() {
        byte[] byArray = new byte[]{2, (byte)this.crbk, (byte)((this.crbm ? 1 : 0) | (this.crbn ? 2 : 0) | (this.crbo ? 4 : 0) | (this.crbv ? 8 : 0) | (this.crbp & 3) << 4), (byte)this.crbq, (byte)this.Size, (byte)this.chah, (byte)(this.crbl + 128), (byte)this.crbr, (byte)this.crbs, (byte)this.crbt, (byte)this.crbu, 0, 0};
        return byArray;
    }

    private void aae(byte[] byArray) {
        int n = byArray[2] & 0xFF;
        this.crbk = byArray[1] & 0xFF;
        this.crbm = (n & 1) != 0;
        this.crbn = (n & 2) != 0;
        this.crbo = (n & 4) != 0;
        this.crbv = (n & 8) != 0;
        this.crbp = n >>> 4 & 3;
        this.crbq = byArray[3] & 0xFF;
        this.Size = byArray[4] & 0xFF;
        this.chah = byArray[5] & 0xFF;
        this.crbl = (byArray[6] & 0xFF) - 128;
        this.crbr = byArray[7] & 0xFF;
        this.crbs = byArray[8] & 0xFF;
        this.crbt = byArray[9] & 0xFF;
        this.crbu = byArray[10] & 0xFF;
        this.xrx();
    }

    private static int aac(byte[] byArray, int n) {
        int n2 = 65535;
        for (int i = 0; i < n; ++i) {
            n2 ^= (byArray[i] & 0xFF) << 8;
            for (int j = 0; j < 8; ++j) {
                n2 = (n2 & 0x8000) != 0 ? (n2 << 1 ^ 0x1021) & 0xFFFF : n2 << 1 & 0xFFFF;
            }
        }
        return n2;
    }

    private static int aad(int n, int n2, int n3) {
        return n < n2 ? n2 : (n > n3 ? n3 : n);
    }
}

