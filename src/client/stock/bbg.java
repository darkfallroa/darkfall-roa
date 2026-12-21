// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bbg {
    private int hrb;
    private List hrc = ner.rzj();
    private float hrd;
    private float hre;
    private float hrf;
    private float hrg;
    private List hrh = ner.rzj();
    private List hri;
    private List hrj;
    private float hrk = 1.0f;
    private boolean hrl = false;
    private int hrm;
    private float hrn;
    private float hro;
    private float hrp;

    public int cnl() {
        if (this.hrc.isEmpty()) {
            return 0;
        }
        int n = nhd.ajw(0, this.hrc.size());
        assert (n < this.hrc.size());
        if (n >= this.hrc.size()) {
            n = this.hrc.size() - 1;
        }
        return (Integer)this.hrc.get(n);
    }

    public float cnm() {
        return this.hrk;
    }

    public void adi(float f) {
        this.hrk = f;
    }

    public float cnn() {
        return this.hrg;
    }

    public void adj(float f) {
        this.hrg = f;
    }

    public float cno() {
        return this.hrf;
    }

    public void adk(float f) {
        this.hrf = f;
    }

    public float cnp() {
        return this.hrd;
    }

    public void adl(float f) {
        this.hrd = f;
    }

    public List cnq() {
        return this.hrj;
    }

    public void abb(List list) {
        this.hrj = list;
    }

    public List cnr() {
        return this.hrh;
    }

    public void abc(List list) {
        this.hrh = list;
    }

    public Float aqm(int n) {
        return (Float)this.hri.get(n);
    }

    public void abd(List list) {
        this.hri = list;
    }

    public float cns() {
        return this.hre;
    }

    public void adm(float f) {
        this.hre = f;
    }

    public int cnt() {
        return this.hrb;
    }

    public void aqn(int n) {
        this.hrb = n;
    }

    public List cnu() {
        return this.hrc;
    }

    public void abe(List list) {
        this.hrc = list;
    }

    public boolean cnv() {
        return this.hrl;
    }

    public void afq(boolean bl) {
        this.hrl = bl;
    }

    public int cnw() {
        return this.hrm;
    }

    public void aqo(int n) {
        this.hrm = n;
    }

    public float cnx() {
        return this.hro;
    }

    public void adn(float f) {
        this.hro = f;
    }

    public float cny() {
        return this.hrn;
    }

    public void ado(float f) {
        this.hrn = f;
    }

    public float cnz() {
        return this.hrp;
    }

    public void adp(float f) {
        this.hrp = f;
    }
}

