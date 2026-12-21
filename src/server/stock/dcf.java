// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dcf
extends aeq {
    public static final int we = 1;
    public static final int pF = 4;
    public static final int enj = 8;
    public static final int enk = 16;
    public static final int enl = 32;
    public static final int enm = 64;
    public static final int wf = 128;
    public static final int enn = 256;
    public static final int eno = 512;
    public static final int enp = 1024;
    public static final int enq = 2048;
    public static final int enr = 4096;
    public static final int ens = 8192;
    public static final int ent = 16384;
    public static final int enu = 32768;
    public static final int env = 65536;
    public static final int enw = 131072;
    public static final int enx = 262144;
    public static final int eny = 524288;
    public static final int enz = 0x100000;
    public static final int enA = 0x200000;
    public static final int enB = 0x400000;
    private int enC = 0;
    private boolean Active = false;
    private SFGUID wp = null;
    private SFGUID bT = null;
    private boolean enD;
    private boolean enE;
    private boolean enF;
    private SFVector3 wq = null;
    private SFVector3 enG = null;
    private float enH;
    private float enI;
    private float enJ;
    private float enK;
    private float enL;
    private float enM;
    private float enN;
    private float enO;
    private float enP;
    private float enQ;
    private float enR;
    private float enS;
    private String enT = null;
    private float enU;
    private boolean enV;
    private boolean enW;

    dcf() {
        this.cd(2056);
    }

    public int anT() {
        return this.enC;
    }

    public void nr(int n2) {
        this.enC = n2;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public boolean qz() {
        return this.Active;
    }

    public SFGUID Tg() {
        return this.wp;
    }

    public void fg(SFGUID sFGUID) {
        this.wp = sFGUID;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public void fe(boolean bl2) {
        this.enD = bl2;
    }

    public boolean anU() {
        return this.enD;
    }

    public void ff(boolean bl2) {
        this.enE = bl2;
    }

    public boolean anV() {
        return this.enE;
    }

    public void fg(boolean bl2) {
        this.enF = bl2;
    }

    public boolean anW() {
        return this.enF;
    }

    public void au(SFVector3 sFVector3) {
        this.wq = sFVector3;
    }

    public SFVector3 anX() {
        return this.wq;
    }

    public void av(SFVector3 sFVector3) {
        this.enG = sFVector3;
    }

    public SFVector3 anY() {
        return this.enG;
    }

    public void ev(float f2) {
        this.enH = f2;
    }

    public float anZ() {
        return this.enH;
    }

    public void ew(float f2) {
        this.enI = f2;
    }

    public float aoa() {
        return this.enI;
    }

    public void ex(float f2) {
        this.enJ = f2;
    }

    public float aob() {
        return this.enJ;
    }

    public void ey(float f2) {
        this.enK = f2;
    }

    public float aoc() {
        return this.enK;
    }

    public void ez(float f2) {
        this.enL = f2;
    }

    public float aod() {
        return this.enL;
    }

    public void eA(float f2) {
        this.enM = f2;
    }

    public float aoe() {
        return this.enM;
    }

    public void eB(float f2) {
        this.enN = f2;
    }

    public float aof() {
        return this.enN;
    }

    public void eC(float f2) {
        this.enO = f2;
    }

    public float aog() {
        return this.enO;
    }

    public void eD(float f2) {
        this.enP = f2;
    }

    public float aoh() {
        return this.enP;
    }

    public void eE(float f2) {
        this.enQ = f2;
    }

    public float aoi() {
        return this.enQ;
    }

    public void eF(float f2) {
        this.enR = f2;
    }

    public float aoj() {
        return this.enR;
    }

    public void eG(float f2) {
        this.enS = f2;
    }

    public float aok() {
        return this.enS;
    }

    public void gq(String string) {
        this.enT = string;
    }

    public String aol() {
        return this.enT;
    }

    public void eH(float f2) {
        this.enU = f2;
    }

    public float aom() {
        return this.enU;
    }

    public void fh(boolean bl2) {
        this.enV = bl2;
    }

    public boolean aon() {
        return this.enV;
    }

    public void fi(boolean bl2) {
        this.enW = bl2;
    }

    public boolean aoo() {
        return this.enW;
    }
}

