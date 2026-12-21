// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpb
implements ndk {
    static final /* synthetic */ boolean amlg;
    final /* synthetic */ hox amlh;

    hpb(hox hox2) {
        this.amlh = hox2;
    }

    @Override
    public final void observeEvent() {
        if (!amlg && !this.amlh.amkw) {
            throw new AssertionError();
        }
        this.amlh.mfi();
    }

    static {
        amlg = !hox.class.desiredAssertionStatus();
    }
}

