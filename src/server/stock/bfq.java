// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bfq
implements Cloneable {
    public static final int COMPLETE = 0;
    public static final int coO = 1;
    private int coP = 0;
    private String coQ = "No Name";
    private double Duration = 0.0;
    private int coR;

    public bfq() {
    }

    public bfq(int n2, float f2, float f3, boolean bl2) {
        this.coP = n2;
        this.Duration = f2 - f3;
    }

    public int Lu() {
        return this.coP;
    }

    public void hq(int n2) {
        this.coP = n2;
    }

    public String Lv() {
        return this.coQ;
    }

    public void dI(String string) {
        this.coQ = string;
    }

    public double getDuration() {
        return this.Duration;
    }

    public void setDuration(double d2) {
        this.Duration = d2;
    }

    public int Lw() {
        return this.coR;
    }

    public void hr(int n2) {
        this.coR = n2;
    }

    public String toString() {
        return "AnimationSetID[" + this.coP + "],AnimationSetName[" + this.coQ + "], Type[" + this.coR + "], Dur[" + this.Duration + "]";
    }

    protected final Object clone() {
        bfq bfq2 = (bfq)super.clone();
        return bfq2;
    }
}

