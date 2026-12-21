// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ccp {
    private static final double dyk = 5.0;
    private static final double dyl = 0.2;
    public final int dym;
    public boolean aaN = false;
    public double dyn = 0.0;
    public double aaR = 0.0;

    public ccp(int n2) {
        this.dym = n2;
    }

    public String abM() {
        return arc.cM(this.dym);
    }

    public boolean w(double d2) {
        if (this.aaR == 0.0) {
            return false;
        }
        if (d2 >= this.aaR) {
            this.aaR = 0.0;
            return false;
        }
        return true;
    }

    public void S(double d2) {
        if (this.aaN) {
            return;
        }
        if (this.w(d2)) {
            return;
        }
        if (this.dyn > 0.0 && d2 - this.dyn <= 0.2) {
            this.aaN = true;
            this.dyn = 0.0;
            this.aaR = d2 + 5.0;
        } else {
            this.dyn = d2;
        }
    }
}

