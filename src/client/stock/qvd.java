// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qvd {
    private String qaf;
    private float zkg;
    private float zkh;
    private float zki;
    private float zkj;
    private int qan = 50;
    private float qao = 0.0f;
    private float qap = 800.0f;
    private float zkk = 0.0f;

    public String erb() {
        return this.qaf;
    }

    public void akb(String string) {
        this.qaf = string;
    }

    public float vrb() {
        return this.zkg;
    }

    public void bdr(float f) {
        this.zkg = f;
    }

    public float vrc() {
        return this.zkh;
    }

    public void bds(float f) {
        this.zkh = f;
    }

    public float vrd() {
        return this.zki;
    }

    public void bdt(float f) {
        this.zki = f;
    }

    public float vre() {
        return this.zkj;
    }

    public void bdu(float f) {
        this.zkj = f;
    }

    public int vrf() {
        return this.qan;
    }

    public void eoj(int n) {
        this.qan = n;
    }

    public float vrg() {
        return this.qao;
    }

    public void bdv(float f) {
        this.qao = f;
    }

    public float vrh() {
        return this.qap;
    }

    public void bdw(float f) {
        this.qap = f;
    }

    public float jqs() {
        return this.zkk;
    }

    public void ape(float f) {
        this.zkk = f;
    }

    public float vri() {
        float f = Math.min(this.zkg, this.zkh);
        float f2 = Math.max(this.zkg, this.zkh);
        return f + (float)(Math.random() * (double)(f2 - f));
    }

    public float vrj() {
        float f = Math.min(this.zki, this.zkj);
        float f2 = Math.max(this.zki, this.zkj);
        return f + (float)(Math.random() * (double)(f2 - f));
    }
}

