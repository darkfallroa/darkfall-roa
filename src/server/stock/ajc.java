// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ajc {
    private double wU;
    private int aCs;
    private int aCt;

    public ajc(int n2) {
        assert (n2 > 0);
        this.aCt = n2;
    }

    public final int z(double d2) {
        ++this.aCs;
        if (d2 < this.wU + 1.0 / (double)this.aCt) {
            return 0;
        }
        int n2 = this.aCs * this.aCt;
        this.wU = d2;
        this.aCs = 0;
        return n2;
    }
}

