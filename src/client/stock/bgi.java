// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bgi {
    private final int jgc;
    private int jgd;
    private double[] jge;
    private int[] jgf;

    private void aab(int n, double d) {
        int n2 = 0;
        double d2 = n;
        for (int i = 0; i < this.jgc; ++i) {
            if (!((double)this.jgf[i] <= d2)) continue;
            d2 = this.jgf[i];
            n2 = i;
        }
        this.jgf[n2] = n;
        this.jge[n2] = d;
    }

    private double asy(int n) {
        int n2 = 0;
        double d = 0.0;
        for (int i = 0; i < this.jgc; ++i) {
            if (n - this.jgf[i] > this.jgd) continue;
            d += this.jge[i];
            ++n2;
        }
        if (n2 < 1) {
            return 0.0;
        }
        return d / (double)n2;
    }

    public double aac(int n, double d) {
        this.aab(n, d);
        return this.asy(n);
    }

    public bgi(int n, int n2) {
        this.jgc = n;
        this.jgd = n2;
        this.jge = new double[this.jgc];
        this.jgf = new int[this.jgc];
        for (int i = 0; i < this.jgc; ++i) {
            this.jgf[i] = -1;
            this.jge[i] = 0.0;
        }
    }
}

