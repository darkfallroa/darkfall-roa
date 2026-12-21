// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class izg
implements ndk {
    static final /* synthetic */ boolean asvp;
    final /* synthetic */ ize asvq;

    izg(ize ize2) {
        this.asvq = ize2;
    }

    @Override
    public final void observeEvent() {
        if (!asvp && !this.asvq.Initialized) {
            throw new AssertionError();
        }
        this.asvq.imx();
    }

    static {
        asvp = !ize.class.desiredAssertionStatus();
    }
}

