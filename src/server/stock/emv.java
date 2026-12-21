// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class emv
extends eoj {
    public static int fsv = 1;
    public static int fsw = 2;
    public static int fsx = 4;
    public static int fsy = 8;
    public static int fsz = 16;
    public static int fsA = 32;
    public static int fsB = 64;
    public static int fsC = 128;
    public static int fsD = 0;
    public static int fsE = 1;
    private int fsF;
    private int fsG;
    private int iW;
    private int bvW;
    private boolean fsH;
    private double XB;
    private double fsI;
    private double Duration;
    private float fsJ;
    private float fsK;

    emv() {
        this.cd(3078);
    }

    public int aEK() {
        return this.fsF;
    }

    public void qO(int n2) {
        this.fsF = n2;
    }

    public int aEL() {
        return this.fsG;
    }

    public void qP(int n2) {
        this.fsG = n2;
    }

    public int dJ() {
        return this.iW;
    }

    public void T(int n2) {
        this.iW = n2;
    }

    public int aEM() {
        return this.bvW;
    }

    public void qQ(int n2) {
        this.bvW = n2;
    }

    public boolean aEN() {
        return this.fsH;
    }

    public void hq(boolean bl2) {
        this.fsH = bl2;
    }

    public double qh() {
        return this.XB;
    }

    public void t(double d2) {
        this.XB = d2;
    }

    public double aEO() {
        return this.fsI;
    }

    public void ar(double d2) {
        this.fsI = d2;
    }

    public double getDuration() {
        return this.Duration;
    }

    public void setDuration(double d2) {
        this.Duration = d2;
    }

    public float aEP() {
        return this.fsJ;
    }

    public void fG(float f2) {
        this.fsJ = f2;
    }

    public float aEQ() {
        return this.fsK;
    }

    public void fH(float f2) {
        this.fsK = f2;
    }
}

