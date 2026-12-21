// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eps {
    public final bsp Rb;
    public final int fvi;
    public final int fvj;
    public final fll fvk;
    public final eig fvl;
    public final eig fvm;
    public final eig fvn;
    static final /* synthetic */ boolean s;

    public eps(bsp bsp2, int n2, int n3, fll fll2, lzk lzk2, eig eig2, eig eig3, eig eig4) {
        if (!s && bsp2 == null) {
            throw new AssertionError();
        }
        if (!s && fll2 == null) {
            throw new AssertionError();
        }
        if (!s && lzk2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        if (!s && eig4 == null) {
            throw new AssertionError();
        }
        this.Rb = bsp2;
        this.fvi = n2;
        this.fvj = n3;
        this.fvk = fll2;
        this.fvl = eig2;
        this.fvm = eig3;
        this.fvn = eig4;
    }

    static {
        s = !aug.class.desiredAssertionStatus();
    }
}

