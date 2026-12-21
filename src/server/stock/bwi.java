// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bwi
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bzp dah;

    bwi(bzp bzp2) {
        this.dah = bzp2;
    }

    @Override
    public final void w() {
        if (!s && !bzp.a(this.dah)) {
            throw new AssertionError();
        }
    }

    static {
        s = !bzp.class.desiredAssertionStatus();
    }
}

