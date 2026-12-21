// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qwk
extends mbb {
    public String cjak = "";
    public String cjlp = "";
    public String eyr = "";
    public String uac;
    public boolean ilc = false;
    public long cjlv;
    public long cjlx;
    public long ckhm;
    public int cjly;
    public boolean cjuu;
    public int cjlz;

    public int vtj() {
        int n = this.cjlz - this.cjly;
        return n > 0 ? n : 0;
    }

    public boolean aaf(long l, long l2) {
        return this.aag(l, l2) && this.vtj() > 0;
    }

    public boolean aag(long l, long l2) {
        return this.ilc && l - this.cjlv < l2;
    }

    public boolean aah(long l, long l2) {
        if (this.ckhm == 0L || l == 0L) {
            return false;
        }
        long l3 = this.ckhm - l;
        if (l3 < 0L) {
            l3 = -l3;
        }
        return l3 <= l2;
    }

    public String toString() {
        return "InstanceHost[satellite=" + this.cjak + " address=" + this.cjlp + " tile=" + this.eyr + " ready=" + this.ilc + " load=" + this.cjly + "/" + this.cjlz + " heartbeat=" + this.cjlv + " clockEpoch=" + this.ckhm + "]";
    }
}

