// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdt
implements ndn {
    static final /* synthetic */ boolean axtd;
    final /* synthetic */ kdn axte;

    kdt(kdn kdn2) {
        this.axte = kdn2;
    }

    @Override
    public final boolean lwu() {
        if (!axtd && !this.axte.Initialized) {
            throw new AssertionError();
        }
        this.axte.pcn();
        return false;
    }

    static {
        axtd = !kdn.class.desiredAssertionStatus();
    }
}

