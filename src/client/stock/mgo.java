// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mgo
extends mgr {
    public static final int bkjj = 1;
    public static final int bkjk = 2;
    public static final int bkjl = 4;
    public static final int bkjm = 8;
    public static final int bkjn = 16;
    public static final int bkjo = 32;
    private int bkjp;
    private nne[] bkjq;
    private SFGUID bkjr;
    private int bkjs;
    private boolean Active;

    public mgo() {
        this.clt(1288);
    }

    public final boolean rbe() {
        return this.Active;
    }

    public final void bly(boolean bl) {
        this.Active = bl;
    }

    public final SFGUID rbf() {
        return this.bkjr;
    }

    public final void bmd(SFGUID sFGUID) {
        this.bkjr = sFGUID;
    }

    public final int rbg() {
        return this.bkjp;
    }

    public final void dot(int n) {
        this.bkjp = n;
    }

    public final int rbh() {
        return this.bkjs;
    }

    public final void dou(int n) {
        this.bkjs = n;
    }

    public final void aaa(nne[] nneArray) {
        this.bkjq = nneArray;
    }

    public final nne[] rbi() {
        return this.bkjq;
    }
}

