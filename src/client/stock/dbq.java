// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbq
extends dca {
    public int thx;
    public int thy;
    public int thz;
    public int tia;
    public int tib;
    public int tic;
    public dbr tid = new dbr();

    @Override
    public Object clone() {
        dbq dbq2 = (dbq)super.clone();
        dbq2.tid = (dbr)this.tid.clone();
        return dbq2;
    }

    public void aab(mfn mfn2) {
        this.bmt(mfn2.thx);
        this.bmu(mfn2.thy);
        this.bmv(mfn2.thz);
        this.bmw(mfn2.tia);
        this.bmx(mfn2.tib);
        this.bmy(mfn2.tic);
    }

    public void bmt(int n) {
        this.thx = n;
        if (this.thx > this.tid.tie) {
            this.tid.tie = this.thx;
        }
    }

    public void bmu(int n) {
        this.thy = n;
        if (this.thy > this.tid.tif) {
            this.tid.tif = this.thy;
        }
    }

    public void bmv(int n) {
        this.thz = n;
        if (this.thz > this.tid.tig) {
            this.tid.tig = this.thz;
        }
    }

    public void bmw(int n) {
        this.tia = n;
        if (this.tia > this.tid.tih) {
            this.tid.tih = this.tia;
        }
    }

    public void bmx(int n) {
        this.tib = n;
        if (this.tib > this.tid.tii) {
            this.tid.tii = this.tib;
        }
    }

    public void bmy(int n) {
        this.tic = n;
        if (this.tic > this.tid.tij) {
            this.tid.tij = this.tic;
        }
    }
}

