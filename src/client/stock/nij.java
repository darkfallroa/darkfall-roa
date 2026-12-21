// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nij {
    private int btlu = -1;
    private SFVector3 afp = null;

    public nij() {
    }

    public nij(int n, SFVector3 sFVector3) {
        this.btlu = n;
        this.afp = sFVector3;
    }

    public int shd() {
        return this.btlu;
    }

    public void dxv(int n) {
        this.btlu = n;
    }

    public SFVector3 she() {
        return this.afp;
    }

    public void aka(SFVector3 sFVector3) {
        this.afp = sFVector3;
    }

    public String toString() {
        return "Place: " + this.btlu + ", Coords: " + String.valueOf(this.afp);
    }
}

