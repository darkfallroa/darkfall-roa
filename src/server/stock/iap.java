// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iap {
    public final int hFm;
    public final evp eqb;
    static final /* synthetic */ boolean s;

    public iap(int n2, evp evp2) {
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        this.hFm = n2;
        this.eqb = evp2;
    }

    static {
        s = !am.class.desiredAssertionStatus();
    }
}

