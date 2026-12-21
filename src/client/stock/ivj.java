// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ivj {
    public final lbb asgs;
    public final kwy asgt;
    public final nhi asgu;
    public final int asgv;
    static final /* synthetic */ boolean asgw;

    public ivj(lbb lbb2, kwy kwy2, nhi nhi2, int n) {
        if (!asgw && lbb2 == null) {
            throw new AssertionError();
        }
        if (!asgw && kwy2 == null) {
            throw new AssertionError();
        }
        if (!asgw && nhi2 == null) {
            throw new AssertionError();
        }
        if (!asgw && n <= 0) {
            throw new AssertionError();
        }
        this.asgs = lbb2;
        this.asgt = kwy2;
        this.asgu = nhi2;
        this.asgv = n;
    }

    static {
        asgw = !ivg.class.desiredAssertionStatus();
    }
}

