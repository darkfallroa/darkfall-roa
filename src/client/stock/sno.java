// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class sno {
    public static final double cyob = 24.0;
    public static final double cyoc = 16.0;
    private double btzh = 16.0;
    private double auw = 0.0;
    private boolean ypm = false;

    public boolean aot(double d) {
        double d2;
        if (!this.ypm) {
            this.auw = d;
            this.ypm = true;
        }
        if ((d2 = d - this.auw) > 0.0) {
            this.btzh += d2 * 24.0;
            if (this.btzh > 16.0) {
                this.btzh = 16.0;
            }
            this.auw = d;
        }
        if (this.btzh >= 1.0) {
            this.btzh -= 1.0;
            return true;
        }
        return false;
    }
}

