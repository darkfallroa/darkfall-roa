// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cdr {
    private boolean dzL = false;
    private boolean dzM = false;
    private int NF = 0;

    public boolean acb() {
        return this.dzL;
    }

    public void em(boolean bl2) {
        this.dzL = bl2;
    }

    public boolean acc() {
        return this.dzM;
    }

    public void en(boolean bl2) {
        this.dzM = bl2;
    }

    public int Vf() {
        return this.NF;
    }

    public void iP(int n2) {
        this.NF = n2;
    }

    public boolean equals(Object object) {
        cdr cdr2;
        return object instanceof cdr && this.dzL == (cdr2 = (cdr)object).acb() && this.dzM == cdr2.acc() && this.NF == cdr2.Vf();
    }

    public boolean g(ikp ikp2) {
        assert (this.NF > 0);
        if (this.dzL) {
            if (this.dzM) {
                return this.NF != ikp2.JL;
            }
            return this.NF != ikp2.aOE;
        }
        if (this.dzM) {
            return this.NF == ikp2.JL;
        }
        return this.NF == ikp2.aOE;
    }

    public cdr acd() {
        cdr cdr2 = new cdr();
        cdr2.em(this.dzL);
        cdr2.en(this.dzM);
        cdr2.iP(this.NF);
        return cdr2;
    }
}

