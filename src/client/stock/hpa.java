// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpa
implements ndk {
    static final /* synthetic */ boolean amle;
    final /* synthetic */ hox amlf;

    hpa(hox hox2) {
        this.amlf = hox2;
    }

    @Override
    public final void observeEvent() {
        if (!amle && !this.amlf.amkw) {
            throw new AssertionError();
        }
        this.amlf.mfa();
    }

    static {
        amle = !hox.class.desiredAssertionStatus();
    }
}

