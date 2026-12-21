// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mnb
extends mnf {
    public static final int bmkd = 1;
    public static final int bmke = 2;
    public static final int bmkf = 1;
    protected int bmkg = 0;
    protected int bmkh = 0;
    protected SFGUID nkl = null;

    mnb() {
        this.clt(519);
    }

    public int rkg() {
        return this.bmkg;
    }

    public void dtf(int n) {
        this.bmkg = n;
    }

    public int rkh() {
        return this.bmkh;
    }

    public void dtg(int n) {
        this.bmkh = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }
}

