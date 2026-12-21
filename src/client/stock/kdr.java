// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdr
implements ndn {
    static final /* synthetic */ boolean axsz;
    final /* synthetic */ kdn axta;

    kdr(kdn kdn2) {
        this.axta = kdn2;
    }

    @Override
    public final boolean lwu() {
        if (!axsz && !this.axta.Initialized) {
            throw new AssertionError();
        }
        this.axta.den(1);
        return true;
    }

    static {
        axsz = !kdn.class.desiredAssertionStatus();
    }
}

