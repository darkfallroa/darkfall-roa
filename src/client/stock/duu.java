// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class duu {
    private int zli;
    private int zlj;
    private String DisplayName;
    private int zlk = 1;
    private String qaf = "NONE";
    private boolean zll = false;
    private float zjx;
    private float zjy;
    private float zjz;
    private float zka;
    private int zkb = 50;
    private float zkc = 0.0f;
    private float zkd = 800.0f;
    private float zkk = 0.0f;
    private int zlm = 0;
    private int zln = 0;
    private int zlo = 0;

    public int jqo() {
        return this.zli;
    }

    public void ceq(int n) {
        this.zli = n;
    }

    public int jqp() {
        return this.zlj;
    }

    public void cer(int n) {
        this.zlj = n;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public int jqq() {
        return this.zlk;
    }

    public void ces(int n) {
        this.zlk = Math.max(1, n);
    }

    public String erb() {
        return this.qaf;
    }

    public void akb(String string) {
        this.qaf = string == null || string.trim().isEmpty() ? "NONE" : string;
    }

    public boolean jqr() {
        return this.zll;
    }

    public void aaa(float f, float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.zll = true;
        this.zjx = f;
        this.zjy = f2;
        this.zjz = f3;
        this.zka = f4;
        this.zkb = n;
        this.zkc = f5;
        this.zkd = f6;
        this.zkk = f7;
    }

    public float jpy() {
        return this.zjx;
    }

    public float jpz() {
        return this.zjy;
    }

    public float jqa() {
        return this.zjz;
    }

    public float jqb() {
        return this.zka;
    }

    public int jqc() {
        return this.zkb;
    }

    public float jqd() {
        return this.zkc;
    }

    public float jqe() {
        return this.zkd;
    }

    public float jqs() {
        return this.zkk;
    }

    public void ape(float f) {
        this.zkk = f;
    }

    public int jqt() {
        return this.zlm;
    }

    public void cet(int n) {
        this.zlm = n;
    }

    public int jqu() {
        return this.zln;
    }

    public void ceu(int n) {
        this.zln = n;
    }

    public int jqv() {
        return this.zlo;
    }

    public void cev(int n) {
        this.zlo = n;
    }

    public boolean jqw() {
        return this.zlm > 0 && this.zlo > 0;
    }

    public int jqx() {
        return this.zln + (int)(Math.random() * (double)(this.zlo - this.zln + 1));
    }
}

