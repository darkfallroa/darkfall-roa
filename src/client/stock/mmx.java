// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmx
extends mnf {
    public static final int bmjd = 1;
    public static final int bmje = 2;
    public static final int bmjf = 4;
    public static final int bmjg = 8;
    public static final int bmjh = 16;
    private int bmji = 0;
    private SFGUID nkl = null;
    private int xvz;

    mmx() {
        this.clt(526);
    }

    public int rka() {
        return this.bmji;
    }

    public void dta(int n) {
        this.bmji = n;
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

