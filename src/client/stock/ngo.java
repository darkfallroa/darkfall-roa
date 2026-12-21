// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ngo
implements ndk {
    static final /* synthetic */ boolean btge;
    final /* synthetic */ ngm btgf;

    ngo(ngm ngm2) {
        this.btgf = ngm2;
    }

    @Override
    public final void observeEvent() {
        if (!btge && this.btgf.btft.skp()) {
            throw new AssertionError();
        }
        this.btgf.btfv.say();
        this.btgf.bal(false);
    }

    static {
        btge = !ngm.class.desiredAssertionStatus();
    }
}

