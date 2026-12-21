// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class aij {
    private boolean doe = false;
    private float dof = 20.0f;
    private float dog = 2.0f;
    private float doh = 40.0f;
    private float doi = 150.0f;
    private float doj = 750.0f;
    private float dok = 125.0f;
    private float dol = 1.0f;
    private float dom = 100.0f;
    private boolean don = true;
    private float doo = 25.0f;
    private float dop = 300.0f;
    private float doq = 560.0f;
    private float dor = 140.0f;
    private float dos = 5.0f;
    private float dot = 1.0f;
    private float dou = 140.0f;
    private double dfr = Double.MAX_VALUE;
    private double dfs = Double.MAX_VALUE;
    private boolean dov = true;
    private float dow = this.doi;

    public float aty() {
        return this.dow;
    }

    public void aaa(SFGameTime sFGameTime, int n) {
        if (!this.doe) {
            this.dow = this.doi;
            return;
        }
        double d = sFGameTime.TotalTime;
        if (this.dfr == Double.MAX_VALUE) {
            this.dfr = d;
            this.dfs = d;
            return;
        }
        if (this.dow > this.doi || this.dow > this.doh && (float)n < this.dof - this.dog) {
            float f;
            if (this.dov) {
                this.dfs = d;
                f = (float)(d - this.dfr);
            } else {
                f = (float)(d - this.dfs);
            }
            this.dov = false;
            this.dfr = d;
            assert (f > 0.0f);
            float f2 = Math.min(this.dom, f * this.doj / 60.0f);
            if (f2 < this.dol) {
                return;
            }
            this.dow -= f2;
            if (this.dow < this.doh) {
                this.dow = this.doh;
            }
            this.dfs = d;
        } else if (this.dow < this.doh || this.dow < this.doi && (float)n > this.dof + this.dog) {
            float f;
            if (this.dov) {
                f = (float)(d - this.dfs);
            } else {
                this.dfs = d;
                f = (float)(d - this.dfr);
            }
            this.dov = true;
            this.dfr = d;
            assert (f >= 0.0f);
            float f3 = Math.min(this.dom, f * this.dok / 60.0f);
            if (f3 < this.dol) {
                return;
            }
            this.dow += f3;
            if (this.dow > this.doi) {
                this.dow = this.doi;
            }
            this.dfs = d;
        } else {
            this.dfs = d;
            this.dfr = d;
            return;
        }
    }

    public boolean atz() {
        return this.doe;
    }

    public void acv(boolean bl) {
        this.doe = bl;
    }

    public float aua() {
        return this.dof;
    }

    public void aap(float f) {
        this.dof = f;
    }

    public float aub() {
        return this.dog;
    }

    public void aaq(float f) {
        this.dog = f;
    }

    public float auc() {
        return this.doh;
    }

    public void aar(float f) {
        this.doh = f;
    }

    public float aud() {
        return this.doi;
    }

    public void aas(float f) {
        this.doi = f;
    }

    public float aue() {
        return this.doj;
    }

    public void aat(float f) {
        this.doj = f;
    }

    public float auf() {
        return this.dok;
    }

    public void aau(float f) {
        this.dok = f;
    }

    public float aug() {
        return this.dol;
    }

    public void aav(float f) {
        this.dol = f;
    }

    public float auh() {
        return this.dom;
    }

    public void aaw(float f) {
        this.dom = f;
    }

    public boolean aui() {
        return this.don;
    }

    public void acw(boolean bl) {
        this.don = bl;
    }

    public float auj() {
        return this.doo;
    }

    public void aax(float f) {
        this.doo = f;
    }

    public float auk() {
        return this.dop;
    }

    public void aay(float f) {
        this.dop = f;
    }

    public float aul() {
        return this.doq;
    }

    public void aaz(float f) {
        this.doq = f;
    }

    public float aum() {
        return this.dor;
    }

    public void aba(float f) {
        this.dor = f;
    }

    public float aun() {
        return this.dos;
    }

    public void abb(float f) {
        this.dos = f;
    }

    public float auo() {
        return this.dot;
    }

    public void abc(float f) {
        this.dot = f;
    }

    public float aup() {
        return this.dou;
    }

    public void abd(float f) {
        this.dou = f;
    }
}

