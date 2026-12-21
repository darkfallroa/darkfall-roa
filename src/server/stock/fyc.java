// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fyc
implements Cloneable {
    public static final int jk = 1;
    public static final int jl = 2;
    public static final int jm = 0;
    public static final int jn = 1;
    public static final int jo = 2;
    public static final String[] jp = new String[]{"Forward", "Backward", "PingPong"};
    private int jr = 0;
    private float ju = 1.0f;
    private int gZq;
    private int mb = 0;
    private String SetName;
    private boolean jv = true;
    private int jw = 0;
    private double jx = 0.0;
    private float jy = 0.0f;
    private float jz = 0.0f;

    public int dL() {
        return this.jr;
    }

    public void U(int n2) {
        assert (this.jr == 0) : "Trying to set the Track priority two times!!!";
        this.jr = n2;
    }

    public int dN() {
        return this.jw;
    }

    public void W(int n2) {
        this.jw = n2;
    }

    public boolean dO() {
        return this.jv;
    }

    public void o(boolean bl2) {
        this.jv = bl2;
    }

    public float dP() {
        return this.jy;
    }

    public void B(float f2) {
        this.jy = f2;
    }

    public float dQ() {
        return this.jz;
    }

    public void C(float f2) {
        this.jz = f2;
    }

    public double dR() {
        return this.jx;
    }

    public void g(double d2) {
        this.jx = d2;
    }

    public int fp() {
        return this.mb;
    }

    public void ag(int n2) {
        this.mb = n2;
    }

    public String Lv() {
        return this.SetName;
    }

    public void dI(String string) {
        this.SetName = string;
    }

    public float dT() {
        return this.ju;
    }

    public void D(float f2) {
        this.ju = f2;
    }

    public int aYF() {
        return this.gZq;
    }

    public void uR(int n2) {
        this.gZq = n2;
    }

    public String toString() {
        return "TrackNr = " + this.jw + ", SetName = " + this.SetName;
    }

    protected final Object clone() {
        fyc fyc2 = (fyc)super.clone();
        return fyc2;
    }
}

