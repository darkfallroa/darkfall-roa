// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpv {
    public static final int cpor = 1;
    public static final int cpos = 2;
    public static final int cpot = 4;
    public static final int cpou = 8;
    public static final int cpov = 16;
    public static final int cpow = 32;
    public static final int cpox = 64;
    public static final int cpoy = 127;
    public static final double cpoz = 5.0;
    public static final double cppa = 2.0;
    public static final double cppb = 0.5;
    private final double cppc;
    private rrd cppd;
    private double cppe;
    private double cppf;
    private double cppg;
    private int cpph;

    public rpv(double d) {
        this.cppc = d > 0.0 && !Double.isInfinite(d) ? d : 0.5;
    }

    public double xkw() {
        return this.cppc;
    }

    public rrd aaa(rrd rrd2, double d) {
        boolean bl;
        this.cpph = 0;
        if (rrd2 == null) {
            return rpv.aaa(this.cppd);
        }
        if (this.cppd == null) {
            this.cppd = rpv.aaa(rrd2);
            this.cppe = d;
            this.cppf = d;
            this.cppg = d;
            this.cpph = 127;
            return rpv.aaa(this.cppd);
        }
        boolean bl2 = rrd2.cdkn != this.cppd.cdkn;
        boolean bl3 = rqr.fjb(rrd2.cdkn) != rqr.fjb(this.cppd.cdkn) || rqr.fjd(rrd2.cdkn) != rqr.fjd(this.cppd.cdkn);
        boolean bl4 = rrd2.cqge != this.cppd.cqge;
        boolean bl5 = rrd2.cqgf != this.cppd.cqgf;
        boolean bl6 = bl = !rpv.afo(rrd2.cqgh, this.cppd.cqgh);
        if (bl2) {
            this.cppd.cdkn = rrd2.cdkn;
            this.cpph |= 1;
        }
        if (bl4) {
            this.cppd.cqge = rrd2.cqge;
            this.cpph |= 8;
        }
        if (bl5) {
            this.cppd.cqgf = rrd2.cqgf;
            this.cpph |= 0x10;
        }
        if (bl) {
            this.cppd.cqgh = rrd2.cqgh;
            this.cpph |= 0x40;
        }
        if (rrd2.cqgc != this.cppd.cqgc && (bl3 || d - this.cppe >= 5.0)) {
            this.cppd.cqgc = rrd2.cqgc;
            this.cppe = d;
            this.cpph |= 2;
        }
        if (rrd2.cqgd != this.cppd.cqgd && (bl4 || bl3 || d - this.cppf >= 2.0)) {
            this.cppd.cqgd = rrd2.cqgd;
            this.cppf = d;
            this.cpph |= 4;
        }
        if (rrd2.cqgg != this.cppd.cqgg && (bl2 || bl5 || d - this.cppg >= this.cppc)) {
            this.cppd.cqgg = rrd2.cqgg;
            this.cppg = d;
            this.cpph |= 0x20;
        }
        return rpv.aaa(this.cppd);
    }

    public int xkx() {
        return this.cpph;
    }

    public rrd xky() {
        return rpv.aaa(this.cppd);
    }

    public void reset() {
        this.cppd = null;
        this.cpph = 0;
    }

    public static rrd aaa(rrd rrd2) {
        if (rrd2 == null) {
            return null;
        }
        rrd rrd3 = new rrd();
        rrd3.cdkn = rrd2.cdkn;
        rrd3.cqgc = rrd2.cqgc;
        rrd3.cqgd = rrd2.cqgd;
        rrd3.cqge = rrd2.cqge;
        rrd3.cqgf = rrd2.cqgf;
        rrd3.cqgg = rrd2.cqgg;
        rrd3.cqgh = rrd2.cqgh;
        return rrd3;
    }

    private static boolean afo(String string, String string2) {
        return string == null ? string2 == null : string.equals(string2);
    }

    public static String fip(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = new String[]{"STATE", "TIME_LEFT", "STABILITY", "RATE", "ALTAR_SIDES", "ALTAR_PROGRESS", "SIDES"};
        for (int i = 0; i < stringArray.length; ++i) {
            if ((n & 1 << i) == 0) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append('|');
            }
            stringBuilder.append(stringArray[i]);
        }
        return stringBuilder.length() == 0 ? "-" : stringBuilder.toString();
    }
}

