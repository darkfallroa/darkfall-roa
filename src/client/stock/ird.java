// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ird
implements ndk {
    static final /* synthetic */ boolean arou;
    final /* synthetic */ irc arov;

    ird(irc irc2) {
        this.arov = irc2;
    }

    @Override
    public final void observeEvent() {
        if (!arou && !this.arov.Initialized) {
            throw new AssertionError();
        }
        this.arov.nho();
        this.arov.nhp();
    }

    static {
        arou = !irc.class.desiredAssertionStatus();
    }
}

