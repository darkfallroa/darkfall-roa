// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cwe {
    public final bjl Tm;
    public final eig eeH;
    public final eig eeI;
    public final int eeJ;
    public final int Lo;
    public final int eeK;
    public final lzk eeL;
    public final lzk eeM;
    public final lzk eeN;
    static final /* synthetic */ boolean s;

    public cwe(bjl bjl2, eig eig2, eig eig3, int n2, int n3, int n4, lzk lzk2, lzk lzk3, lzk lzk4) {
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        if (!s && n3 <= 0) {
            throw new AssertionError();
        }
        if (!s && n4 <= 0) {
            throw new AssertionError();
        }
        this.Tm = bjl2;
        this.eeH = eig2;
        this.eeI = eig3;
        this.eeJ = n2;
        this.Lo = n3;
        this.eeK = n4;
        this.eeL = lzk2;
        this.eeM = lzk3;
        this.eeN = lzk4;
    }

    static {
        s = !qe.class.desiredAssertionStatus();
    }
}

