// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qde {
    public final String cduy;
    public final String cduz;
    public final int cdva;
    public final int cdvb;
    public final int cdvc;
    public final int cdvd;
    public final int cdve;

    qde(String string, String string2, int n, int n2, int n3, int n4, int n5) {
        this.cduy = string;
        this.cduz = string2;
        this.cdva = n;
        this.cdvb = n2;
        this.cdvc = n3;
        this.cdvd = n4;
        this.cdve = n5;
    }

    public boolean utc() {
        return this.cdvb == this.cdvd && this.cdvc == this.cdve;
    }

    public int utd() {
        int n;
        int n2 = Math.abs(this.cdvb - this.cdvd);
        return n2 > (n = Math.abs(this.cdvc - this.cdve)) ? n2 : n;
    }

    public String toString() {
        return this.cduy + "(" + this.cdvb + "," + this.cdvc + ") -> " + this.cduz + "(" + this.cdvd + "," + this.cdve + ")";
    }
}

