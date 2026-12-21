// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ilh
implements ndk {
    static final /* synthetic */ boolean aqud;
    final /* synthetic */ ila aque;

    ilh(ila ila2) {
        this.aque = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqud && !this.aque.Initialized) {
            throw new AssertionError();
        }
        this.aque.ncj();
    }

    static {
        aqud = !ila.class.desiredAssertionStatus();
    }
}

