// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ilf
implements ndk {
    static final /* synthetic */ boolean aqua;
    final /* synthetic */ ila aqub;

    ilf(ila ila2) {
        this.aqub = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqua && !this.aqub.Initialized) {
            throw new AssertionError();
        }
        this.aqub.ncl();
    }

    static {
        aqua = !ila.class.desiredAssertionStatus();
    }
}

