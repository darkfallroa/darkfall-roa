// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public final class rqr {
    public static final int cqbe = 0;
    public static final int cqbf = 15;
    private static final int cqbg = 15;
    private static final int cqbh = 127;
    private static final int cqbi = 65535;

    private rqr() {
    }

    public static int aaa(List list, rrq rrq2) {
        int n;
        if (rrq2 == null) {
            return 0;
        }
        int n2 = n = list == null ? -1 : list.indexOf(rrq2);
        if (n < 0 || n >= 14) {
            return 15;
        }
        return n + 1;
    }

    public static int aaa(int n, int n2, boolean bl, int n3, int n4) {
        return rqr.aaa(n, n2, bl, n3, n4, 0);
    }

    public static int aaa(int n, int n2, boolean bl, int n3, int n4, int n5) {
        return rqr.aab(n, n2, bl, n3, n4) | Math.max(0, Math.min(65535, n5)) << 14;
    }

    private static int aab(int n, int n2, boolean bl, int n3, int n4) {
        return n & 7 | (n2 & 0xF) << 3 | (bl ? 128 : 0) | (n3 & 0xF) << 8 | (n4 & 3) << 12;
    }

    public static int fjb(int n) {
        return n & 7;
    }

    public static int fjc(int n) {
        return n >>> 3 & 0xF;
    }

    public static boolean fjd(int n) {
        return (n & 0x80) != 0;
    }

    public static int fje(int n) {
        return n >>> 8 & 0xF;
    }

    public static int fjf(int n) {
        return n >>> 14 & 0xFFFF;
    }

    public static int fjg(int n) {
        return n >>> 12 & 3;
    }

    public static int aas(double d, double d2) {
        return rqr.anu(d) | rqr.anu(d2) << 16;
    }

    private static int anu(double d) {
        if (Double.isNaN(d)) {
            return 0;
        }
        long l = Math.round(d);
        return (int)Math.max(0L, Math.min(65535L, l));
    }

    public static int fjh(int n) {
        return n & 0xFFFF;
    }

    public static int fji(int n) {
        return n >>> 16 & 0xFFFF;
    }

    public static int anv(double d) {
        if (Double.isNaN(d)) {
            return 0;
        }
        long l = Math.round(d * 10.0);
        return (int)Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, l));
    }

    public static double fjj(int n) {
        return (double)n / 10.0;
    }

    public static int aaf(int[] nArray, int[] nArray2) {
        int n = 0;
        for (int i = 0; i < 3; ++i) {
            n |= (rqr.aak(nArray, i) & 0xF) << 8 * i;
            n |= (rqr.aak(nArray2, i) & 0xF) << 8 * i + 4;
        }
        return n;
    }

    private static int aak(int[] nArray, int n) {
        return nArray != null && n < nArray.length ? nArray[n] : 0;
    }

    public static int apl(int n, int n2) {
        return n >>> 8 * n2 & 0xF;
    }

    public static int apm(int n, int n2) {
        return n >>> 8 * n2 + 4 & 0xF;
    }

    public static int aaa(int[] nArray, boolean[] blArray) {
        int n = 0;
        for (int i = 0; i < 3; ++i) {
            int n2 = Math.max(0, Math.min(100, rqr.aak(nArray, i)));
            n |= n2 << 8 * i;
            if (blArray == null || i >= blArray.length || !blArray[i]) continue;
            n |= 1 << 8 * i + 7;
        }
        return n;
    }

    public static int apn(int n, int n2) {
        return n >>> 8 * n2 & 0x7F;
    }

    public static boolean apo(int n, int n2) {
        return (n >>> 8 * n2 + 7 & 1) != 0;
    }

    public static String aiv(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        if (list == null) {
            return "";
        }
        int n = Math.min(list.size(), 14);
        for (int i = 0; i < n; ++i) {
            rrq rrq2;
            if (i > 0) {
                stringBuilder.append('|');
            }
            if ((rrq2 = (rrq)list.get(i)) == null) continue;
            stringBuilder.append(rrq2.xqg()).append('=').append(rrq2.getDisplayName().replace('|', ' ').replace('=', ' '));
        }
        return stringBuilder.toString();
    }

    public static List cnl(String string) {
        ArrayList<rrq> arrayList = new ArrayList<rrq>();
        if (string == null || string.isEmpty()) {
            return arrayList;
        }
        for (String string2 : string.split("\\|", -1)) {
            int n = string2.indexOf(61);
            arrayList.add(n < 0 ? null : rrq.aft(string2.substring(0, n), string2.substring(n + 1)));
        }
        return arrayList;
    }

    public static rrd aaa(rqm rqm2, long l) {
        rrd rrd2 = new rrd();
        List list = rqm2.xnp();
        rqp rqp2 = rqm2.xnr();
        rrd2.cdkn = rqr.aaa(rqm2.ele(), rqr.aaa(list, rqm2.xnm()), rqm2.xna() > 0L, rqr.aaa(list, rqm2.xnn()), rqm2.xnq(), rqm2.xnr().xnx() ? (int)Math.round(rqm2.xnr().xnu()) : 0);
        rrd2.cqgc = rqm2.xmy() ? rqr.afx(rqm2.xmz()) : (rqm2.ele() == 4 ? rqr.afx(rqm2.xnb() - l) : 0);
        rrd2.cqgd = rqr.aas(rqm2.xnd(), rqp2.xoe());
        rrd2.cqge = rqr.anv(rqm2.xnl());
        int[] nArray = new int[3];
        int[] nArray2 = new int[3];
        int[] nArray3 = new int[3];
        boolean[] blArray = new boolean[3];
        for (int i = 0; i < 3; ++i) {
            rpt rpt2 = rqm2.fix(i);
            nArray[i] = rqr.aaa(list, rpt2.xkq());
            nArray2[i] = rqr.aaa(list, rpt2.xkr());
            nArray3[i] = rqp2.xok() > 0.0 ? (int)Math.floor(rpt2.xkt() / rqp2.xok() * 100.0) : 0;
            blArray[i] = rpt2.gyj();
        }
        rrd2.cqgf = rqr.aaf(nArray, nArray2);
        rrd2.cqgg = rqr.aaa(nArray3, blArray);
        rrd2.cqgh = rqr.aiv(list);
        return rrd2;
    }

    private static int afx(long l) {
        if (l <= 0L) {
            return 0;
        }
        return (int)Math.min(Integer.MAX_VALUE, (l + 999L) / 1000L);
    }
}

