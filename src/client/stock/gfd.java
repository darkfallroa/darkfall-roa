// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gfd
extends gfb {
    public static final int aixv = 1;
    public static final int aixw = 2;
    public static final int aixx = 4;
    public static final int aixy = 8;
    public static final int aixz = 16;
    public static final int aiya = 32;
    public static final int aiyb = 128;
    public static final int aiyc = 256;
    public static final int aiyd = 512;
    public static final int aiye = 1024;
    public static final int aiyf = 2048;
    public static final int aiyg = 4096;
    public static final int aiyh = 8192;
    public static final int aiyi = 16384;
    public static final int aiyj = 32768;
    public static final int aiyk = 65536;
    public static final int aiyl = 131072;
    public static final int aiym = 262144;
    public static final int aiyn = 524288;
    public static final int aiyo = 0x100000;
    public static final int aiyp = 0x200000;
    protected int aiyq = -1;
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 zxu = new SFVector3();
    protected SFVector3 zxv = new SFVector3();
    protected SFColorRGBA zxw = SFColorRGBA.BRIGHT_WHITE;
    protected SFColorRGBA zxx = SFColorRGBA.BRIGHT_WHITE;
    protected float zxy = 0.0f;
    protected float zxz = 0.0f;
    protected float zya = 0.0f;
    protected float zyb = 0.0f;
    protected float zyc = 0.0f;
    protected float zyd = 0.0f;
    protected float zpm = 0.0f;
    protected boolean ConstantSize = true;
    protected int zye = 0;
    protected int aiyr = 0;
    protected int zyf = 0;
    protected String TextureName = "n/a";
    protected SFGUID eer = null;
    protected boolean zyg = false;
    protected float zyh = 0.0f;
    protected float zyi = 0.0f;

    gfd() {
        super(6657);
    }

    public int lid() {
        return this.aiyq;
    }

    public void cqx(int n) {
        this.aiyq = n;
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

    public int lie() {
        return this.aiyr;
    }

    public void cqy(int n) {
        this.aiyr = n;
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

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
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

