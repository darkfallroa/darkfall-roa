// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class ara
extends asq {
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
    public static final int aQo = 2048;
    public static final int aQp = 4096;
    private int aQq;
    private SFVector3 aQr;
    private SFVector3 aQs;
    private SFVector3 aQt;
    private SFVector3 aQu;
    private float aQv;
    private SFColorRGBA aQw;
    private float aQx;
    private String aQy;
    private boolean Visible;
    private boolean Active;
    private SFVector3 aQz = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 aQA = new SFVector3(0.0f, 0.0f, 0.0f);

    public ara() {
        super(1797);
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

    public SFVector3 BW() {
        return this.aQs;
    }

    public void G(SFVector3 sFVector3) {
        this.aQs = sFVector3;
    }

    public SFVector3 BX() {
        return this.aQt;
    }

    public void H(SFVector3 sFVector3) {
        this.aQt = sFVector3;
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

    public SFVector3 Cc() {
        return this.aQz;
    }

    public void J(SFVector3 sFVector3) {
        this.aQz = sFVector3;
    }

    public SFVector3 Cd() {
        return this.aQA;
    }

    public void K(SFVector3 sFVector3) {
        this.aQA = sFVector3;
    }
}

