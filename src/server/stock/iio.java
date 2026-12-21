// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iio {
    public final aes cvK;
    public final iri Tl;
    public final fnr aGm;
    public final bjl esR;
    public final eig iTa;
    public final eig iTb;
    static final /* synthetic */ boolean s;

    public iio(aes aes2, iri iri2, fnr fnr2, bjl bjl2, eig eig2, eig eig3) {
        if (!s && aes2 == null) {
            throw new AssertionError();
        }
        if (!s && iri2 == null) {
            throw new AssertionError();
        }
        if (!s && fnr2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        if (!s && eig2.ang.W != eig3.ang.W) {
            throw new AssertionError();
        }
        this.cvK = aes2;
        this.Tl = iri2;
        this.aGm = fnr2;
        this.esR = bjl2;
        this.iTa = eig2;
        this.iTb = eig3;
    }

    static {
        s = !py.class.desiredAssertionStatus();
    }
}

