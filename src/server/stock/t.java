// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class t {
    private final int Size;
    private int T;
    private double[] value;
    private int[] U;

    private void a(int n2, double d2) {
        int n3 = 0;
        double d3 = n2;
        for (int i2 = 0; i2 < this.Size; ++i2) {
            if (!((double)this.U[i2] <= d3)) continue;
            d3 = this.U[i2];
            n3 = i2;
        }
        this.U[n3] = n2;
        this.value[n3] = d2;
    }

    private double d(int n2) {
        int n3 = 0;
        double d2 = 0.0;
        for (int i2 = 0; i2 < this.Size; ++i2) {
            if (n2 - this.U[i2] > this.T) continue;
            d2 += this.value[i2];
            ++n3;
        }
        if (n3 < 1) {
            return 0.0;
        }
        return d2 / (double)n3;
    }

    public double b(int n2, double d2) {
        this.a(n2, d2);
        return this.d(n2);
    }

    public t(int n2, int n3) {
        this.Size = n2;
        this.T = n3;
        this.value = new double[this.Size];
        this.U = new int[this.Size];
        for (int i2 = 0; i2 < this.Size; ++i2) {
            this.U[i2] = -1;
            this.value[i2] = 0.0;
        }
    }
}

