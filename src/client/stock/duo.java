// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class duo {
    public static final int zio = 0;
    public static final int zip = 1;
    public static final int ziq = 2;
    public static final int zir = 3;
    public static final int zis = 4;
    public static final int zit = 5;
    public static final int ziu = 6;
    private int ziv;
    private int ziw;
    private dup zix;
    private duu ziy;
    private int State = 0;
    private int ziz;
    private double zja;
    private double zjb;
    private double zjc;
    private double gfe;
    private SFVector3 aak;
    private String zjd;
    private int zje;
    private SFGUID zjf;
    private int vly = -1;
    private SFGUID pjv;
    private String zjg;
    private long zjh;
    private long zji;
    private long zjj;
    private long zjk;
    private String zjl;

    public duo(int n, int n2, dup dup2) {
        this.ziv = n;
        this.ziw = n2;
        this.zix = dup2;
    }

    public void afx(double d) {
        this.State = 0;
        double d2 = this.zix.jqg();
        this.zja = d + d2;
        this.aak = null;
        this.zjd = null;
        this.zjf = null;
        this.pjv = null;
        this.ziy = null;
        this.ziz = 0;
        this.zje = 0;
    }

    public void afy(double d) {
        this.State = 0;
        double d2 = this.zix.jqg();
        this.zja = d + Math.random() * d2;
        this.aak = null;
        this.zjd = null;
        this.zjf = null;
        this.pjv = null;
        this.ziy = null;
    }

    public int jow() {
        return this.ziv;
    }

    public int jox() {
        return this.ziw;
    }

    public dup joy() {
        return this.zix;
    }

    public int hcv() {
        return this.State;
    }

    public void cef(int n) {
        this.State = n;
    }

    public double joz() {
        return this.zja;
    }

    public void afz(double d) {
        this.zja = d;
    }

    public duu jpa() {
        return this.ziy;
    }

    public void aaa(duu duu2) {
        this.ziy = duu2;
    }

    public int jpb() {
        return this.ziz;
    }

    public void ceg(int n) {
        this.ziz = n;
    }

    public double jpc() {
        return this.zjb;
    }

    public void aga(double d) {
        this.zjb = d;
    }

    public double jpd() {
        return this.zjc;
    }

    public void agb(double d) {
        this.zjc = d;
    }

    public double jpe() {
        return this.gfe;
    }

    public void agc(double d) {
        this.gfe = d;
    }

    public SFVector3 cvt() {
        return this.aak;
    }

    public void aea(SFVector3 sFVector3) {
        this.aak = sFVector3;
    }

    public String jpf() {
        return this.zjd;
    }

    public void arx(String string) {
        this.zjd = string;
    }

    public int jpg() {
        return this.zje;
    }

    public void ceh(int n) {
        this.zje = n;
    }

    public SFGUID jph() {
        return this.zjf;
    }

    public void bdf(SFGUID sFGUID) {
        this.zjf = sFGUID;
    }

    public int jpi() {
        return this.vly;
    }

    public void cei(int n) {
        this.vly = n;
    }

    public SFGUID fzv() {
        return this.pjv;
    }

    public void bdg(SFGUID sFGUID) {
        this.pjv = sFGUID;
    }

    public String jpj() {
        return this.zjg;
    }

    public void ary(String string) {
        this.zjg = string;
    }

    public long jpk() {
        return this.zjh;
    }

    public void abe(long l) {
        this.zjh = l;
    }

    public long jpl() {
        return this.zji;
    }

    public void abf(long l) {
        this.zji = l;
    }

    public long jpm() {
        return this.zjj;
    }

    public void abg(long l) {
        this.zjj = l;
    }

    public long jpn() {
        return this.zjk;
    }

    public void abh(long l) {
        this.zjk = l;
    }

    public String jpo() {
        return this.zjl;
    }

    public void arz(String string) {
        this.zjl = string;
    }
}

