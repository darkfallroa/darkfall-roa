// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class iuq
extends dzi {
    protected SFVector3 aQr;
    protected float aQv;
    protected SFVector3 aQs;
    protected SFVector3 aQt;
    protected SFColorRGBA aQw;
    protected float aQx;
    protected boolean Visible;
    protected boolean hcA;
    protected SFVector3 aQu;
    protected String aQy;

    iuq() {
        super(1797);
    }

    public SFVector3 BV() {
        return this.aQr;
    }

    public void F(SFVector3 sFVector3) {
        this.aQr = sFVector3;
    }

    public float BZ() {
        return this.aQv;
    }

    public void bz(float f2) {
        this.aQv = f2;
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

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public boolean baq() {
        return this.hcA;
    }

    public void jY(boolean bl2) {
        this.hcA = bl2;
    }

    public SFVector3 BY() {
        return this.aQu;
    }

    public void I(SFVector3 sFVector3) {
        this.aQu = sFVector3;
    }

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
    }
}

