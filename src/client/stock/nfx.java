// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nfx {
    private double auw;
    private int eqy;
    private int bszz;

    public nfx(int n) {
        assert (n > 0);
        this.bszz = n;
    }

    public final int aim(double d) {
        ++this.eqy;
        if (d < this.auw + 1.0 / (double)this.bszz) {
            return 0;
        }
        int n = this.eqy * this.bszz;
        this.auw = d;
        this.eqy = 0;
        return n;
    }
}

