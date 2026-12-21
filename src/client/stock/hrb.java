// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hrb
implements ndk {
    static final /* synthetic */ boolean anzm;
    final /* synthetic */ hqz anzn;

    hrb(hqz hqz2) {
        this.anzn = hqz2;
    }

    @Override
    public final void observeEvent() {
        if (!anzm && !this.anzn.Initialized) {
            throw new AssertionError();
        }
        this.anzn.mhf();
    }

    static {
        anzm = !hqz.class.desiredAssertionStatus();
    }
}

