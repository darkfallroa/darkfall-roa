// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gyw {
    private static final double aaJ = 3.0;
    private static final double hOn = 0.5;
    private final jhk aaM;
    public boolean aaN = false;
    private double hOo = 0.0;
    private double aaR = 0.0;

    public gyw(jhk jhk2) {
        this.aaM = jhk2;
    }

    public void S(double d2) {
        if (d2 - this.hOo >= 0.5) {
            this.aH(d2);
        }
    }

    private boolean w(double d2) {
        if (this.aaR == 0.0) {
            return false;
        }
        if (d2 >= this.aaR) {
            this.aaR = 0.0;
            return false;
        }
        return true;
    }

    private void aH(double d2) {
        if (this.aaN) {
            return;
        }
        if (this.w(d2)) {
            return;
        }
        keb keb2 = this.aaM.bPW().dy().iH().LI();
        if (keb2.bXY()) {
            return;
        }
        assert (keb2.bXX());
        this.hOo = d2;
        this.aaN = true;
        this.aaR = d2 + 3.0;
    }

    public boolean aI(double d2) {
        if (this.aaN) {
            return true;
        }
        return d2 - this.hOo < 0.5;
    }
}

