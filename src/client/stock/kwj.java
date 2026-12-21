// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kwj
implements ndn {
    static final /* synthetic */ boolean banx;
    final /* synthetic */ kwh bany;

    kwj(kwh kwh2) {
        this.bany = kwh2;
    }

    @Override
    public final boolean lwu() {
        if (!banx && !this.bany.Initialized) {
            throw new AssertionError();
        }
        this.bany.banq.bgh(true);
        return true;
    }

    static {
        banx = !kwh.class.desiredAssertionStatus();
    }
}

