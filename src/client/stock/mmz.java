// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmz
extends mnf {
    public static final int bmjp = 1;
    public static final int bmjq = 2;
    public static final int bmjr = 4;
    public static final int bmjs = 8;
    public static final int bmjt = 16;
    public static final int bmju = 1;
    private int bmjv = 0;
    private int bmjw = 0;
    private SFGUID nkl = null;
    private float bdlm = 0.0f;
    private int xvz = 0;

    mmz() {
        this.clt(520);
    }

    public int rkc() {
        return this.bmjv;
    }

    public void dtc(int n) {
        this.bmjv = n;
    }

    public int rkd() {
        return this.bmjw;
    }

    public void dtd(int n) {
        this.bmjw = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public float rke() {
        return this.bdlm;
    }

    public void axi(float f) {
        this.bdlm = f;
    }

    public int jcp() {
        return this.xvz;
    }

    public void cby(int n) {
        this.xvz = n;
    }
}

