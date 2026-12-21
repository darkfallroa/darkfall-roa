// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mnc
extends mnf {
    public static final int bmki = 1;
    public static final int bmkj = 2;
    public static final int bmkk = 4;
    public static final int bmkl = 8;
    public static final int bmkm = 16;
    public static final int bmkn = 32;
    public static final int bmko = 64;
    public static final int bmkp = 128;
    public static final int bmkq = 256;
    public static final int bmkr = 1;
    public static final int bmks = 2;
    public static final int bmkt = 1;
    public static final int bmku = 2;
    public static final int bmkv = 4;
    public static final int bmkw = 1;
    public static final int bmkx = 2;
    public static final int bmky = 4;
    protected int bmkz = 0;
    protected int bmla = 0;
    protected int bmlb = 0;
    protected int bmlc = 0;
    protected SFGUID nkl = null;
    protected float ypw = 0.0f;
    protected float ypx = 0.0f;
    protected float bmld = 0.0f;
    protected int xvz = -1;

    mnc() {
        this.clt(517);
    }

    public int rki() {
        return this.bmkz;
    }

    public void dth(int n) {
        this.bmkz = n;
    }

    public int rkj() {
        return this.bmla;
    }

    public void dti(int n) {
        this.bmla = n;
    }

    public int rkk() {
        return this.bmlb;
    }

    public void dtj(int n) {
        this.bmlb = n;
    }

    public int rkl() {
        return this.bmlc;
    }

    public void dtk(int n) {
        this.bmlc = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public float rkm() {
        return this.ypw;
    }

    public void apf(float f) {
        this.ypw = f;
    }

    public float rkn() {
        return this.ypx;
    }

    public void apg(float f) {
        this.ypx = f;
    }

    public float rko() {
        return this.bmld;
    }

    public void axj(float f) {
        this.bmld = f;
    }

    public int jcp() {
        return this.xvz;
    }

    public void cby(int n) {
        this.xvz = n;
    }
}

