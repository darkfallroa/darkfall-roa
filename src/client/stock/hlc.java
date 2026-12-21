// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hlc
implements ndk {
    static final /* synthetic */ boolean alqs;
    final /* synthetic */ hla alqt;

    hlc(hla hla2) {
        this.alqt = hla2;
    }

    @Override
    public final void observeEvent() {
        if (!alqs && !this.alqt.Initialized) {
            throw new AssertionError();
        }
        if (!alqs && this.alqt.alqk != null) {
            throw new AssertionError();
        }
        this.alqt.aaa(this.alqt.alqn, this.alqt.aida);
    }

    static {
        alqs = !hla.class.desiredAssertionStatus();
    }
}

