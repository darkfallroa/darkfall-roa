// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpg
implements ndk {
    static final /* synthetic */ boolean amml;
    final /* synthetic */ hpd ammm;

    hpg(hpd hpd2) {
        this.ammm = hpd2;
    }

    @Override
    public final void observeEvent() {
        if (!amml && !this.ammm.amkw) {
            throw new AssertionError();
        }
        this.ammm.mfk();
    }

    static {
        amml = !hpd.class.desiredAssertionStatus();
    }
}

