// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class faa
extends fbh
implements ekp {
    public static int agnn = 1;
    public static int agno = 2;
    public static int agnp = 3;
    public static int agnq = 4;
    private int lge;
    private SFGUID agnr = SFGUID.DUMMY_GUID;
    private int agns = -1;
    private SFGUID lzt = SFGUID.DUMMY_GUID;
    private SFGUID hnr = SFGUID.DUMMY_GUID;
    private int xjr = 0;
    private boolean lzw;

    faa() {
        super(13954);
    }

    public SFGUID kul() {
        return this.agnr;
    }

    public void bgs(SFGUID sFGUID) {
        this.agnr = sFGUID;
    }

    @Override
    public int hqo() {
        return this.lge;
    }

    @Override
    public void blt(int n) {
        this.lge = n;
    }

    public int kum() {
        return this.agns;
    }

    public void cku(int n) {
        this.agns = n;
    }

    public SFGUID era() {
        return this.lzt;
    }

    public void ant(SFGUID sFGUID) {
        this.lzt = sFGUID;
    }

    public SFGUID auz() {
        return this.hnr;
    }

    public void ahp(SFGUID sFGUID) {
        this.hnr = sFGUID;
    }

    public int kun() {
        return this.xjr;
    }

    public void ckv(int n) {
        this.xjr = n;
    }

    public boolean erd() {
        return this.lzw;
    }

    public void aix(boolean bl) {
        this.lzw = bl;
    }
}

