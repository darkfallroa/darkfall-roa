// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eoj
extends epb
implements ekp {
    public SFGUID afry = null;
    public SFGUID abny = null;
    public int afrz = 0;
    public int nhn = -1;
    public int aauz = -1;
    public boolean afsa = false;
    public boolean afsb = false;

    eoj() {
        super(17409);
    }

    public SFGUID kpx() {
        return this.afry;
    }

    public void bgd(SFGUID sFGUID) {
        this.afry = sFGUID;
    }

    public SFGUID kpy() {
        return this.abny;
    }

    public void bge(SFGUID sFGUID) {
        this.abny = sFGUID;
    }

    public int kpz() {
        return this.afrz;
    }

    public void ciq(int n) {
        this.afrz = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int getRaceType() {
        return this.aauz;
    }

    public void cir(int n) {
        this.aauz = n;
    }

    public boolean kqa() {
        return this.afsa;
    }

    public void avk(boolean bl) {
        this.afsa = bl;
    }

    public boolean ayv() {
        return this.afsb;
    }

    public void avl(boolean bl) {
        this.afsb = bl;
    }
}

