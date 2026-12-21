// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kik {
    public final bjl Tm;
    public final eig ksb;
    public final eig ksc;
    static final /* synthetic */ boolean s;

    public kik(bjl bjl2, eig eig2, eig eig3) {
        if (!s && bjl2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        this.Tm = bjl2;
        this.ksb = eig2;
        this.ksc = eig3;
    }

    static {
        s = !eyj.class.desiredAssertionStatus();
    }
}

