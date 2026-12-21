// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmd
extends mnf {
    public static final int bmgr = 1;
    public static final int bmgs = 2;
    public static final int bmgt = 1;
    public static final int bmgu = 2;
    public static final int bmgv = 4;
    private int bmgw = -1;
    private int bmgx = -1;
    private SFGUID[] bmgy = null;
    private SFGUID nkl = null;

    mmd() {
        this.clt(515);
    }

    public int rjl() {
        return this.bmgw;
    }

    public void dst(int n) {
        this.bmgw = n;
    }

    public int rjm() {
        return this.bmgx;
    }

    public void dsu(int n) {
        this.bmgx = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public SFGUID[] rjn() {
        return this.bmgy;
    }

    public void aba(SFGUID[] sFGUIDArray) {
        this.bmgy = sFGUIDArray;
    }
}

