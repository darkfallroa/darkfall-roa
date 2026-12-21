// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gjs
extends gjp {
    public static final int ajfr = 1;
    public static final int ajfs = 2;
    public static final int ajft = 4;
    public static final int ajfu = 8;
    public static final int ajfv = 16;
    protected int ajfw = 0;
    protected SFVector3 ajfk = null;
    protected SFVector3 ajfx = null;
    protected nir ajfy = null;
    protected boolean xam = true;
    protected boolean xan = false;
    protected boolean ajfm = true;
    protected boolean ajfz = false;

    gjs() {
        super(6402);
    }

    public int ljg() {
        return this.ajfw;
    }

    public void crl(int n) {
        this.ajfw = n;
    }

    public SFVector3 liy() {
        return this.ajfk;
    }

    public void ahh(SFVector3 sFVector3) {
        this.ajfk = sFVector3;
    }

    public SFVector3 cob() {
        return this.ajfx;
    }

    public void aab(SFVector3 sFVector3) {
        this.ajfx = sFVector3;
    }

    public nir ljh() {
        return this.ajfy;
    }

    public void aca(nir nir2) {
        this.ajfy = nir2;
    }

    public boolean isi() {
        return this.xam;
    }

    public void arc(boolean bl) {
        this.xam = bl;
    }

    public boolean isj() {
        return this.xan;
    }

    public void ard(boolean bl) {
        this.xan = bl;
    }

    public boolean ljb() {
        return this.ajfm;
    }

    public void axx(boolean bl) {
        this.ajfm = bl;
    }

    public boolean lji() {
        return this.ajfz;
    }

    public void axz(boolean bl) {
        this.ajfz = bl;
    }
}

