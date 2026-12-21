// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cob {
    private boolean qjv = false;
    private boolean qjw = false;
    private int hdt = 0;

    public boolean gpb() {
        return this.qjv;
    }

    public void ans(boolean bl) {
        this.qjv = bl;
    }

    public boolean gpc() {
        return this.qjw;
    }

    public void ant(boolean bl) {
        this.qjw = bl;
    }

    public int cfr() {
        return this.hdt;
    }

    public void any(int n) {
        this.hdt = n;
    }

    public boolean equals(Object object) {
        cob cob2;
        return object instanceof cob && this.qjv == (cob2 = (cob)object).gpb() && this.qjw == cob2.gpc() && this.hdt == cob2.cfr();
    }

    public boolean aag(coa coa2) {
        assert (this.hdt > 0);
        if (this.qjv) {
            if (this.qjw) {
                return this.hdt != coa2.qjt;
            }
            return this.hdt != coa2.qjs;
        }
        if (this.qjw) {
            return this.hdt == coa2.qjt;
        }
        return this.hdt == coa2.qjs;
    }

    public cob gpd() {
        cob cob2 = new cob();
        cob2.ans(this.qjv);
        cob2.ant(this.qjw);
        cob2.any(this.hdt);
        return cob2;
    }
}

