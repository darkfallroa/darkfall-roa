// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class xv
extends jnc
implements hbm {
    private int bu = -1;
    public static final int Xq = 0;
    public static final int Xr = 1;
    public static final int Xs = 2;
    public static final int Xt = 3;
    public static final int Xu = 4;
    public static final int bxL = 5;
    private int Xv = -1;
    private int[] ad = null;
    private SFGUID L = null;

    xv() {
        super(13832);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    public int qb() {
        return this.Xv;
    }

    public void cy(int n2) {
        this.Xv = n2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public int[] qc() {
        return this.ad;
    }

    public void d(int[] nArray) {
        this.ad = nArray;
    }
}

