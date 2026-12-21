// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class ces
extends lfg {
    public static final int FR = 1;
    public static final int FS = 2;
    public static final int ModifyPosition = 4;
    public static final int oT = 8;
    public static final int dBe = 16;
    public static final int dBf = 32;
    public static final int dBg = 128;
    public static final int dBh = 256;
    public static final int dBi = 512;
    public static final int dBj = 1024;
    public static final int dBk = 2048;
    public static final int dBl = 4096;
    public static final int dBm = 8192;
    public static final int dBn = 16384;
    public static final int dBo = 32768;
    public static final int dBp = 65536;
    public static final int dBq = 131072;
    public static final int dBr = 262144;
    public static final int dBs = 524288;
    public static final int dBt = 0x100000;
    public static final int dBu = 0x200000;
    protected int dBv = 0;
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 cww = new SFVector3();
    protected SFVector3 cwx = new SFVector3();
    protected SFColorRGBA cwy = SFColorRGBA.BRIGHT_WHITE;
    protected SFColorRGBA cwz = SFColorRGBA.BRIGHT_WHITE;
    protected float cwA = 0.0f;
    protected float cwB = 0.0f;
    protected float cwC = 0.0f;
    protected float cwD = 0.0f;
    protected float cwE = 0.0f;
    protected float cwF = 0.0f;
    protected float aAE = 0.0f;
    protected boolean ConstantSize = true;
    protected int cwG = 0;
    protected int dBw = 0;
    protected int cwH = 0;
    protected String TextureName = "n/a";
    protected boolean cwI = false;
    protected float cwJ = 0.0f;
    protected float cwK = 0.0f;

    ces() {
        this.cd(2561);
    }

    public int acR() {
        return this.dBv;
    }

    public void lf(int n2) {
        this.dBv = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 Oz() {
        return this.cww;
    }

    public void U(SFVector3 sFVector3) {
        this.cww = sFVector3;
    }

    public SFVector3 OA() {
        return this.cwx;
    }

    public void V(SFVector3 sFVector3) {
        this.cwx = sFVector3;
    }

    public SFColorRGBA OB() {
        return this.cwy;
    }

    public void q(SFColorRGBA sFColorRGBA) {
        this.cwy = sFColorRGBA;
        dkh.c(0, this.getClass().getName(), "EmitColor is:" + this.cwy);
    }

    public SFColorRGBA OC() {
        return this.cwz;
    }

    public void r(SFColorRGBA sFColorRGBA) {
        this.cwz = sFColorRGBA;
        dkh.c(0, this.getClass().getName(), "FadeColor is:" + this.cwz);
    }

    public float OD() {
        return this.cwA;
    }

    public void cB(float f2) {
        this.cwA = f2;
    }

    public float OE() {
        return this.cwB;
    }

    public void cC(float f2) {
        this.cwB = f2;
    }

    public float OF() {
        return this.cwC;
    }

    public void cD(float f2) {
        this.cwC = f2;
    }

    public float OG() {
        return this.cwD;
    }

    public void cE(float f2) {
        this.cwD = f2;
    }

    public float OH() {
        return this.cwE;
    }

    public void cF(float f2) {
        this.cwE = f2;
    }

    public float OI() {
        return this.cwF;
    }

    public void cG(float f2) {
        this.cwF = f2;
    }

    public float OJ() {
        return this.aAE;
    }

    public void aS(float f2) {
        this.aAE = f2;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl2) {
        this.ConstantSize = bl2;
    }

    public int OK() {
        return this.cwG;
    }

    public void ib(int n2) {
        this.cwG = n2;
    }

    public int acS() {
        return this.dBw;
    }

    public void lg(int n2) {
        this.dBw = n2;
    }

    public int OL() {
        return this.cwH;
    }

    public void ic(int n2) {
        this.cwH = n2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean OM() {
        return this.cwI;
    }

    public void cS(boolean bl2) {
        this.cwI = bl2;
        dkh.c(0, this.getClass().getName(), "AlphaOnlyBlend is:" + this.cwI);
    }

    public float ON() {
        return this.cwJ;
    }

    public void cH(float f2) {
        this.cwJ = f2;
    }

    public float OO() {
        return this.cwK;
    }

    public void cI(float f2) {
        this.cwK = f2;
    }
}

