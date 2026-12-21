// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iud
implements ndk {
    static final /* synthetic */ boolean ascc;
    final /* synthetic */ iub ascd;

    iud(iub iub2) {
        this.ascd = iub2;
    }

    @Override
    public final void observeEvent() {
        if (!ascc && !this.ascd.Initialized) {
            throw new AssertionError();
        }
        this.ascd.nmv();
        this.ascd.nmu();
    }

    static {
        ascc = !iub.class.desiredAssertionStatus();
    }
}

