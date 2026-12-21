// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dfr
extends dzl {
    public int adO;
    public int adP;
    gey epQ = new gey();

    @Override
    public Object clone() {
        dfr dfr2 = (dfr)super.clone();
        dfr2.epQ = (gey)this.epQ.clone();
        return dfr2;
    }

    public void a(abp abp2) {
        this.nH(abp2.adP);
        this.nG(abp2.adO);
    }

    public void nG(int n2) {
        this.adO = n2;
        if (this.adO > this.epQ.hhj) {
            this.epQ.hhj = this.adO;
        }
    }

    public void nH(int n2) {
        this.adP = n2;
        if (this.adP > this.epQ.hhk) {
            this.epQ.hhk = this.adP;
        }
    }
}

