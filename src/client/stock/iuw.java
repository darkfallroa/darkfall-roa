// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iuw
implements ndk {
    static final /* synthetic */ boolean asez;
    final /* synthetic */ iuv asfa;

    iuw(iuv iuv2) {
        this.asfa = iuv2;
    }

    @Override
    public final void observeEvent() {
        if (!asez && !this.asfa.Initialized) {
            throw new AssertionError();
        }
        this.asfa.imx();
    }

    static {
        asez = !iuv.class.desiredAssertionStatus();
    }
}

