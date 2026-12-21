// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcm
extends dca {
    public int tmj;
    public int tmk;
    public int tml;
    public int tmm;
    public int tmn;
    public int tmo;
    public dcn tmp = new dcn();

    @Override
    public Object clone() {
        dcm dcm2 = (dcm)super.clone();
        dcm2.tmp = (dcn)this.tmp.clone();
        return dcm2;
    }

    public void aab(mfo mfo2) {
        this.boj(mfo2.tmj);
        this.bok(mfo2.tmk);
        this.bol(mfo2.tml);
        this.bom(mfo2.tmm);
        this.bon(mfo2.tmn);
        this.boo(mfo2.tmo);
    }

    public void boj(int n) {
        this.tmj = n;
        this.tmp.bop(n);
    }

    public void bok(int n) {
        this.tmk = n;
        this.tmp.boq(n);
    }

    public void bol(int n) {
        this.tml = n;
        this.tmp.bor(n);
    }

    public void bom(int n) {
        this.tmm = n;
        this.tmp.bos(n);
    }

    public void bon(int n) {
        this.tmn = n;
        this.tmp.bot(n);
    }

    public void boo(int n) {
        this.tmo = n;
        this.tmp.bou(n);
    }
}

