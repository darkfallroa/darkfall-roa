// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mkj
extends mkn {
    public static final int blpz = 1;
    public static final int blqa = 2;
    public static final int blqb = 4;
    public static final int blqc = 8;
    public static final int blqd = 16;
    public static final int blqe = 32;
    public static final int blqf = 64;
    public static final int blqg = 128;
    public static final int blqh = 256;
    public static final int blqi = 512;
    public static final int blqj = 1024;
    public static final int cicx = 8192;
    public static final int cloj = 16384;
    public int blqk = 0;
    public SFVector3 ajfk = new SFVector3();
    private boolean gsw = false;
    public float blql = 0.0f;
    public int lgd = 0;
    public int dak = 0;
    public boolean blqm;
    public int afol = 0;
    public int qtn = SFRaceAlliance.UNKNOWN.ordinal();
    public SFGUID blni = SFGUID.RESERVED_GUID;
    public boolean xam = true;
    public boolean xan = true;
    public boolean CapForceToXZPlane = false;
    public boolean ajfm = false;
    public boolean ajfn = false;
    public SFVector3 ajfo = new SFVector3();
    public float ajfp = 0.0f;
    public float ajfq = 0.0f;
    public int qkl;
    private SFGUID blqn;
    private boolean blqo = true;

    mkj() {
        this.clt(3329);
    }

    public void bmh(SFGUID sFGUID) {
        this.blqn = sFGUID;
    }

    public int rhf() {
        return this.blqk;
    }

    public void drg(int n) {
        this.blqk = n;
    }

    public SFVector3 liy() {
        return this.ajfk;
    }

    public void ahh(SFVector3 sFVector3) {
        this.ajfk = sFVector3;
    }

    public boolean isCollider() {
        return this.gsw;
    }

    public void afd(boolean bl) {
        this.gsw = bl;
    }

    public float rhg() {
        return this.blql;
    }

    public void awy(float f) {
        this.blql = f;
    }

    public int ayu() {
        return this.lgd;
    }

    public void ave(int n) {
        this.lgd = n;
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

    public boolean isCapForceToXZPlane() {
        return this.CapForceToXZPlane;
    }

    public void setCapForceToXZPlane(boolean bl) {
        this.CapForceToXZPlane = bl;
    }

    public boolean ljb() {
        return this.ajfm;
    }

    public void axx(boolean bl) {
        this.ajfm = bl;
    }

    public boolean ljc() {
        return this.ajfn;
    }

    public void axy(boolean bl) {
        this.ajfn = bl;
    }

    public SFVector3 ljd() {
        return this.ajfo;
    }

    public void ahi(SFVector3 sFVector3) {
        this.ajfo = sFVector3;
    }

    public float lje() {
        return this.ajfp;
    }

    public void asc(float f) {
        this.ajfp = f;
    }

    public float ljf() {
        return this.ajfq;
    }

    public void asd(float f) {
        this.ajfq = f;
    }

    public boolean rhh() {
        return this.blqo;
    }

    public void bna(boolean bl) {
        this.blqo = bl;
    }
}

