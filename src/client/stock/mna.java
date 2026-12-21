// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mna
extends mnf {
    public static final int bmjx = 1;
    public static final int bmjy = 2;
    public static final int bmjz = 4;
    public static final int bmka = 8;
    public static final int bmkb = 16;
    public static final int cicy = 32;
    private int bmkc = 0;
    private SFGUID nkl = null;
    private int xvz = 0;

    mna() {
        this.clt(527);
    }

    public int rkf() {
        return this.bmkc;
    }

    public void dte(int n) {
        this.bmkc = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public int jcp() {
        return this.xvz;
    }

    public void cby(int n) {
        this.xvz = n;
    }
}

