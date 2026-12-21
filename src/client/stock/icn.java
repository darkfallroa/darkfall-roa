// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class icn
implements ndk {
    static final /* synthetic */ boolean appl;
    final /* synthetic */ ich appm;

    icn(ich ich2) {
        this.appm = ich2;
    }

    @Override
    public final void observeEvent() {
        if (!appl && !this.appm.Initialized) {
            throw new AssertionError();
        }
        boolean bl = this.appm.mvz().owp();
        if (!this.appm.apos.apeq.apde.mgd() && !this.appm.mvz().mpc()) {
            this.appm.mvz().aao(bl, true);
        }
    }

    static {
        appl = !ich.class.desiredAssertionStatus();
    }
}

