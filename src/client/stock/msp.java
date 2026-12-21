// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class msp
extends mtm {
    private int ainp;
    private boolean ainq;
    private int agbm;

    public msp() {
        this.bmzb = 524;
    }

    public boolean hvo() {
        return this.ainq;
    }

    public void axk(boolean bl) {
        this.ainq = bl;
    }

    public int lft() {
        return this.ainp;
    }

    public void cpn(int n) {
        this.ainp = n;
    }

    public int dsx() {
        return this.agbm;
    }

    public void cpo(int n) {
        this.agbm = n;
    }

    @Override
    public String toString() {
        return "LoadCount = " + this.ainp + ", TotalCount = " + this.agbm + ", AllLoaded = " + this.ainq;
    }
}

