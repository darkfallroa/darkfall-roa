// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hoc
implements ndk {
    static final /* synthetic */ boolean amct;
    final /* synthetic */ hob amcu;

    hoc(hob hob2) {
        this.amcu = hob2;
    }

    @Override
    public final void observeEvent() {
        if (!amct && !this.amcu.Initialized) {
            throw new AssertionError();
        }
        if (this.amcu.mbu().owp()) {
            this.amcu.amcn.owt();
        }
    }

    static {
        amct = !hob.class.desiredAssertionStatus();
    }
}

