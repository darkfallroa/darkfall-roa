// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ipy
implements ndk {
    static final /* synthetic */ boolean arls;
    final /* synthetic */ ipi arlt;

    ipy(ipi ipi2) {
        this.arlt = ipi2;
    }

    @Override
    public final void observeEvent() {
        if (!arls && this.arlt.arks == null) {
            throw new AssertionError();
        }
        this.arlt.bck(false);
        this.arlt.arks = null;
    }

    static {
        arls = !ipi.class.desiredAssertionStatus();
    }
}

