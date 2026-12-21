// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kuu
implements ndn {
    static final /* synthetic */ boolean bahn;
    final /* synthetic */ kup baho;

    kuu(kup kup2) {
        this.baho = kup2;
    }

    @Override
    public final boolean lwu() {
        if (!bahn && !this.baho.Initialized) {
            throw new AssertionError();
        }
        this.baho.por();
        return true;
    }

    static {
        bahn = !kup.class.desiredAssertionStatus();
    }
}

