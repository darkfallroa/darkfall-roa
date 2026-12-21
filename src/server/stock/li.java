// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class li
extends cgd {
    public static final int rI = 1;
    public static final int rJ = 2;
    public static final int rK = 4;
    public static final int rL = 8;
    public static final int rM = 16;
    public static final int rN = 32;
    private int rO = 0;
    private int rP = 0;
    private lkp rQ = null;
    private lkp rR = null;
    private float Power = 0.0f;

    li() {
        this.cd(3589);
    }

    public int hG() {
        return this.rO;
    }

    public void aK(int n2) {
        this.rO = n2;
    }

    public int hH() {
        return this.rP;
    }

    public void aL(int n2) {
        this.rP = n2;
    }

    public lkp hI() {
        return this.rQ;
    }

    public void a(lkp lkp2) {
        this.rQ = lkp2;
    }

    public lkp hJ() {
        return this.rR;
    }

    public void b(lkp lkp2) {
        this.rR = lkp2;
    }

    public float getPower() {
        return this.Power;
    }

    public void setPower(float f2) {
        this.Power = f2;
    }
}

