// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jai
implements ndk {
    static final /* synthetic */ boolean aszr;
    final /* synthetic */ jah aszs;

    jai(jah jah2) {
        this.aszs = jah2;
    }

    @Override
    public final void observeEvent() {
        if (!aszr && !this.aszs.amkw) {
            throw new AssertionError();
        }
        this.aszs.aszq.psm();
    }

    static {
        aszr = !jaf.class.desiredAssertionStatus();
    }
}

