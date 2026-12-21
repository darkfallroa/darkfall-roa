// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cuh
implements Cloneable {
    public static final int bvQ = 0;
    public static final int bvR = 1;
    public static final String[] eac = new String[]{"PureDistance", "XZPlaneDistance"};
    private int bvT = 0;
    private double bvV = 0.0;
    private String coQ = null;

    public int Ib() {
        return this.bvT;
    }

    public void gP(int n2) {
        this.bvT = n2;
    }

    public String Lv() {
        return this.coQ;
    }

    public void dI(String string) {
        this.coQ = string;
    }

    public double Id() {
        return this.bvV;
    }

    public void I(double d2) {
        this.bvV = d2;
    }

    public String toString() {
        return "DistanceTimer: AnimationDistanceType=" + this.bvT + ", DeltaTimePrUnit=" + this.bvV + ", AnimationSetName=" + this.coQ;
    }

    public Object clone() {
        cuh cuh2 = (cuh)super.clone();
        return cuh2;
    }
}

