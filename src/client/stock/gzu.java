// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class gzu
extends haf {
    protected SFVector3 zrj;
    protected float zrs;
    protected SFVector3 ahqg;
    protected SFVector3 ahqh;
    protected SFColorRGBA zrp;
    protected float zrr;
    protected boolean Visible;
    protected boolean zru;
    protected SFVector3 zrm;
    protected String zri;

    gzu() {
        super(1797);
    }

    public SFVector3 jub() {
        return this.zrj;
    }

    public void agh(SFVector3 sFVector3) {
        this.zrj = sFVector3;
    }

    public float juk() {
        return this.zrs;
    }

    public void app(float f) {
        this.zrs = f;
    }

    public SFVector3 juh() {
        return this.ahqg;
    }

    public void agi(SFVector3 sFVector3) {
        this.ahqg = sFVector3;
    }

    public SFVector3 jui() {
        return this.ahqh;
    }

    public void agj(SFVector3 sFVector3) {
        this.ahqh = sFVector3;
    }

    public SFColorRGBA jul() {
        return this.zrp;
    }

    public void aao(SFColorRGBA sFColorRGBA) {
        this.zrp = sFColorRGBA;
    }

    public float jum() {
        return this.zrr;
    }

    public void apq(float f) {
        this.zrr = f;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public boolean jun() {
        return this.zru;
    }

    public void atq(boolean bl) {
        this.zru = bl;
    }

    public SFVector3 juj() {
        return this.zrm;
    }

    public void agk(SFVector3 sFVector3) {
        this.zrm = sFVector3;
    }

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
    }
}

