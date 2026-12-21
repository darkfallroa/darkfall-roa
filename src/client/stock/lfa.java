// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lfa {
    public final lcp bbsd;
    public final nki bbse;
    public final int bbsf;
    public final kwy bbsg;
    static final /* synthetic */ boolean bbsh;

    public lfa(lcp lcp2, nki nki2, int n, kwy kwy2) {
        if (!bbsh && lcp2 == null) {
            throw new AssertionError();
        }
        if (!bbsh && nki2 == null) {
            throw new AssertionError();
        }
        if (!bbsh && kwy2 == null) {
            throw new AssertionError();
        }
        this.bbsd = lcp2;
        this.bbse = nki2;
        this.bbsf = n;
        this.bbsg = kwy2;
    }

    static {
        bbsh = !lez.class.desiredAssertionStatus();
    }
}

