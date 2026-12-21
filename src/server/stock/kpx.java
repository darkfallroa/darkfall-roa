// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpx
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gh kGs;

    kpx(gh gh2) {
        this.kGs = gh2;
    }

    @Override
    public final boolean cO() {
        if (!s && !gh.d(this.kGs)) {
            throw new AssertionError();
        }
        this.kGs.eK();
        return true;
    }

    static {
        s = !gh.class.desiredAssertionStatus();
    }
}

