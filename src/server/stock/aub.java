// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class aub
extends lyx {
    public static final int aQd = 1;
    public static final int aQe = 2;
    public static final int aQf = 4;
    public static final int aQg = 8;
    public static final int aQh = 16;
    public static final int aQi = 32;
    public static final int aQj = 64;
    public static final int aQk = 128;
    public static final int aQl = 256;
    public static final int aQm = 512;
    public static final int aQn = 1024;
    public static final int bhz = 2048;
    public static final int bhA = 4096;
    public static final int bhB = 8192;
    public static final int He = 16384;
    private int aQq;
    private String aQy;
    private SFVector3 aQr;
    private float aQv;
    private jei bhC;
    private jei bhD;
    private SFColorRGBA aQw;
    private float aQx;
    private boolean Visible;
    private boolean Active;
    private SFVector3 aQu;
    private SFColorRGBA bhE;
    private float bhF;
    private jei bhG;
    private SFVector3 bhH;

    aub() {
        this.cd(1800);
    }

    public int BU() {
        return this.aQq;
    }

    public void eW(int n2) {
        this.aQq = n2;
    }

    public SFVector3 BV() {
        return this.aQr;
    }

    public void F(SFVector3 sFVector3) {
        this.aQr = sFVector3;
    }

    public jei Em() {
        return this.bhC;
    }

    public void i(jei jei2) {
        this.bhC = jei2;
    }

    public jei En() {
        return this.bhD;
    }

    public void j(jei jei2) {
        this.bhD = jei2;
    }

    public SFVector3 BY() {
        return this.aQu;
    }

    public void I(SFVector3 sFVector3) {
        this.aQu = sFVector3;
    }

    public float BZ() {
        return this.aQv;
    }

    public void bz(float f2) {
        this.aQv = f2;
    }

    public SFColorRGBA Ca() {
        return this.aQw;
    }

    public void g(SFColorRGBA sFColorRGBA) {
        this.aQw = sFColorRGBA;
    }

    public float Cb() {
        return this.aQx;
    }

    public void bA(float f2) {
        this.aQx = f2;
    }

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public SFColorRGBA Eo() {
        return this.bhE;
    }

    public void i(SFColorRGBA sFColorRGBA) {
        this.bhE = sFColorRGBA;
    }

    public float Ep() {
        return this.bhF;
    }

    public void bD(float f2) {
        this.bhF = f2;
    }

    public jei Eq() {
        return this.bhG;
    }

    public void k(jei jei2) {
        this.bhG = jei2;
    }

    public SFVector3 getScale() {
        return this.bhH;
    }

    public void setScale(SFVector3 sFVector3) {
        this.bhH = sFVector3;
    }

    @Override
    public String toString() {
        return kax.au(this);
    }

    public String cJ(String string) {
        return null;
    }
}

