// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nkj {
    protected double gcg;
    protected double StartTime;
    private double btyg;

    protected nkj() {
    }

    public nkj(double d, double d2) {
        this.btyg = d2;
        this.StartTime = d;
        this.aiq(d);
    }

    public boolean aip(double d) {
        return d > this.gcg;
    }

    public void aiq(double d) {
        this.gcg = d + this.btyg;
    }

    public String air(double d) {
        return "EndTime = " + this.gcg + ", TimerDuration = " + this.btyg + ", TimeLeft = " + (this.gcg - d);
    }

    public double ais(double d) {
        return this.gcg - d;
    }

    public double ait(double d) {
        return d - this.StartTime;
    }

    public String toString() {
        return "EndTime = " + this.gcg + ", TimerDuration = " + this.btyg;
    }
}

