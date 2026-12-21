// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kuv
implements ndn {
    static final /* synthetic */ boolean bahp;
    final /* synthetic */ kup bahq;

    kuv(kup kup2) {
        this.bahq = kup2;
    }

    @Override
    public final boolean lwu() {
        if (!bahp && !this.bahq.Initialized) {
            throw new AssertionError();
        }
        this.bahq.pos();
        return true;
    }

    static {
        bahp = !kup.class.desiredAssertionStatus();
    }
}

