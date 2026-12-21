// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hro
implements ndk {
    static final /* synthetic */ boolean aoav;
    final /* synthetic */ hrn aoaw;

    hro(hrn hrn2) {
        this.aoaw = hrn2;
    }

    @Override
    public final void observeEvent() {
        if (!aoav && !this.aoaw.amkw) {
            throw new AssertionError();
        }
        this.aoaw.mhn();
    }

    static {
        aoav = !hrn.class.desiredAssertionStatus();
    }
}

