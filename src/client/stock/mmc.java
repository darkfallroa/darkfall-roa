// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmc
extends mnf {
    public static final int bmgn = 1;
    public static final int bmgo = 2;
    private int Type;
    private SFGUID nkl;
    private float bmgp;
    private float bmgq;

    mmc() {
        this.clt(529);
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void axe(float f) {
        this.bmgp = f;
    }

    public float rjj() {
        return this.bmgp;
    }

    public void axf(float f) {
        this.bmgq = f;
    }

    public float rjk() {
        return this.bmgq;
    }
}

