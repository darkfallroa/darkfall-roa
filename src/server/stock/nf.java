// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nf
extends lfg {
    public static final int FR = 1;
    public static final int FS = 2;
    public static final int FT = 4;
    public static final int FU = 8;
    public static final int FV = 16;
    public static final int FW = 32;
    public static final int FX = 64;
    public static final int FY = 128;
    public static final int FZ = 256;
    public static final int Ga = 512;
    public static final int Gb = 1024;
    public static final int Gc = 2048;
    public static final int Gd = 4096;
    public static final int Ge = 8192;
    public static final int Gf = 16384;
    public static final int Gg = 32768;
    public static final int Gh = 65536;
    public static final int Gi = 131072;
    public static final int Gj = 262144;
    public static final int Gk = 524288;
    public static final int Gl = 0x100000;
    public static final int Gm = 0x200000;
    public static final int Gn = 0x400000;
    public static final int Go = 0x800000;
    public static final int Gp = 0x1000000;
    public static final int Gq = 0x2000000;
    public static final int Gr = 0x4000000;
    public static final int oT = 0x8000000;
    public static final int Gs = 0x10000000;
    private int Gt;
    private String TextureName = "";
    private SFVector3 Position = new SFVector3();
    private float Gu;
    private float Gv;
    private float Gw;
    private float Gx;
    private float Gy;
    private float Gz;
    private float GA;
    private float GB;
    private float GC;
    private float GD;
    private float GE;
    private float GF;
    private float GG;
    private float GH;
    private float GI;
    private float GJ;
    private float GK;
    private float GL;
    private float GM;
    private float GN;
    private float GO;
    private float GP;
    private lkp GQ;
    private lkp GR;
    private int NumParticles;
    private SFVector3 GS;

    nf() {
        this.cd(2562);
        this.Gu = 6.0f;
        this.Gv = 2.0f;
        this.Gw = 0.95f;
        this.Gx = 4.0f;
        this.Gy = 8.0f;
        this.Gz = 0.0f;
        this.GA = 200.0f;
        this.GB = 2.0f;
        this.GC = 1.0f;
        this.GD = 1.67f;
        this.GE = 0.4f;
        this.GF = 1.33f;
        this.GG = 0.0f;
        this.GH = 6.0f;
        this.GI = 0.6f;
        this.GJ = 20.21f;
        this.GK = 0.0f;
        this.GL = 1.93f;
        this.GM = 10.0f;
        this.GN = 0.73f;
        this.GO = 0.1f;
        this.GP = 0.2f;
        this.NumParticles = 200;
        this.GQ = new lkp(1.0f, 1.0f, 1.0f, 1.0f);
        this.GR = new lkp(0.2f, 0.2f, 0.1f, 0.0f);
        this.GS = new SFVector3(0.0f, 0.0f, 1.0f);
    }

    public int kb() {
        return this.Gt;
    }

    public void bu(int n2) {
        this.Gt = n2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float kc() {
        return this.Gu;
    }

    public void N(float f2) {
        this.Gu = f2;
    }

    public float kd() {
        return this.Gv;
    }

    public void O(float f2) {
        this.Gv = f2;
    }

    public float ke() {
        return this.Gw;
    }

    public void P(float f2) {
        this.Gw = f2;
        dkh.c(0, this.getClass().getName(), "LaunchAccel is: " + this.Gw);
    }

    public float kf() {
        return this.Gx;
    }

    public void Q(float f2) {
        this.Gx = f2;
    }

    public float kg() {
        return this.Gy;
    }

    public void R(float f2) {
        this.Gy = f2;
    }

    public float kh() {
        return this.Gz;
    }

    public void S(float f2) {
        this.Gz = f2;
    }

    public float ki() {
        return this.GA;
    }

    public void T(float f2) {
        this.GA = f2;
    }

    public float kj() {
        return this.GB;
    }

    public void U(float f2) {
        this.GB = f2;
    }

    public float kk() {
        return this.GC;
    }

    public void V(float f2) {
        this.GC = f2;
    }

    public float kl() {
        return this.GD;
    }

    public void W(float f2) {
        this.GD = f2;
    }

    public float km() {
        return this.GE;
    }

    public void X(float f2) {
        this.GE = f2;
    }

    public float kn() {
        return this.GF;
    }

    public void Y(float f2) {
        this.GF = f2;
    }

    public float ko() {
        return this.GG;
    }

    public void Z(float f2) {
        this.GG = f2;
    }

    public float kp() {
        return this.GH;
    }

    public void aa(float f2) {
        this.GH = f2;
    }

    public float kq() {
        return this.GI;
    }

    public void ab(float f2) {
        this.GI = f2;
    }

    public float kr() {
        return this.GJ;
    }

    public void ac(float f2) {
        this.GJ = f2;
    }

    public float ks() {
        return this.GK;
    }

    public void ad(float f2) {
        this.GK = f2;
    }

    public float kt() {
        return this.GL;
    }

    public void ae(float f2) {
        this.GL = f2;
    }

    public float ku() {
        return this.GM;
    }

    public void af(float f2) {
        this.GM = f2;
    }

    public float kv() {
        return this.GN;
    }

    public void ag(float f2) {
        this.GN = f2;
    }

    public float kw() {
        return this.GO;
    }

    public void ah(float f2) {
        this.GO = f2;
    }

    public float kx() {
        return this.GP;
    }

    public void ai(float f2) {
        this.GP = f2;
    }

    public lkp ky() {
        return this.GQ;
    }

    public void c(lkp lkp2) {
        this.GQ = lkp2;
    }

    public lkp kz() {
        return this.GR;
    }

    public void d(lkp lkp2) {
        this.GR = lkp2;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
    }
}

