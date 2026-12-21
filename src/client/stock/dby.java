// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dby
extends dca {
    public int tkg;
    public int tkh;
    public int tki;
    public int tkj;
    public int tkk;
    public int tkl;
    public dbz tkm = new dbz();

    @Override
    public Object clone() {
        dby dby2 = (dby)super.clone();
        dby2.tkm = (dbz)this.tkm.clone();
        return dby2;
    }

    public void aab(mfn mfn2) {
        this.bnt(mfn2.tkg);
        this.bnu(mfn2.tkh);
        this.bnv(mfn2.tki);
        this.bnw(mfn2.tkj);
        this.bnx(mfn2.tkk);
        this.bny(mfn2.tkl);
    }

    public void bnt(int n) {
        this.tkg = n;
        if (this.tkg > this.tkm.tkn) {
            this.tkm.tkn = this.tkg;
        }
    }

    public void bnu(int n) {
        this.tkh = n;
        if (this.tkh > this.tkm.tko) {
            this.tkm.tko = this.tkh;
        }
    }

    public void bnv(int n) {
        this.tki = n;
        if (this.tki > this.tkm.tkp) {
            this.tkm.tkp = this.tki;
        }
    }

    public void bnw(int n) {
        this.tkj = n;
        if (this.tkj > this.tkm.tkq) {
            this.tkm.tkq = this.tkj;
        }
    }

    public void bnx(int n) {
        this.tkk = n;
        if (this.tkk > this.tkm.tkr) {
            this.tkm.tkr = this.tkk;
        }
    }

    public void bny(int n) {
        this.tkl = n;
        if (this.tkl > this.tkm.tks) {
            this.tkm.tks = this.tkl;
        }
    }
}

