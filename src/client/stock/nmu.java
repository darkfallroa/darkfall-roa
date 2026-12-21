// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmu
implements Cloneable {
    public static final int bufe = 0;
    public static final int buff = 1;
    public static final String[] bufg = new String[]{"PureDistance", "XZPlaneDistance"};
    private int bkfj = 0;
    private double bkfl = 0.0;
    private String bkgs = null;

    public int qzr() {
        return this.bkfj;
    }

    public void dod(int n) {
        this.bkfj = n;
    }

    public String ral() {
        return this.bkgs;
    }

    public void blt(String string) {
        this.bkgs = string;
    }

    public double qzs() {
        return this.bkfl;
    }

    public void aif(double d) {
        this.bkfl = d;
    }

    public String toString() {
        return "DistanceTimer: AnimationDistanceType=" + this.bkfj + ", DeltaTimePrUnit=" + this.bkfl + ", AnimationSetName=" + this.bkgs;
    }

    public Object clone() {
        nmu nmu2 = (nmu)super.clone();
        return nmu2;
    }
}

