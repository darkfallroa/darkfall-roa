// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aml
implements Cloneable,
Comparable {
    public String aoo;
    public int aol;
    public int NodeID;
    public String aai;
    public SFGUID fac;
    public SFGUID dbz;

    public boolean bla() {
        return this.fac != null;
    }

    public String toString() {
        if (this.fac != null) {
            return "\"" + this.aai + "\": Account " + this.aoo + "(" + this.aol + ") Online NodeID " + this.NodeID + " PO " + String.valueOf(this.fac) + " PSO " + String.valueOf(this.dbz);
        }
        return "\"" + this.aai + "\": Account " + this.aoo + "(" + this.aol + ") Offline PSO " + String.valueOf(this.dbz);
    }

    public boolean aaf(aml aml2) {
        return this.aag(aml2) == 0;
    }

    public int aag(aml aml2) {
        int n;
        if (this == aml2) {
            return 0;
        }
        if (this.aoo != aml2.aoo) {
            if (this.aoo == null) {
                return -1;
            }
            if (aml2.aoo == null) {
                return 1;
            }
            n = this.aoo.compareTo(aml2.aoo);
            if (n != 0) {
                return n;
            }
        }
        if (this.aol != aml2.aol) {
            return this.aol - aml2.aol;
        }
        if (this.NodeID != aml2.NodeID) {
            return this.NodeID - aml2.NodeID;
        }
        if (this.aai != aml2.aai) {
            if (this.aai == null) {
                return -1;
            }
            if (aml2.aai == null) {
                return 1;
            }
            n = this.aai.compareTo(aml2.aai);
            if (n != 0) {
                return n;
            }
        }
        if (this.fac != aml2.fac) {
            if (this.fac == null) {
                return -1;
            }
            if (aml2.fac == null) {
                return 1;
            }
            return this.fac.compareTo(aml2.fac);
        }
        if (this.dbz != aml2.dbz) {
            if (this.dbz == null) {
                return -1;
            }
            if (aml2.dbz == null) {
                return 1;
            }
            return this.dbz.compareTo(aml2.dbz);
        }
        return 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aag((aml)object);
    }
}

