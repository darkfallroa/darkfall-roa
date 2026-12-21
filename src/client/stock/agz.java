// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class agz {
    public static final aij dfp = new aij();
    private float dfq = dfp.auk();
    private double dfr = Double.MAX_VALUE;
    private double dfs = Double.MAX_VALUE;
    private boolean dft = true;

    public float asd() {
        return this.dfq;
    }

    public boolean aaa(SFGameTime sFGameTime, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (!dfp.aui()) {
            if (this.dfq != dfp.auk()) {
                this.dfq = dfp.auk();
                return true;
            }
            return false;
        }
        double d = sFGameTime.TotalTime;
        if (this.dfr == Double.MAX_VALUE) {
            this.dfr = d;
            this.dfs = d;
            return false;
        }
        float f = dfp.auo();
        float f2 = dfp.aup();
        float f3 = dfp.aul();
        float f4 = dfp.aum();
        float f5 = dfp.aty();
        float f6 = dfp.aun();
        float f7 = dfp.auj();
        float f8 = dfp.auk();
        if (this.dfq > f8 || this.dfq > f7 && (float)n > f5 + f6) {
            float f9;
            if (this.dft) {
                this.dfs = d;
                f9 = (float)(d - this.dfr);
            } else {
                f9 = (float)(d - this.dfs);
            }
            this.dft = false;
            this.dfr = d;
            assert (f9 > 0.0f);
            float f10 = Math.min(f2, f9 * f3 / 60.0f);
            if (f10 < f) {
                return false;
            }
            this.dfq = nhd.aax(this.dfq - f10, f7, f8);
            this.dfr = d;
            this.dfs = d;
            return true;
        }
        if (this.dfq < f7 || this.dfq < f8 && (float)n < f5 - f6) {
            float f11;
            if (this.dft) {
                f11 = (float)(d - this.dfs);
            } else {
                this.dfs = d;
                f11 = (float)(d - this.dfr);
            }
            this.dft = true;
            this.dfr = d;
            assert (f11 >= 0.0f);
            if (this.dfq >= f8) {
                return false;
            }
            float f12 = Math.min(f2, f11 * f4 / 60.0f);
            if (f12 < f) {
                return false;
            }
            this.dfq = nhd.aax(this.dfq + f12, f7, f8);
            this.dfr = d;
            this.dfs = d;
            return true;
        }
        this.dfs = d;
        this.dfr = d;
        return false;
    }
}

