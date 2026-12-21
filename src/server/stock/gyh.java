// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gyh {
    private lzi hNy;
    private int hNz;
    private double cvm;

    gyh(int n2) {
        this.hNz = n2;
    }

    public String toString() {
        return null;
    }

    lzi blM() {
        return this.hNy;
    }

    double blN() {
        return this.cvm;
    }

    boolean blO() {
        return this.hNy != null && this.hNy.ctk() != null;
    }

    boolean aE(double d2) {
        return this.cvm < d2;
    }

    void a(lzi lzi2) {
        this.hNy = lzi2;
    }

    void yg(int n2) {
        this.hNz = n2;
    }

    void aF(double d2) {
        this.cvm = d2;
    }

    void aG(double d2) {
        this.cvm = d2 + (double)this.hNz;
    }
}

