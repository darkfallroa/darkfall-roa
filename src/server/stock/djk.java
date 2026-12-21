// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class djk
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kdk esO;

    djk(kdk kdk2) {
        this.esO = kdk2;
    }

    @Override
    public final void w() {
        if (!s && !kdk.a(this.esO)) {
            throw new AssertionError();
        }
        this.esO.bXm();
    }

    static {
        s = !kdk.class.desiredAssertionStatus();
    }
}

