// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmb
extends mnf {
    public static final int bmgf = 1;
    public static final int bmgg = 2;
    public static final int bmgh = 4;
    public static final int bmgi = 8;
    public static final int bmgj = 16;
    private int bmgk = 0;
    private int xvz;
    private SFGUID nkl = null;
    private float bmgl;
    private float bmgm;

    mmb() {
        this.clt(525);
    }

    public int rjf() {
        return this.bmgk;
    }

    public void dss(int n) {
        this.bmgk = n;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void cby(int n) {
        this.xvz = n;
    }

    public int jcp() {
        return this.xvz;
    }

    public void axc(float f) {
        this.bmgl = f;
    }

    public float rjh() {
        return this.bmgl;
    }

    public void axd(float f) {
        this.bmgm = f;
    }

    public float rji() {
        return this.bmgm;
    }
}

