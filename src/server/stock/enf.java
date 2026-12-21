// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class enf {
    public final hbe bkL;
    public final hcz buG;
    public final eig ftk;
    static final /* synthetic */ boolean s;

    public enf(hbe hbe2, hcz hcz2, eig eig2) {
        if (!s && hbe2 == null) {
            throw new AssertionError();
        }
        if (!s && hcz2 == null) {
            throw new AssertionError();
        }
        this.bkL = hbe2;
        this.buG = hcz2;
        this.ftk = eig2;
    }

    static {
        s = !jpd.class.desiredAssertionStatus();
    }
}

