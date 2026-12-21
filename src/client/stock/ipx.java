// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ipx
implements ndk {
    static final /* synthetic */ boolean arlq;
    final /* synthetic */ ipi arlr;

    ipx(ipi ipi2) {
        this.arlr = ipi2;
    }

    @Override
    public final void observeEvent() {
        if (!arlq && this.arlr.arks == null) {
            throw new AssertionError();
        }
        this.arlr.ngt();
    }

    static {
        arlq = !ipi.class.desiredAssertionStatus();
    }
}

