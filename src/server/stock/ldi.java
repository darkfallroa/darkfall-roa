// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class ldi
extends dzi {
    protected SFVector3 Position = null;
    protected SFVector3 cww = null;
    protected SFVector3 cwx = null;
    protected SFColorRGBA cwy = null;
    protected SFColorRGBA cwz = null;
    protected float cwA = -1.0f;
    protected float cwB = -1.0f;
    protected float cwC = -1.0f;
    protected float cwD = -1.0f;
    protected float cwE = -1.0f;
    protected float cwF = -1.0f;
    protected float aAE = -1.0f;
    protected boolean ConstantSize = false;
    protected int cwG = -1;
    protected int cwH = -1;
    protected String TextureName = null;
    protected boolean cwI = false;
    protected float cwJ = -1.0f;
    protected float cwK = -1.0f;

    ldi() {
        super(8964);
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
    }

    public SFColorRGBA OC() {
        return this.cwz;
    }

    public void r(SFColorRGBA sFColorRGBA) {
        this.cwz = sFColorRGBA;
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

