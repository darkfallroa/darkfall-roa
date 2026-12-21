// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class vb {
    public final int Tw;
    public final int Tx;
    public final int Ty;
    public final int Tz;
    public final boolean TA;
    public final int TB;
    public final int TC;
    static final /* synthetic */ boolean s;
    final /* synthetic */ adk TD;

    public vb(adk adk2, int n2, int n3, int n4, int n5) {
        this.TD = adk2;
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        if (!s && n3 < 0) {
            throw new AssertionError();
        }
        if (!s && n4 < 0) {
            throw new AssertionError();
        }
        if (!s && n5 < 0) {
            throw new AssertionError();
        }
        this.Tw = n2;
        this.Tx = Math.min(n3, this.Tw / 2);
        if (!(s || this.Tx >= 0 && this.Tx <= n3)) {
            throw new AssertionError();
        }
        this.Ty = Math.min(n4, this.Tw / 2);
        if (!(s || this.Ty >= 0 && this.Ty <= n4)) {
            throw new AssertionError();
        }
        int n6 = this.Tw;
        n6 -= this.Tx;
        this.TC = n6 -= this.Ty;
        if (!(s || this.TC >= 0 && this.TC <= this.Tw)) {
            throw new AssertionError();
        }
        double d2 = (double)this.Tw / (double)adk.a(adk2);
        if (d2 > 1.0) {
            d2 = 1.0;
        }
        int n7 = (int)((double)this.TC * d2);
        if (!(s || n7 >= 0 && n7 <= this.TC)) {
            throw new AssertionError();
        }
        if (n7 < n5) {
            n7 = n5;
        }
        this.Tz = n7;
        boolean bl2 = true;
        int n8 = this.TC - this.Tz;
        if (n8 <= 0) {
            n8 = 0;
            bl2 = false;
        }
        this.TA = bl2;
        this.TB = n8;
    }

    public int cg(int n2) {
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        if (!s && n2 > this.TB) {
            throw new AssertionError();
        }
        int n3 = n2 * adk.a(this.TD) / this.TC;
        if (!s && n3 < 0) {
            throw new AssertionError();
        }
        if (!(s || n3 == 0 && adk.a(this.TD) == 0 || n3 < adk.a(this.TD))) {
            throw new AssertionError();
        }
        return n3;
    }

    public int ch(int n2) {
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        if ((n2 != 0 || adk.a(this.TD) != 0) && n2 >= adk.a(this.TD)) {
            n2 = adk.a(this.TD);
        }
        if (n2 == 0) {
            return 0;
        }
        int n3 = n2 * this.TC / adk.a(this.TD);
        if (n3 < this.TB) {
            ++n3;
        } else if (n3 > this.TB) {
            n3 = this.TB;
        }
        if (!s && n3 < 0) {
            throw new AssertionError();
        }
        if (!s && n3 > this.TB) {
            throw new AssertionError();
        }
        return n3;
    }

    static {
        s = !adk.class.desiredAssertionStatus();
    }
}

