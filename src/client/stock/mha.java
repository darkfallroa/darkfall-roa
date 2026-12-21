// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mha
extends mhc {
    public static final int bklt = 1;
    public static final int bklu = 2;
    public static final int bklv = 4;
    public static final int bklw = 8;
    public static final int bklx = 16;
    public static final int bkly = 32;
    public static final int bklz = 64;
    public static final int bkma = 128;
    public static final int bkmb = 256;
    public static final int bkmc = 512;
    public static final int bkmd = 1024;
    public static final int bkme = 2048;
    private int bkmf = 0;
    private float ypo = 0.0f;
    private float ypp = 0.0f;
    private int ypq = 0;
    private int ypr = 0;
    private float yps = 0.0f;
    private float ypt = 0.0f;
    private float ypu = 0.0f;
    private float ypv = 0.0f;
    private boolean Active = false;
    private SFGUID bkmg = SFGUID.DUMMY_GUID;
    private int bkmh = 1024;
    private int bkmi = 768;

    mha() {
        this.clt(2054);
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public int rcf() {
        return this.bkmf;
    }

    public void dpg(int n) {
        this.bkmf = n;
    }

    public float jhg() {
        return this.ypp;
    }

    public void aoe(float f) {
        this.ypp = f;
    }

    public float jhj() {
        return this.yps;
    }

    public void aof(float f) {
        this.yps = f;
    }

    public float jhk() {
        return this.ypt;
    }

    public void aog(float f) {
        this.ypt = f;
    }

    public float jhl() {
        return this.ypu;
    }

    public void aoh(float f) {
        this.ypu = f;
    }

    public float jhf() {
        return this.ypo;
    }

    public void aod(float f) {
        this.ypo = f;
    }

    public float jhm() {
        return this.ypv;
    }

    public void aoi(float f) {
        this.ypv = f;
    }

    public int jhi() {
        return this.ypr;
    }

    public void ccs(int n) {
        this.ypr = n;
    }

    public int jhh() {
        return this.ypq;
    }

    public void ccr(int n) {
        this.ypq = n;
    }

    public SFGUID rcg() {
        return this.bkmg;
    }

    public void bmf(SFGUID sFGUID) {
        this.bkmg = sFGUID;
    }

    public int rch() {
        return this.bkmh;
    }

    public void dph(int n) {
        this.bkmh = n;
    }

    public int rci() {
        return this.bkmi;
    }

    public void dpi(int n) {
        this.bkmi = n;
    }
}

