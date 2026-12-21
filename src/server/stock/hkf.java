// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hkf {
    public final bjl Tm;
    public final eig ftk;
    public final int inz;
    public final evp eqb;
    static final /* synthetic */ boolean s;

    public hkf(bjl bjl2, eig eig2, int n2, evp evp2) {
        if (!s && bjl2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        this.Tm = bjl2;
        this.ftk = eig2;
        this.inz = n2;
        this.eqb = evp2;
    }

    static {
        s = !hkk.class.desiredAssertionStatus();
    }
}

