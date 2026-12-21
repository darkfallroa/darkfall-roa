// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kox
implements ndk {
    static final /* synthetic */ boolean azmc;
    final /* synthetic */ koq azmd;

    kox(koq koq2) {
        this.azmd = koq2;
    }

    @Override
    public final void observeEvent() {
        if (!azmc && !this.azmd.Initialized) {
            throw new AssertionError();
        }
        if (!azmc && this.azmd.azlh == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.azmd.azlh.pcu();
        kuw kuw2 = kup2.poq();
        if (kuw2 == this.azmd.azli) {
            this.azmd.pku();
        }
        this.azmd.azlh = null;
    }

    static {
        azmc = !koq.class.desiredAssertionStatus();
    }
}

