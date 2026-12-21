// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fab
extends fbh
implements ekp {
    public static int agnt = 1;
    public static int agnu = 2;
    private int lge = -1;
    private bpi[] agnv = new bpi[0];
    private int maa = 0;
    private boolean hnx = false;
    private SFGUID lzt = SFGUID.DUMMY_GUID;
    private int agnw = -1;

    public boolean bsg() {
        return this.hnx;
    }

    public void avg(boolean bl) {
        this.hnx = bl;
    }

    public int kuo() {
        return this.agnw;
    }

    public void ckw(int n) {
        this.agnw = n;
    }

    public SFGUID era() {
        return this.lzt;
    }

    public void ant(SFGUID sFGUID) {
        this.lzt = sFGUID;
    }

    fab() {
        super(13955);
    }

    public bpi[] kup() {
        return this.agnv;
    }

    public void aaa(bpi[] bpiArray) {
        this.agnv = bpiArray;
    }

    public int erf() {
        return this.maa;
    }

    public void awy(int n) {
        this.maa = n;
    }

    @Override
    public int hqo() {
        return this.lge;
    }

    @Override
    public void blt(int n) {
        this.lge = n;
    }
}

