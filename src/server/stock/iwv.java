// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iwv
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fna fmN;

    iwv(fna fna2) {
        this.fmN = fna2;
    }

    @Override
    public final void w() {
        if (!s && !fna.a(this.fmN)) {
            throw new AssertionError();
        }
        fna.a(this.fmN, null);
    }

    static {
        s = !fna.class.desiredAssertionStatus();
    }
}

