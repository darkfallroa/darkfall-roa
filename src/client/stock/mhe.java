// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mhe
extends mhc {
    public static final int bkmp = 1;
    public static final int bkmq = 4;
    public static final int bkmr = 8;
    public static final int bkms = 16;
    public static final int bkmt = 32;
    public static final int bkmu = 64;
    public static final int bkmv = 128;
    public static final int bkmw = 256;
    public static final int bkmx = 512;
    public static final int bkmy = 1024;
    public static final int bkmz = 2048;
    public static final int bkna = 4096;
    public static final int bknb = 8192;
    public static final int bknc = 16384;
    public static final int bknd = 32768;
    public static final int bkne = 65536;
    public static final int bknf = 131072;
    public static final int bkng = 262144;
    public static final int bknh = 524288;
    public static final int bkni = 0x100000;
    public static final int bknj = 0x200000;
    public static final int bknk = 0x400000;
    private int bknl = 0;
    private boolean Active = false;
    private SFGUID aob = null;
    private SFGUID eer = null;
    private boolean bknm;
    private boolean bknn;
    private boolean bkno;
    private SFVector3 aicu = null;
    private SFVector3 bknp = null;
    private float bknq;
    private float bknr;
    private float bkns;
    private float bknt;
    private float bknu;
    private float bknv;
    private float bknw;
    private float bknx;
    private float bkny;
    private float bknz;
    private float bkoa;
    private float bkob;
    private String bkoc = null;
    private float bkod;
    private boolean bkoe;
    private boolean bkof;

    mhe() {
        this.clt(2056);
    }

    public int rcj() {
        return this.bknl;
    }

    public void dpk(int n) {
        this.bknl = n;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public boolean qzv() {
        return this.Active;
    }

    public SFGUID rbt() {
        return this.aob;
    }

    public void aak(SFGUID sFGUID) {
        this.aob = sFGUID;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public void blz(boolean bl) {
        this.bknm = bl;
    }

    public boolean rck() {
        return this.bknm;
    }

    public void bma(boolean bl) {
        this.bknn = bl;
    }

    public boolean rcl() {
        return this.bknn;
    }

    public void bmb(boolean bl) {
        this.bkno = bl;
    }

    public boolean rcm() {
        return this.bkno;
    }

    public void ahc(SFVector3 sFVector3) {
        this.aicu = sFVector3;
    }

    public SFVector3 lds() {
        return this.aicu;
    }

    public void aic(SFVector3 sFVector3) {
        this.bknp = sFVector3;
    }

    public SFVector3 rcn() {
        return this.bknp;
    }

    public void awd(float f) {
        this.bknq = f;
    }

    public float rco() {
        return this.bknq;
    }

    public void awe(float f) {
        this.bknr = f;
    }

    public float rcp() {
        return this.bknr;
    }

    public void awf(float f) {
        this.bkns = f;
    }

    public float rcq() {
        return this.bkns;
    }

    public void awg(float f) {
        this.bknt = f;
    }

    public float rcr() {
        return this.bknt;
    }

    public void awh(float f) {
        this.bknu = f;
    }

    public float rcs() {
        return this.bknu;
    }

    public void awi(float f) {
        this.bknv = f;
    }

    public float rct() {
        return this.bknv;
    }

    public void awj(float f) {
        this.bknw = f;
    }

    public float rcu() {
        return this.bknw;
    }

    public void awk(float f) {
        this.bknx = f;
    }

    public float rcv() {
        return this.bknx;
    }

    public void awl(float f) {
        this.bkny = f;
    }

    public float rcw() {
        return this.bkny;
    }

    public void awm(float f) {
        this.bknz = f;
    }

    public float rcx() {
        return this.bknz;
    }

    public void awn(float f) {
        this.bkoa = f;
    }

    public float rcy() {
        return this.bkoa;
    }

    public void awo(float f) {
        this.bkob = f;
    }

    public float rcz() {
        return this.bkob;
    }

    public void blu(String string) {
        this.bkoc = string;
    }

    public String rda() {
        return this.bkoc;
    }

    public void awp(float f) {
        this.bkod = f;
    }

    public float rdb() {
        return this.bkod;
    }

    public void bmc(boolean bl) {
        this.bkoe = bl;
    }

    public boolean rdc() {
        return this.bkoe;
    }

    public void bmd(boolean bl) {
        this.bkof = bl;
    }

    public boolean rdd() {
        return this.bkof;
    }
}

