// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mkh
extends mkn {
    public static final int blos = 1;
    public static final int blot = 2;
    public static final int blou = 4;
    public static final int blov = 8;
    public static final int blow = 16;
    public static final int blox = 32;
    public static final int bloy = 64;
    public static final int bloz = 128;
    public static final int blpa = 256;
    public static final int blpb = 512;
    public static final int blpc = 1024;
    public static final int blpd = 2048;
    public static final int blpe = 4096;
    public static final int blpf = 8192;
    public static final int blpg = 16384;
    private int blph;
    private boolean njs;
    private boolean Active;
    private SFVector3 Orientation = null;
    private boolean blpi;
    private boolean blpj;
    private boolean blpk;
    private boolean blpl;
    private boolean blpm;
    private boolean blpn;
    private boolean blpo;
    private boolean blpp;
    private float hyw;
    private float blpq;
    private float blpr;
    private boolean blps;
    private SFVector3 blih = null;

    mkh() {
        this.clt(3336);
    }

    void aii(SFVector3 sFVector3) {
        this.blih = sFVector3;
    }

    SFVector3 rgs() {
        return this.blih;
    }

    void dre(int n) {
        this.blph = n;
    }

    int rgt() {
        return this.blph;
    }

    void ayg(boolean bl) {
        this.njs = bl;
    }

    boolean reg() {
        return this.njs;
    }

    void setActive(boolean bl) {
        this.Active = bl;
    }

    boolean qzv() {
        return this.Active;
    }

    void setOrientation(SFVector3 sFVector3) {
        this.Orientation = sFVector3;
    }

    SFVector3 getOrientation() {
        return this.Orientation;
    }

    void bms(boolean bl) {
        this.blpi = bl;
    }

    boolean rgu() {
        return this.blpi;
    }

    void bmt(boolean bl) {
        this.blpj = bl;
    }

    boolean rgv() {
        return this.blpj;
    }

    void bmu(boolean bl) {
        this.blpk = bl;
    }

    boolean rgw() {
        return this.blpk;
    }

    void bmv(boolean bl) {
        this.blpl = bl;
    }

    boolean rgx() {
        return this.blpl;
    }

    void bmw(boolean bl) {
        this.blpm = bl;
    }

    boolean rgy() {
        return this.blpm;
    }

    void bmx(boolean bl) {
        this.blpn = bl;
    }

    boolean rgz() {
        return this.blpn;
    }

    void bmy(boolean bl) {
        this.blpp = bl;
    }

    boolean rha() {
        return this.blpp;
    }

    void adr(float f) {
        this.hyw = f;
    }

    float cph() {
        return this.hyw;
    }

    void aww(float f) {
        this.blpq = f;
    }

    float rhb() {
        return this.blpq;
    }

    void awx(float f) {
        this.blpr = f;
    }

    float rhc() {
        return this.blpr;
    }

    void bmz(boolean bl) {
        this.blps = bl;
    }

    boolean rhd() {
        return this.blps;
    }
}

