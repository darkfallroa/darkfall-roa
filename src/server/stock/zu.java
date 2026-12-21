// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class zu {
    private static final double aaJ = 0.8;
    private static final double aaK = 0.25;
    private static final double aaL = 0.5;
    private final jhk aaM;
    public boolean aaN = false;
    private int aaO = -1;
    private double aaP = 0.0;
    private double aaQ = 0.0;
    private double aaR = 0.0;
    private int aaS = -1;

    public zu(jhk jhk2) {
        this.aaM = jhk2;
    }

    public int qN() {
        return this.aaS;
    }

    public boolean v(double d2) {
        if (this.aaN) {
            return true;
        }
        return d2 - this.aaQ < 0.5;
    }

    public void c(int n2, double d2) {
        if (this.aaO != n2) {
            this.aaO = n2;
        } else if (d2 - this.aaP <= 0.25 && d2 - this.aaQ >= 0.5) {
            this.d(n2, d2);
        }
        this.aaP = d2;
    }

    private String cM(int n2) {
        return arc.cM(n2);
    }

    private boolean w(double d2) {
        if (this.aaR == 0.0) {
            return false;
        }
        if (d2 >= this.aaR) {
            this.aaR = 0.0;
            this.aaS = -1;
            return false;
        }
        return true;
    }

    private void d(int n2, double d2) {
        if (this.aaN) {
            return;
        }
        if (this.w(d2)) {
            return;
        }
        keb keb2 = this.aaM.bPW().dy().iH().LI();
        if (keb2.bXH() != 3) {
            return;
        }
        if (keb2.aYH() == 3) {
            return;
        }
        if (keb2.bXY()) {
            return;
        }
        this.aaQ = d2;
        this.aaN = true;
        this.aaR = d2 + 0.8;
        this.aaS = n2;
    }
}

