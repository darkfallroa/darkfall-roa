// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kkf
implements ndk {
    static final /* synthetic */ boolean ayvj;
    final /* synthetic */ kkd ayvk;

    kkf(kkd kkd2) {
        this.ayvk = kkd2;
    }

    @Override
    public final void observeEvent() {
        if (!ayvj && !this.ayvk.Initialized) {
            throw new AssertionError();
        }
        this.ayvk.phz();
    }

    static {
        ayvj = !kkd.class.desiredAssertionStatus();
    }
}

