// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qxm {
    public final String cibd;
    public final String cvmv;
    public final int cibe;
    public final int cicr;
    public final int cics;
    public final byte cict;
    public final int cicu;

    qxm(String string, int n, int n2, int n3, byte by, int n4, String string2) {
        this.cibd = string;
        this.cibe = n;
        this.cicr = n2;
        this.cics = n3;
        this.cict = by;
        this.cicu = n4;
        this.cvmv = string2;
    }

    public String ehe(int n) {
        String string = qcx.aab(this.cict);
        if (string == null) {
            return "";
        }
        int n2 = n > 0 ? n : 0;
        int n3 = this.cicu - n2;
        if (n3 < 0) {
            n3 = 0;
        }
        Object object = "(" + string + " " + qcx.ehd(n3) + ")";
        if (this.cvmv != null && this.cvmv.length() > 0) {
            object = nfb.cxtx.aad(new nly((String)object), new nly(this.cvmv)).fjh();
        }
        return object;
    }

    public String toString() {
        return this.cibd + " " + this.ehe(0);
    }
}

