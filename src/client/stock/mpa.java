// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mpa
extends mpb {
    public static final int bmqs = 1;
    public static final int bmqt = 2;
    public static final int bmqu = 4;
    public static final int bmqv = 8;
    public static final int bmqw = 16;
    public static final int bmqx = 1024;
    public static final int bmqy = 2048;
    public static final int bmqz = 4096;
    public static final int bmra = 8192;
    public static final int bmrb = 16384;
    public static final int bmrc = 32768;
    protected int bmrd = -1;
    protected boolean bmre = false;
    protected float bmrf = -1.0f;
    protected float bmrg = -1.0f;
    protected SFGUID eer = null;
    protected SFVector3 bmrh = null;
    protected SFVector3 bmri = null;
    protected SFVector3 bmrj = null;
    protected SFVector3 bmrk = null;

    mpa() {
        this.clt(2307);
    }

    public int rmb() {
        return this.bmrd;
    }

    public void dtx(int n) {
        this.bmrd = n;
    }

    public boolean rmc() {
        return this.bmre;
    }

    public void bnp(boolean bl) {
        this.bmre = bl;
    }

    public float rmd() {
        return this.bmrf;
    }

    public void axm(float f) {
        this.bmrf = f;
    }

    public float rme() {
        return this.bmrg;
    }

    public void axn(float f) {
        this.bmrg = f;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFVector3 rmf() {
        return this.bmrh;
    }

    public void aip(SFVector3 sFVector3) {
        this.bmrh = sFVector3;
    }

    public SFVector3 rmg() {
        return this.bmri;
    }

    public void aiq(SFVector3 sFVector3) {
        this.bmri = sFVector3;
    }

    public SFVector3 rmh() {
        return this.bmrj;
    }

    public void air(SFVector3 sFVector3) {
        this.bmrj = sFVector3;
    }

    public SFVector3 rmi() {
        return this.bmrk;
    }

    public void ais(SFVector3 sFVector3) {
        this.bmrk = sFVector3;
    }
}

