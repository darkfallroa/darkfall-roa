// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class hab
extends haf {
    protected SFVector3 Position = null;
    protected SFVector3 zxu = null;
    protected SFVector3 zxv = null;
    protected SFColorRGBA zxw = null;
    protected SFColorRGBA zxx = null;
    protected float zxy = -1.0f;
    protected float zxz = -1.0f;
    protected float zya = -1.0f;
    protected float zyb = -1.0f;
    protected float zyc = -1.0f;
    protected float zyd = -1.0f;
    protected float zpm = -1.0f;
    protected boolean ConstantSize = false;
    protected int zye = -1;
    protected int zyf = -1;
    protected String TextureName = null;
    protected boolean zyg = false;
    protected float zyh = -1.0f;
    protected float zyi = -1.0f;

    hab() {
        super(8964);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 jwt() {
        return this.zxu;
    }

    public void agn(SFVector3 sFVector3) {
        this.zxu = sFVector3;
    }

    public SFVector3 jwu() {
        return this.zxv;
    }

    public void ago(SFVector3 sFVector3) {
        this.zxv = sFVector3;
    }

    public SFColorRGBA jwv() {
        return this.zxw;
    }

    public void aay(SFColorRGBA sFColorRGBA) {
        this.zxw = sFColorRGBA;
    }

    public SFColorRGBA jww() {
        return this.zxx;
    }

    public void aaz(SFColorRGBA sFColorRGBA) {
        this.zxx = sFColorRGBA;
    }

    public float jwx() {
        return this.zxy;
    }

    public void aqa(float f) {
        this.zxy = f;
    }

    public float jwy() {
        return this.zxz;
    }

    public void aqb(float f) {
        this.zxz = f;
    }

    public float jwz() {
        return this.zya;
    }

    public void aqc(float f) {
        this.zya = f;
    }

    public float jxa() {
        return this.zyb;
    }

    public void aqd(float f) {
        this.zyb = f;
    }

    public float jxb() {
        return this.zyc;
    }

    public void aqe(float f) {
        this.zyc = f;
    }

    public float jxc() {
        return this.zyd;
    }

    public void aqf(float f) {
        this.zyd = f;
    }

    public float jxd() {
        return this.zpm;
    }

    public void apn(float f) {
        this.zpm = f;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl) {
        this.ConstantSize = bl;
    }

    public int jxe() {
        return this.zye;
    }

    public void cfi(int n) {
        this.zye = n;
    }

    public int jxf() {
        return this.zyf;
    }

    public void cfj(int n) {
        this.zyf = n;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean jxg() {
        return this.zyg;
    }

    public void auc(boolean bl) {
        this.zyg = bl;
    }

    public float jxh() {
        return this.zyh;
    }

    public void aqg(float f) {
        this.zyh = f;
    }

    public float jxi() {
        return this.zyi;
    }

    public void aqh(float f) {
        this.zyi = f;
    }
}

