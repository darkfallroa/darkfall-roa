// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jqi
extends fxb {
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
    private String TextureName;
    private SFVector3 Position;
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
    private SFColorRGBA StartColor;
    private SFColorRGBA EndColor;
    private int NumParticles;
    private SFVector3 GS;
    private SFGUID aYz = null;

    jqi() {
        super(6658);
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

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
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

    public SFGUID bTz() {
        return this.aYz;
    }

    public void lo(SFGUID sFGUID) {
        this.aYz = sFGUID;
    }
}

