// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class kkq {
    private static final float kyZ = 0.05f;
    private static final float kza = 10000.0f;
    private static final double kzb = 1.0E-4;
    private static final float kzc = 10000.0f;
    private static final float kzd = 100000.0f;
    private int eug;
    private float kze = 0.0f;
    private static Random aHG;

    public kkq() {
        aHG = new Random();
    }

    public void Hs(int n2) {
        this.kze += (float)n2 * 0.05f;
    }

    public String ccl() {
        return hsj.bvJ().getName(this.eug);
    }

    public float ccm() {
        if (this.eug == lft.lfO) {
            return 10000.0f;
        }
        if (this.eug == lft.lfP) {
            return 100000.0f;
        }
        return 10000.0f;
    }

    public boolean ccn() {
        if (this.kze < this.ccm()) {
            return false;
        }
        return aHG.nextDouble() < 1.0E-4;
    }

    public final int cco() {
        return this.eug;
    }

    public final void Ht(int n2) {
        this.eug = n2;
    }

    public final int ccp() {
        int n2 = (int)this.kze;
        this.kze = 0.0f;
        return n2;
    }

    public final int ccq() {
        return (int)this.kze;
    }

    public final void jv(float f2) {
        this.kze = f2;
        if (this.kze < 0.0f) {
            assert (false);
            this.kze = 0.0f;
        }
    }
}

