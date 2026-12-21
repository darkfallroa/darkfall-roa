// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dxr
implements Cloneable {
    private int eJL = 1;
    private double eJM;
    private double eJN;
    private double eJO;
    private boolean eJP = false;
    private boolean eJQ = false;
    private double eJR = 0.0;
    private double eJS = 0.0;

    public int axv() {
        return this.eJL;
    }

    public void pB(int n2) {
        this.eJL = n2;
    }

    public double axw() {
        return this.eJM;
    }

    public void ai(double d2) {
        this.eJM = d2;
    }

    public double axx() {
        return this.eJN;
    }

    public void aj(double d2) {
        this.eJN = d2;
    }

    public double axy() {
        return this.eJO;
    }

    public void ak(double d2) {
        this.eJO = d2;
    }

    public String toString() {
        return "Dur [" + this.eJM + "], Delay[" + this.eJN + ", StartPoint[" + this.eJO + "]";
    }

    public boolean axz() {
        return this.eJP;
    }

    public void gw(boolean bl2) {
        this.eJP = bl2;
    }

    public boolean axA() {
        return this.eJQ;
    }

    public void gx(boolean bl2) {
        this.eJQ = bl2;
    }

    public double axB() {
        return this.eJR;
    }

    public void al(double d2) {
        this.eJR = d2;
    }

    public double axC() {
        return this.eJS;
    }

    public void am(double d2) {
        this.eJS = d2;
    }

    protected final Object clone() {
        dxr dxr2 = (dxr)super.clone();
        return dxr2;
    }
}

