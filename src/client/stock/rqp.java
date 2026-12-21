// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rqp {
    private static final long cpzn = 1000L;
    private final long cpzo;
    private final long cpzp;
    private final long cpzq;
    private final long cpzr;
    private final long cpzs;
    private final double cpzt;
    private final double cpzu;
    private final double cpzv;
    private final double cpzw;
    private final double cpzx;
    private final double cpzy;
    private final double cpzz;
    private final double cqaa;
    private final double cqab;
    private final double cqac;
    private final double cqad;
    private final double cqae;
    private final long cqaf;
    private final long cqag;
    private final double cqah;
    private final double cqai;
    private final double cqaj;
    private final long cqak;

    public rqp(long l, long l2, long l3, long l4, long l5, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, long l6, long l7, double d13) {
        this(l, l2, l3, l4, l5, d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, l6, l7, d13, d2, 7.5, 21600000L);
    }

    public rqp(long l, long l2, long l3, long l4, long l5, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, long l6, long l7, double d13, double d14, double d15, long l8) {
        this.cpzo = l;
        this.cpzp = l2;
        this.cpzq = l3;
        this.cpzr = l4;
        this.cpzs = l5;
        this.cpzt = d;
        this.cpzu = d2;
        this.cpzv = d3;
        this.cpzw = d4;
        this.cpzx = d5;
        this.cpzy = d6;
        this.cpzz = d7;
        this.cqaa = d8;
        this.cqab = d9;
        this.cqac = d10;
        this.cqad = d11;
        this.cqae = d12;
        this.cqaf = l6;
        this.cqag = l7;
        this.cqah = d13;
        this.cqai = d14;
        this.cqaj = d15;
        this.cqak = l8;
    }

    public static rqp xns() {
        return new rqp(300000L, 1800000L, 180000L, 43200000L, 21600000L, 0.75, 9000.0, 10.0, 15.0, 5.0, 10.0, 15.0, 100.0, 1.0, 1.5, 2.0, 2.0, 120000L, 1800000L, 0.25, 12000.0, 7.5, 21600000L);
    }

    public static rqp xnt() {
        return new rqp(60000L, 900000L, 60000L, 300000L, 120000L, 0.75, 300.0, 10.0, 15.0, 5.0, 10.0, 15.0, 100.0, 1.0, 1.5, 2.0, 2.0, 30000L, 1800000L, 0.25, 400.0, 7.5, 300000L);
    }

    public double fja(int n) {
        if (n <= 0) {
            return 0.0;
        }
        if (n == 1) {
            return this.cqab;
        }
        if (n == 2) {
            return this.cqac;
        }
        return this.cqad;
    }

    public double xnu() {
        return this.cqai;
    }

    public double xnv() {
        return this.cqaj;
    }

    public long xnw() {
        return this.cqak;
    }

    public boolean xnx() {
        return this.cqai > this.cpzu && this.cqaj > 0.0;
    }

    public long xny() {
        return this.cpzo;
    }

    public long xnz() {
        return this.cpzp;
    }

    public long xoa() {
        return this.cpzq;
    }

    public long xob() {
        return this.cpzr;
    }

    public long xoc() {
        return this.cpzs;
    }

    public double xod() {
        return this.cpzt;
    }

    public double xoe() {
        return this.cpzu;
    }

    public double xof() {
        return this.cpzv;
    }

    public double xog() {
        return this.cpzw;
    }

    public double xoh() {
        return this.cpzx;
    }

    public double xoi() {
        return this.cpzy;
    }

    public double xoj() {
        return this.cpzz;
    }

    public double xok() {
        return this.cqaa;
    }

    public double xol() {
        return this.cqab;
    }

    public double xom() {
        return this.cqac;
    }

    public double xon() {
        return this.cqad;
    }

    public double xoo() {
        return this.cqae;
    }

    public long xop() {
        return this.cqaf;
    }

    public long xoq() {
        return this.cqag;
    }

    public double xor() {
        return this.cqah;
    }

    public String toString() {
        return "SFRuneConquestRules[prepMs=" + this.cpzo + " battleMs=" + this.cpzp + " overtimeMaxMs=" + this.cpzq + " conquestProtectionMs=" + this.cpzr + " defenceProtectionMs=" + this.cpzs + " defenceFraction=" + this.cpzt + " stabilityMax=" + this.cpzu + " drain=" + this.cpzv + "/" + this.cpzw + " regen=" + this.cpzx + "/" + this.cpzy + "/" + this.cpzz + " capturePoints=" + this.cqaa + " speeds=" + this.cqab + "/" + this.cqac + "/" + this.cqad + " maxStep=" + this.cqae + " regroupMs=" + this.cqaf + " voidAfterMs=" + this.cqag + " nearing=" + this.cqah + "]";
    }
}

