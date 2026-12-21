// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gfe
extends gfb {
    public static final int aiys = 1;
    public static final int aiyt = 2;
    public static final int aiyu = 4;
    public static final int aiyv = 8;
    public static final int aiyw = 16;
    public static final int aiyx = 32;
    public static final int aiyy = 64;
    public static final int aiyz = 128;
    public static final int aiza = 256;
    public static final int aizb = 512;
    public static final int aizc = 1024;
    public static final int aizd = 2048;
    public static final int aize = 4096;
    public static final int aizf = 8192;
    public static final int aizg = 16384;
    public static final int aizh = 32768;
    public static final int aizi = 65536;
    public static final int aizj = 131072;
    public static final int aizk = 262144;
    public static final int aizl = 524288;
    public static final int aizm = 0x100000;
    public static final int aizn = 0x200000;
    public static final int aizo = 0x400000;
    public static final int aizp = 0x800000;
    public static final int aizq = 0x1000000;
    public static final int aizr = 0x2000000;
    public static final int aizs = 0x4000000;
    public static final int aizt = 0x8000000;
    public static final int aizu = 0x10000000;
    private int aizv;
    private String TextureName;
    private SFVector3 Position;
    private float zzm;
    private float zzn;
    private float zzo;
    private float zzp;
    private float zzq;
    private float zzr;
    private float zzs;
    private float zzt;
    private float zzu;
    private float zzv;
    private float zzw;
    private float zzx;
    private float zzy;
    private float zzz;
    private float aaaa;
    private float aaab;
    private float aaac;
    private float aaad;
    private float aaae;
    private float aaaf;
    private float aaag;
    private float aaah;
    private SFColorRGBA StartColor;
    private SFColorRGBA EndColor;
    private int NumParticles;
    private SFVector3 avv;
    private SFGUID aaak = null;

    gfe() {
        super(6658);
    }

    public int lif() {
        return this.aizv;
    }

    public void cqz(int n) {
        this.aizv = n;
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

    public float jxj() {
        return this.zzm;
    }

    public void aqi(float f) {
        this.zzm = f;
    }

    public float jxk() {
        return this.zzn;
    }

    public void aqj(float f) {
        this.zzn = f;
    }

    public float jxl() {
        return this.zzo;
    }

    public void aqk(float f) {
        this.zzo = f;
        nhv.aav(0, this.getClass().getName(), "LaunchAccel is: " + this.zzo);
    }

    public float jxm() {
        return this.zzp;
    }

    public void aql(float f) {
        this.zzp = f;
    }

    public float jxn() {
        return this.zzq;
    }

    public void aqm(float f) {
        this.zzq = f;
    }

    public float jxo() {
        return this.zzr;
    }

    public void aqn(float f) {
        this.zzr = f;
    }

    public float jxp() {
        return this.zzs;
    }

    public void aqo(float f) {
        this.zzs = f;
    }

    public float jxq() {
        return this.zzt;
    }

    public void aqp(float f) {
        this.zzt = f;
    }

    public float jxr() {
        return this.zzu;
    }

    public void aqq(float f) {
        this.zzu = f;
    }

    public float jxs() {
        return this.zzv;
    }

    public void aqr(float f) {
        this.zzv = f;
    }

    public float jxt() {
        return this.zzw;
    }

    public void aqs(float f) {
        this.zzw = f;
    }

    public float jxu() {
        return this.zzx;
    }

    public void aqt(float f) {
        this.zzx = f;
    }

    public float jxv() {
        return this.zzy;
    }

    public void aqu(float f) {
        this.zzy = f;
    }

    public float jxw() {
        return this.zzz;
    }

    public void aqv(float f) {
        this.zzz = f;
    }

    public float jxx() {
        return this.aaaa;
    }

    public void aqw(float f) {
        this.aaaa = f;
    }

    public float jxy() {
        return this.aaab;
    }

    public void aqx(float f) {
        this.aaab = f;
    }

    public float jxz() {
        return this.aaac;
    }

    public void aqy(float f) {
        this.aaac = f;
    }

    public float jya() {
        return this.aaad;
    }

    public void aqz(float f) {
        this.aaad = f;
    }

    public float jyb() {
        return this.aaae;
    }

    public void ara(float f) {
        this.aaae = f;
    }

    public float jyc() {
        return this.aaaf;
    }

    public void arb(float f) {
        this.aaaf = f;
    }

    public float jyd() {
        return this.aaag;
    }

    public void arc(float f) {
        this.aaag = f;
    }

    public float jye() {
        return this.aaah;
    }

    public void ard(float f) {
        this.aaah = f;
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

    public void setNumParticles(int n) {
        this.NumParticles = n;
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
    }

    public SFGUID lig() {
        return this.aaak;
    }

    public void bic(SFGUID sFGUID) {
        this.aaak = sFGUID;
    }
}

