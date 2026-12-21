// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpe
implements ndk {
    static final /* synthetic */ boolean ammh;
    final /* synthetic */ hpd ammi;

    hpe(hpd hpd2) {
        this.ammi = hpd2;
    }

    @Override
    public final void observeEvent() {
        if (!ammh && !this.ammi.amkw) {
            throw new AssertionError();
        }
        this.ammi.bav(false);
    }

    static {
        ammh = !hpd.class.desiredAssertionStatus();
    }
}

