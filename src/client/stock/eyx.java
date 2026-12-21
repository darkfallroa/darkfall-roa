// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eyx
extends fbh
implements ekp {
    public SFGUID afry = null;
    public SFGUID abny = null;
    public int afrz = 0;
    public int nhn = -1;

    eyx() {
        super(13859);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kpz() {
        return this.afrz;
    }

    public void ciq(int n) {
        this.afrz = n;
    }

    public SFGUID kpy() {
        return this.abny;
    }

    public void bge(SFGUID sFGUID) {
        this.abny = sFGUID;
    }

    public SFGUID kpx() {
        return this.afry;
    }

    public void bgd(SFGUID sFGUID) {
        this.afry = sFGUID;
    }
}

