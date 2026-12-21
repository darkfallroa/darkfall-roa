// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iuc
implements ndk {
    static final /* synthetic */ boolean asca;
    final /* synthetic */ iub ascb;

    iuc(iub iub2) {
        this.ascb = iub2;
    }

    @Override
    public final void observeEvent() {
        if (!asca && !this.ascb.Initialized) {
            throw new AssertionError();
        }
        this.ascb.nmu();
    }

    static {
        asca = !iub.class.desiredAssertionStatus();
    }
}

