// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jtc {
    public final int jQb;
    public final int jQc;
    public final int lb;
    static final /* synthetic */ boolean s;

    public jtc(int n2, int n3, int n4) {
        if (!s && n2 == 0) {
            throw new AssertionError();
        }
        if (!s && n3 == 0) {
            throw new AssertionError();
        }
        this.lb = n2;
        this.jQb = n3;
        this.jQc = n4;
    }

    public jtc(int n2, int n3) {
        if (!s && n2 == 0) {
            throw new AssertionError();
        }
        if (!s && n3 == 0) {
            throw new AssertionError();
        }
        this.lb = n2;
        this.jQb = n3;
        this.jQc = 1;
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

