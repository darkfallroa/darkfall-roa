// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class sbi {
    private final int[] ctze;
    private int chag;
    private final double ctzf;
    private double ctzg = Double.NEGATIVE_INFINITY;

    sbi(int n, double d) {
        this.ctze = new int[n];
        this.ctzf = d;
    }

    void acn(int n, int n2, int n3) {
        int n4 = qsz.abx(n, n2, n3);
        for (int i = 0; i < this.chag; ++i) {
            if (!sbi.arf(this.ctze[i], n4)) continue;
            this.ctze[i] = n4;
            return;
        }
        if (this.chag < this.ctze.length) {
            this.ctze[this.chag++] = n4;
        }
    }

    int are(int n, int n2) {
        for (int i = 0; i < this.chag; ++i) {
            if (qsz.fbc(this.ctze[i]) != n || qsz.fbd(this.ctze[i]) != n2) continue;
            return qsz.fbe(this.ctze[i]);
        }
        return -2;
    }

    int size() {
        return this.chag;
    }

    int aoo(double d) {
        if (this.chag == 0 || d - this.ctzg < this.ctzf) {
            return -1;
        }
        int n = this.ctze[0];
        System.arraycopy(this.ctze, 1, this.ctze, 0, this.chag - 1);
        --this.chag;
        this.ctzg = d;
        return n;
    }

    double aop(double d) {
        if (this.chag == 0) {
            return -1.0;
        }
        return Math.max(0.0, this.ctzg + this.ctzf - d);
    }

    private static boolean arf(int n, int n2) {
        return qsz.fbc(n) == qsz.fbc(n2) && qsz.fbd(n) == qsz.fbd(n2);
    }
}

