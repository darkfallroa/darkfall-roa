// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iuq
implements ndk {
    static final /* synthetic */ boolean asec;
    final /* synthetic */ iup ased;

    iuq(iup iup2) {
        this.ased = iup2;
    }

    @Override
    public final void observeEvent() {
        if (!asec && !this.ased.Initialized) {
            throw new AssertionError();
        }
        this.ased.nmu();
    }

    static {
        asec = !iup.class.desiredAssertionStatus();
    }
}

