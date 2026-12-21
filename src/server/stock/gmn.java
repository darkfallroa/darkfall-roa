// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gmn {
    private int hsQ = -1;
    private SFVector3 dxd = null;

    public gmn() {
    }

    public gmn(int n2, SFVector3 sFVector3) {
        this.hsQ = n2;
        this.dxd = sFVector3;
    }

    public int bfN() {
        return this.hsQ;
    }

    public void wB(int n2) {
        this.hsQ = n2;
    }

    public SFVector3 abx() {
        return this.dxd;
    }

    public void af(SFVector3 sFVector3) {
        this.dxd = sFVector3;
    }

    public String toString() {
        return "Place: " + this.hsQ + ", Coords: " + this.dxd;
    }
}

