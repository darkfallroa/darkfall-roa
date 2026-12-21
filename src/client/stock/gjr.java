// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gjr
extends gjp {
    public static final int ajfe = 1;
    public static final int ajff = 2;
    public static final int ajfg = 4;
    public static final int ajfh = 8;
    public static final int ajfi = 16;
    private int ajfj = 0;
    private SFVector3 ajfk = null;
    private boolean gsw = false;
    private boolean qkk = false;
    private float qft = 0.0f;
    private float ajfl = 0.0f;
    private boolean xam = true;
    private boolean xan = true;
    private boolean CapForceToXZPlane = false;
    private boolean ajfm = false;
    private boolean ajfn = false;
    private SFVector3 ajfo = null;
    private float ajfp = 0.0f;
    private float ajfq = 0.0f;

    gjr() {
        super(6401);
    }

    public int lix() {
        return this.ajfj;
    }

    public void crk(int n) {
        this.ajfj = n;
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

    public boolean liz() {
        return this.qkk;
    }

    public void axw(boolean bl) {
        this.qkk = bl;
    }

    public float dmi() {
        return this.qft;
    }

    public void asa(float f) {
        this.qft = f;
    }

    public float lja() {
        return this.ajfl;
    }

    public void asb(float f) {
        this.ajfl = f;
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
}

