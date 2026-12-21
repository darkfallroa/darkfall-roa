// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mju
extends mjq {
    public static final int blgg = 1;
    public static final int blgh = 2;
    public static final int blgi = 4;
    public static final int blgj = 8;
    public static final int blgk = 16;
    public static final int blgl = 32;
    public static final int blgm = 64;
    public static final int blgn = 128;
    public static final int blgo = 256;
    public static final int blgp = 512;
    public static final int blgq = 1024;
    public static final int blgr = 2048;
    public static final int blgs = 4096;
    public static final int blgt = 8192;
    public static final int blgu = 16384;
    public static final int blgv = 32768;
    public static final int blgw = 65536;
    public static final int blgx = 131072;
    public static final int blgy = 262144;
    public static final int blgz = 524288;
    public static final int blha = 0x100000;
    public static final int blhb = 0x200000;
    public static final int blhc = 0x400000;
    public static final int blhd = 0x800000;
    public static final int blhe = 0x1000000;
    public static final int blhf = 0x2000000;
    public static final int blhg = 0x4000000;
    public static final int blhh = 0x8000000;
    public static final int blhi = 0x10000000;
    private int aizv;
    private String TextureName = "";
    private SFVector3 Position = new SFVector3();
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
    private nmh aaai;
    private nmh aaaj;
    private int NumParticles;
    private SFVector3 avv;

    mju() {
        this.clt(2562);
        this.zzm = 6.0f;
        this.zzn = 2.0f;
        this.zzo = 0.95f;
        this.zzp = 4.0f;
        this.zzq = 8.0f;
        this.zzr = 0.0f;
        this.zzs = 200.0f;
        this.zzt = 2.0f;
        this.zzu = 1.0f;
        this.zzv = 1.67f;
        this.zzw = 0.4f;
        this.zzx = 1.33f;
        this.zzy = 0.0f;
        this.zzz = 6.0f;
        this.aaaa = 0.6f;
        this.aaab = 20.21f;
        this.aaac = 0.0f;
        this.aaad = 1.93f;
        this.aaae = 10.0f;
        this.aaaf = 0.73f;
        this.aaag = 0.1f;
        this.aaah = 0.2f;
        this.NumParticles = 200;
        this.aaai = new nmh(1.0f, 1.0f, 1.0f, 1.0f);
        this.aaaj = new nmh(0.2f, 0.2f, 0.1f, 0.0f);
        this.avv = new SFVector3(0.0f, 0.0f, 1.0f);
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

    public nmh rgc() {
        return this.aaai;
    }

    public void aad(nmh nmh2) {
        this.aaai = nmh2;
    }

    public nmh rgd() {
        return this.aaaj;
    }

    public void aae(nmh nmh2) {
        this.aaaj = nmh2;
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
}

