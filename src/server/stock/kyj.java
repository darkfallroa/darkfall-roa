// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kyj
extends emy {
    public static int dCR = 1;
    public static int dCS = 2;
    public static int dCT = 4;
    public static int dCU = 8;
    public static int dCV = 16;
    public static int dCW = 32;
    public static int dCX = 64;
    public static int dCY = 128;
    public static int dCZ = 256;
    public static int dDa = 512;
    private int dDb = 0;
    private SFColorRGBA dDc = null;
    private SFColorRGBA dDd = null;
    private SFColorRGBA dDe = null;
    private SFColorRGBA dDf = null;
    private SFColorRGBA dDg = null;
    private float LerpFrequency = 0.0f;
    private SFColorRGBA dDh = null;
    private SFColorRGBA dDi = null;
    private SFColorRGBA dDj = null;
    private SFColorRGBA dDk = null;
    private boolean V = false;

    kyj() {
        this.cd(1540);
    }

    public int adx() {
        return this.dDb;
    }

    public void lr(int n2) {
        this.dDb = n2;
    }

    public SFColorRGBA ady() {
        return this.dDc;
    }

    public void v(SFColorRGBA sFColorRGBA) {
        this.dDc = sFColorRGBA;
    }

    public SFColorRGBA adz() {
        return this.dDd;
    }

    public void w(SFColorRGBA sFColorRGBA) {
        this.dDd = sFColorRGBA;
    }

    public SFColorRGBA adA() {
        return this.dDe;
    }

    public void x(SFColorRGBA sFColorRGBA) {
        this.dDe = sFColorRGBA;
    }

    public SFColorRGBA adB() {
        return this.dDf;
    }

    public void y(SFColorRGBA sFColorRGBA) {
        this.dDf = sFColorRGBA;
    }

    public SFColorRGBA adC() {
        return this.dDg;
    }

    public void z(SFColorRGBA sFColorRGBA) {
        this.dDg = sFColorRGBA;
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f2) {
        this.LerpFrequency = f2;
    }

    public SFColorRGBA adD() {
        return this.dDh;
    }

    public void A(SFColorRGBA sFColorRGBA) {
        this.dDh = sFColorRGBA;
    }

    public SFColorRGBA adE() {
        return this.dDi;
    }

    public void B(SFColorRGBA sFColorRGBA) {
        this.dDi = sFColorRGBA;
    }

    public SFColorRGBA adF() {
        return this.dDj;
    }

    public void C(SFColorRGBA sFColorRGBA) {
        this.dDj = sFColorRGBA;
    }

    public SFColorRGBA adG() {
        return this.dDk;
    }

    public void D(SFColorRGBA sFColorRGBA) {
        this.dDk = sFColorRGBA;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }
}

