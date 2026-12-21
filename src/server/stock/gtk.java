// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gtk
implements Cloneable,
Comparable {
    public String gS;
    public int gP;
    public int NodeID;
    public String rH;
    public SFGUID hFC;
    public SFGUID kT;

    public boolean uC() {
        return this.hFC != null;
    }

    public String toString() {
        if (this.hFC != null) {
            return "\"" + this.rH + "\": Account " + this.gS + "(" + this.gP + ") Online NodeID " + this.NodeID + " PO " + this.hFC + " PSO " + this.kT;
        }
        return "\"" + this.rH + "\": Account " + this.gS + "(" + this.gP + ") Offline PSO " + this.kT;
    }

    public boolean f(gtk gtk2) {
        return this.g(gtk2) == 0;
    }

    public int g(gtk gtk2) {
        int n2;
        if (this == gtk2) {
            return 0;
        }
        if (this.gS != gtk2.gS) {
            if (this.gS == null) {
                return -1;
            }
            if (gtk2.gS == null) {
                return 1;
            }
            n2 = this.gS.compareTo(gtk2.gS);
            if (n2 != 0) {
                return n2;
            }
        }
        if (this.gP != gtk2.gP) {
            return this.gP - gtk2.gP;
        }
        if (this.NodeID != gtk2.NodeID) {
            return this.NodeID - gtk2.NodeID;
        }
        if (this.rH != gtk2.rH) {
            if (this.rH == null) {
                return -1;
            }
            if (gtk2.rH == null) {
                return 1;
            }
            n2 = this.rH.compareTo(gtk2.rH);
            if (n2 != 0) {
                return n2;
            }
        }
        if (this.hFC != gtk2.hFC) {
            if (this.hFC == null) {
                return -1;
            }
            if (gtk2.hFC == null) {
                return 1;
            }
            return this.hFC.compareTo(gtk2.hFC);
        }
        if (this.kT != gtk2.kT) {
            if (this.kT == null) {
                return -1;
            }
            if (gtk2.kT == null) {
                return 1;
            }
            return this.kT.compareTo(gtk2.kT);
        }
        return 0;
    }
}

