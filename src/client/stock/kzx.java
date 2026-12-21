// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kzx {
    public final lcp bayx;
    public final nki bayy;
    public final nki bayz;
    public final int baza;
    public final int bazb;
    public final int bazc;
    public final nkh bazd;
    public final nkh baze;
    public final nkh bazf;
    static final /* synthetic */ boolean bazg;

    public kzx(lcp lcp2, nki nki2, nki nki3, int n, int n2, int n3, nkh nkh2, nkh nkh3, nkh nkh4) {
        if (!bazg && nki2 == null) {
            throw new AssertionError();
        }
        if (!bazg && nki3 == null) {
            throw new AssertionError();
        }
        if (!bazg && n < 0) {
            throw new AssertionError();
        }
        if (!bazg && n2 <= 0) {
            throw new AssertionError();
        }
        if (!bazg && n3 <= 0) {
            throw new AssertionError();
        }
        this.bayx = lcp2;
        this.bayy = nki2;
        this.bayz = nki3;
        this.baza = n;
        this.bazb = n2;
        this.bazc = n3;
        this.bazd = nkh2;
        this.baze = nkh3;
        this.bazf = nkh4;
    }

    static {
        bazg = !kzw.class.desiredAssertionStatus();
    }
}

