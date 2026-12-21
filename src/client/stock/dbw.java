// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbw
extends dca {
    public int tjz;
    public int tka;
    public int tkb;
    public dbx tkc = new dbx();

    @Override
    public Object clone() {
        dbw dbw2 = (dbw)super.clone();
        dbw2.tkc = (dbx)this.tkc.clone();
        return dbw2;
    }

    public void aab(mfn mfn2) {
        this.bnn(mfn2.tjz);
        this.bno(mfn2.tka);
        this.bnp(mfn2.tkb);
    }

    public void bnn(int n) {
        this.tjz = n;
        this.tkc.bnq(n);
    }

    public void bno(int n) {
        this.tka = n;
        this.tkc.bnr(n);
    }

    public void bnp(int n) {
        this.tkb = n;
        this.tkc.bns(n);
    }
}

