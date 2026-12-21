// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fn
extends eoj {
    public static final int iY = 1;
    public static final int iZ = 2;
    public static final int ja = 4;
    public static final int jb = 8;
    public static final int jc = 16;
    public static final int jd = 32;
    public static final int je = 64;
    public static final int jf = 128;
    public static final int jg = 256;
    public static final int jh = 512;
    public static final int ji = 1024;
    public static final int jj = 2048;
    public static final int jk = 1;
    public static final int jl = 2;
    public static final int jm = 0;
    public static final int jn = 1;
    public static final int jo = 2;
    public static final String[] jp = new String[]{"Forward", "BackWard", "PingPong"};
    private int jq = 0;
    private int jr = 0;
    private int js = 0;
    private int jt = 1;
    private float ju;
    private String SetName = "normal_idle";
    private boolean jv;
    private int jw;
    private double jx;
    private float jy;
    private float jz;
    private int jA;

    fn() {
        this.cd(3076);
    }

    public int dL() {
        return this.jr;
    }

    public void U(int n2) {
        this.jr = n2;
    }

    public int dM() {
        return this.jq;
    }

    public void V(int n2) {
        this.jq = n2;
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

    public int dS() {
        return this.jA;
    }

    public void X(int n2) {
        this.jA = n2;
    }

    public float dT() {
        return this.ju;
    }

    public void D(float f2) {
        this.ju = f2;
    }

    public int dU() {
        return this.js;
    }

    public void Y(int n2) {
        this.js = n2;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }
}

