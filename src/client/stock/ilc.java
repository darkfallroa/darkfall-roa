// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ilc
implements ndk {
    static final /* synthetic */ boolean aqtu;
    final /* synthetic */ ila aqtv;

    ilc(ila ila2) {
        this.aqtv = ila2;
    }

    @Override
    public final void observeEvent() {
        if (!aqtu && !this.aqtv.Initialized) {
            throw new AssertionError();
        }
        this.aqtv.bca(false);
        this.aqtv.aqtq = null;
    }

    static {
        aqtu = !ila.class.desiredAssertionStatus();
    }
}

