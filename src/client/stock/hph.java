// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hph
implements ndk {
    static final /* synthetic */ boolean ammn;
    final /* synthetic */ hpd ammo;

    hph(hpd hpd2) {
        this.ammo = hpd2;
    }

    @Override
    public final void observeEvent() {
        if (!ammn && !this.ammo.amkw) {
            throw new AssertionError();
        }
        this.ammo.mfi();
    }

    static {
        ammn = !hpd.class.desiredAssertionStatus();
    }
}

