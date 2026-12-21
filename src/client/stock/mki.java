// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mki
extends mkn {
    public static final int blpt = 1;
    public static final int blpu = 2;
    public static final int blpv = 4;
    public static final int blpw = 8;
    public static final int blpx = 16;
    protected int blpy = 0;
    protected SFVector3 ajfk = new SFVector3();
    protected SFVector3 ajfx = null;
    protected nir ajfy = null;
    protected boolean xam = true;
    protected boolean xan = false;
    protected boolean ajfm = true;
    protected boolean ajfz = false;

    mki() {
        this.clt(3330);
    }

    public int rhe() {
        return this.blpy;
    }

    public void drf(int n) {
        this.blpy = n;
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

