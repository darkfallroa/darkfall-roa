// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mgb
extends mge {
    public static final int bkfs = 1;
    public static final int bkft = 2;
    public static final int bkfu = 4;
    public static final int bkfv = 8;
    public static final int bkfw = 16;
    public static final int bkfx = 32;
    public static final int bkfy = 64;
    public static final int bkfz = 128;
    public static final int bkga = 256;
    public static final int bkgb = 512;
    public static final int bkgc = 1024;
    private int bkgd;
    private SFGUID qmw;
    private SFGUID qmz;
    private boolean bkge;
    private SFGUID qmx;
    private SFGUID qna;
    private int bkgf;

    mgb() {
        this.clt(3083);
    }

    public int qzy() {
        return this.bkgd;
    }

    public void dof(int n) {
        this.bkgd = n;
    }

    public boolean qzz() {
        return this.bkge;
    }

    public void blv(boolean bl) {
        this.bkge = bl;
    }

    public SFGUID raa() {
        return this.qmw;
    }

    public void bly(SFGUID sFGUID) {
        this.qmw = sFGUID;
    }

    public SFGUID rab() {
        return this.qmx;
    }

    public void blz(SFGUID sFGUID) {
        this.qmx = sFGUID;
    }

    public SFGUID rac() {
        return this.qmz;
    }

    public void bma(SFGUID sFGUID) {
        this.qmz = sFGUID;
    }

    public SFGUID rad() {
        return this.qna;
    }

    public void bmb(SFGUID sFGUID) {
        this.qna = sFGUID;
    }

    public int rae() {
        return this.bkgf;
    }

    public void dog(int n) {
        this.bkgf = n;
    }
}

