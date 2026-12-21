// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lfv {
    public final lcp bbvf;
    public final nki bbvg;
    public final nki bbvh;
    static final /* synthetic */ boolean bbvi;

    public lfv(lcp lcp2, nki nki2, nki nki3) {
        if (!bbvi && lcp2 == null) {
            throw new AssertionError();
        }
        if (!bbvi && nki2 == null) {
            throw new AssertionError();
        }
        if (!bbvi && nki3 == null) {
            throw new AssertionError();
        }
        this.bbvf = lcp2;
        this.bbvg = nki2;
        this.bbvh = nki3;
    }

    static {
        bbvi = !lfu.class.desiredAssertionStatus();
    }
}

