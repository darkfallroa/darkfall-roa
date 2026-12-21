// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kos
implements ndk {
    static final /* synthetic */ boolean azlu;
    final /* synthetic */ koq azlv;

    kos(koq koq2) {
        this.azlv = koq2;
    }

    @Override
    public final void observeEvent() {
        if (!azlu && !this.azlv.Initialized) {
            throw new AssertionError();
        }
        this.azlv.mbq();
        this.azlv.close();
    }

    static {
        azlu = !koq.class.desiredAssertionStatus();
    }
}

