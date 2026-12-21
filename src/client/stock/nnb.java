// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nnb
implements Cloneable {
    public static final int bugo = 0;
    public static final int bugp = 1;
    private int bugq = 0;
    private String bkgs = "No Name";
    private double Duration = 0.0;
    private int bugr;

    public nnb() {
    }

    public nnb(int n, float f, float f2, boolean bl) {
        this.bugq = n;
        this.Duration = f - f2;
    }

    public int snz() {
        return this.bugq;
    }

    public void dyu(int n) {
        this.bugq = n;
    }

    public String ral() {
        return this.bkgs;
    }

    public void blt(String string) {
        this.bkgs = string;
    }

    public double getDuration() {
        return this.Duration;
    }

    public void setDuration(double d) {
        this.Duration = d;
    }

    public int soa() {
        return this.bugr;
    }

    public void dyv(int n) {
        this.bugr = n;
    }

    public String toString() {
        return "AnimationSetID[" + this.bugq + "],AnimationSetName[" + this.bkgs + "], Type[" + this.bugr + "], Dur[" + this.Duration + "]";
    }

    protected final Object clone() {
        nnb nnb2 = (nnb)super.clone();
        return nnb2;
    }
}

