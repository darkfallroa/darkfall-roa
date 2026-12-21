// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcd
extends dca {
    public int tle;
    public int tlf;
    public int tlg;
    public int tlh;
    public int tli;
    public dce tlj = new dce();

    @Override
    public Object clone() {
        dcd dcd2 = (dcd)super.clone();
        dcd2.tlj = (dce)this.tlj.clone();
        return dcd2;
    }

    public void aab(mfn mfn2) {
        this.boe(mfn2.tle);
        this.bof(mfn2.tlf);
        this.bog(mfn2.tlg);
        this.boh(mfn2.tlh);
        this.boi(mfn2.tli);
    }

    public void boe(int n) {
        this.tle = n;
        if (this.tle > this.tlj.tlk) {
            this.tlj.tlk = this.tle;
        }
    }

    public void bof(int n) {
        this.tlf = n;
        if (this.tlf > this.tlj.tll) {
            this.tlj.tll = this.tlf;
        }
    }

    public void bog(int n) {
        this.tlg = n;
        if (this.tlg > this.tlj.tlm) {
            this.tlj.tlm = this.tlg;
        }
    }

    public void boh(int n) {
        this.tlh = n;
        if (this.tlh > this.tlj.tln) {
            this.tlj.tln = this.tlh;
        }
    }

    public void boi(int n) {
        this.tli = n;
        if (this.tli > this.tlj.tlo) {
            this.tlj.tlo = this.tli;
        }
    }
}

