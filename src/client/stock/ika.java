// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ika
implements ndk {
    static final /* synthetic */ boolean aqpw;
    final /* synthetic */ ijx aqpx;

    ika(ijx ijx2) {
        this.aqpx = ijx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqpw && !this.aqpx.Initialized) {
            throw new AssertionError();
        }
        hsc hsc2 = this.aqpx.nbi();
        if (hsc2 == null) {
            return;
        }
        this.aqpx.aai(hsc2);
    }

    static {
        aqpw = !ijx.class.desiredAssertionStatus();
    }
}

