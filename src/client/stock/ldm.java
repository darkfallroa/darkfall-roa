// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ldm {
    public final int bbmw;
    public final int bbmx;
    public final int bbmy;
    public final int bbmz;
    public final boolean bbna;
    public final int bbnb;
    public final int bbnc;
    static final /* synthetic */ boolean bbnd;
    final /* synthetic */ ldl bbne;

    public ldm(ldl ldl2, int n, int n2, int n3, int n4) {
        this.bbne = ldl2;
        if (!bbnd && n < 0) {
            throw new AssertionError();
        }
        if (!bbnd && n2 < 0) {
            throw new AssertionError();
        }
        if (!bbnd && n3 < 0) {
            throw new AssertionError();
        }
        if (!bbnd && n4 < 0) {
            throw new AssertionError();
        }
        this.bbmw = n;
        this.bbmx = Math.min(n2, this.bbmw / 2);
        if (!(bbnd || this.bbmx >= 0 && this.bbmx <= n2)) {
            throw new AssertionError();
        }
        this.bbmy = Math.min(n3, this.bbmw / 2);
        if (!(bbnd || this.bbmy >= 0 && this.bbmy <= n3)) {
            throw new AssertionError();
        }
        int n5 = this.bbmw;
        n5 -= this.bbmx;
        this.bbnc = n5 -= this.bbmy;
        if (!(bbnd || this.bbnc >= 0 && this.bbnc <= this.bbmw)) {
            throw new AssertionError();
        }
        double d = (double)this.bbmw / (double)ldl2.bbmt;
        if (d > 1.0) {
            d = 1.0;
        }
        int n6 = (int)((double)this.bbnc * d);
        if (!(bbnd || n6 >= 0 && n6 <= this.bbnc)) {
            throw new AssertionError();
        }
        if (n6 < n4) {
            n6 = n4;
        }
        this.bbmz = n6;
        boolean bl = true;
        int n7 = this.bbnc - this.bbmz;
        if (n7 <= 0) {
            n7 = 0;
            bl = false;
        }
        this.bbna = bl;
        this.bbnb = n7;
    }

    public int dij(int n) {
        if (!bbnd && n < 0) {
            throw new AssertionError();
        }
        if (!bbnd && n > this.bbnb) {
            throw new AssertionError();
        }
        int n2 = n * this.bbne.bbmt / this.bbnc;
        if (!bbnd && n2 < 0) {
            throw new AssertionError();
        }
        if (!(bbnd || n2 == 0 && this.bbne.bbmt == 0 || n2 < this.bbne.bbmt)) {
            throw new AssertionError();
        }
        return n2;
    }

    public int dik(int n) {
        if (!bbnd && n < 0) {
            throw new AssertionError();
        }
        if ((n != 0 || this.bbne.bbmt != 0) && n >= this.bbne.bbmt) {
            n = this.bbne.bbmt;
        }
        if (n == 0) {
            return 0;
        }
        int n2 = n * this.bbnc / this.bbne.bbmt;
        if (n2 < this.bbnb) {
            ++n2;
        } else if (n2 > this.bbnb) {
            n2 = this.bbnb;
        }
        if (!bbnd && n2 < 0) {
            throw new AssertionError();
        }
        if (!bbnd && n2 > this.bbnb) {
            throw new AssertionError();
        }
        return n2;
    }

    static {
        bbnd = !ldl.class.desiredAssertionStatus();
    }
}

