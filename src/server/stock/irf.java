// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class irf {
    protected double aDn;
    private double jem;

    protected irf() {
    }

    public irf(double d2, double d3) {
        this.jem = d3;
        this.bt(d2);
    }

    public boolean bs(double d2) {
        return d2 > this.aDn;
    }

    public void bt(double d2) {
        this.aDn = d2 + this.jem;
    }

    public String bu(double d2) {
        return "EndTime = " + this.aDn + ", TimerDuration = " + this.jem + ", TimeLeft = " + (this.aDn - d2);
    }

    public String toString() {
        return "EndTime = " + this.aDn + ", TimerDuration = " + this.jem;
    }
}

