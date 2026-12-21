// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcb
extends dca {
    public int tkt;
    public int tku;
    public int tkv;
    public int tkw;
    public int tkx;
    public dcc tky = new dcc();

    @Override
    public Object clone() {
        dcb dcb2 = (dcb)super.clone();
        dcb2.tky = (dcc)this.tky.clone();
        return dcb2;
    }

    public void aab(mfn mfn2) {
        this.bnz(mfn2.tkt);
        this.boa(mfn2.tku);
        this.bob(mfn2.tkv);
        this.boc(mfn2.tkw);
        this.bod(mfn2.tkx);
    }

    public void bnz(int n) {
        this.tkt = n;
        if (this.tkt > this.tky.tkz) {
            this.tky.tkz = this.tkt;
        }
    }

    public void boa(int n) {
        this.tku = n;
        if (this.tku > this.tky.tla) {
            this.tky.tla = this.tku;
        }
    }

    public void bob(int n) {
        this.tkv = n;
        if (this.tkv > this.tky.tlb) {
            this.tky.tlb = this.tkv;
        }
    }

    public void boc(int n) {
        this.tkw = n;
        if (this.tkw > this.tky.tlc) {
            this.tky.tlc = this.tkw;
        }
    }

    public void bod(int n) {
        this.tkx = n;
        if (this.tkx > this.tky.tld) {
            this.tky.tld = this.tkx;
        }
    }
}

