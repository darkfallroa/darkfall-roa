// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iwx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fna fmN;

    iwx(fna fna2) {
        this.fmN = fna2;
    }

    @Override
    public final void w() {
        if (!s && !fna.a(this.fmN)) {
            throw new AssertionError();
        }
    }

    static {
        s = !fna.class.desiredAssertionStatus();
    }
}

