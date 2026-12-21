// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mhs
extends mhj {
    public static final int bkso = 1;
    public static final int bksp = 2;
    public static final int bksq = 4;
    public static final int bksr = 8;
    public static final int bkss = 16;
    public static final int bkst = 32;
    public static final int bksu = 1;
    public static final int bksv = 2;
    public static final int bksw = 4;
    protected int bksx = -1;
    protected int bksy = -1;
    protected int ahkz = 0;
    protected int ahla = 0;
    protected SFVector3 avv = null;
    protected SFVector3 Direction = null;
    protected SFGUID eer = null;

    mhs() {
        this.clt(2817);
    }

    public int rdm() {
        return this.bksx;
    }

    public void dpq(int n) {
        this.bksx = n;
    }

    public int rdn() {
        return this.bksy;
    }

    public void dpr(int n) {
        this.bksy = n;
    }

    public int lac() {
        return this.ahkz;
    }

    public void cnd(int n) {
        this.ahkz = n;
    }

    public int lad() {
        return this.ahla;
    }

    public void cne(int n) {
        this.ahla = n;
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }
}

